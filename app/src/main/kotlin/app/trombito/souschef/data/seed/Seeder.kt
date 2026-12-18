package app.trombito.souschef.data.seed

import androidx.room.withTransaction
import app.trombito.souschef.data.db.MetaEntity
import app.trombito.souschef.data.db.RecetaEntity
import app.trombito.souschef.data.db.SousChefDatabase
import app.trombito.souschef.data.db.TecnicaEntity
import app.trombito.souschef.receta.leerReceta
import app.trombito.souschef.receta.leerTecnica
import java.security.MessageDigest
import javax.inject.Inject

/**
 * Siembra la base local desde `data/` (assets). Recetas y técnicas se recargan si cambia el hash del conjunto.
 * Historial y preferencias nunca se siembran: la instalación empieza limpia y manda el usuario.
 */
class Seeder
    @Inject
    constructor(
        private val db: SousChefDatabase,
        private val fuente: FuenteSemilla,
    ) {
        suspend fun sembrar() {
            val recetas = fuente.listar("recetas").filter { it.endsWith(".json") }.map { it to fuente.leer(it) }
            val tecnicas = fuente.listar("tecnicas").filter { it.endsWith(".json") }.map { it to fuente.leer(it) }
            val hash = hashConjunto(recetas + tecnicas)
            db.withTransaction {
                if (db.metaDao().valor(CLAVE_HASH) != hash) {
                    recargarContenido(recetas, tecnicas)
                    db.metaDao().fijar(MetaEntity(CLAVE_HASH, hash))
                }
            }
        }

        private suspend fun recargarContenido(
            recetas: List<Pair<String, String>>,
            tecnicas: List<Pair<String, String>>,
        ) {
            db.recetaDao().borrarTodas()
            db.recetaDao().insertar(recetas.map { (_, doc) -> RecetaEntity(leerReceta(doc).slug, doc, sha256(doc)) })
            db.tecnicaDao().borrarTodas()
            db.tecnicaDao().insertar(
                tecnicas.map { (_, doc) ->
                    TecnicaEntity(leerTecnica(doc).slug, doc, sha256(doc))
                },
            )
        }

        private fun hashConjunto(archivos: List<Pair<String, String>>): String =
            sha256(archivos.sortedBy { it.first }.joinToString("\n") { (ruta, doc) -> "$ruta\u0000$doc" })

        private fun sha256(texto: String): String =
            MessageDigest
                .getInstance("SHA-256")
                .digest(texto.toByteArray(Charsets.UTF_8))
                .joinToString("") { "%02x".format(it) }

        companion object {
            const val CLAVE_HASH = "datos_hash"
        }
    }
