package app.trombito.souschef.data.seed

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.trombito.souschef.data.db.HistorialEntity
import app.trombito.souschef.data.db.PreferenciaEntity
import app.trombito.souschef.data.db.SousChefDatabase
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class SeederTest {
    private lateinit var db: SousChefDatabase
    private lateinit var context: Context

    @Before
    fun abrir() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, SousChefDatabase::class.java).allowMainThreadQueries().build()
    }

    @After
    fun cerrar() = db.close()

    @Test
    fun siembraRecetasYTecnicasPeroDejaVaciosHistorialYPreferencias() =
        runBlocking {
            Seeder(db, FuenteAssets(context)).sembrar()

            assertEquals(34, db.recetaDao().contar())
            assertEquals(25, db.tecnicaDao().contar())
            assertEquals(0, db.historialDao().contar())
            assertTrue(db.preferenciaDao().todas().isEmpty())
        }

    @Test
    fun segundaVezNoDuplicaNiPisaLoDelUsuario() =
        runBlocking {
            val seeder = Seeder(db, FuenteAssets(context))
            seeder.sembrar()
            db.historialDao().insertar(
                HistorialEntity(
                    id = "huevos-rotos-2026-01-01",
                    slug = "huevos-rotos",
                    titulo = "Huevos rotos",
                    fecha = "2026-01-01",
                    base = null,
                    tecnicaJson = "[]",
                    raciones = null,
                    minutosReales = null,
                    nota = null,
                    pasosRealesJson = null,
                ),
            )
            db.preferenciaDao().insertar(PreferenciaEntity("huevos-rotos", favorito = true, raciones = 4))

            seeder.sembrar()

            assertEquals(34, db.recetaDao().contar())
            assertEquals(1, db.historialDao().contar())
            assertEquals(1, db.preferenciaDao().todas().size)
        }

    @Test
    fun recargaRecetasSiCambiaElHash() =
        runBlocking {
            val base = FuenteAssets(context)
            Seeder(db, base).sembrar()
            val modificada =
                object : FuenteSemilla by base {
                    override fun leer(ruta: String): String =
                        base.leer(ruta).let {
                            if (ruta ==
                                "recetas/huevos-rotos.json"
                            ) {
                                it.replaceFirst("\"titulo\": \"", "\"titulo\": \"X ")
                            } else {
                                it
                            }
                        }
                }

            Seeder(db, modificada).sembrar()

            assertEquals(34, db.recetaDao().contar())
            assertTrue(requireNotNull(db.recetaDao().obtener("huevos-rotos")).doc.contains("\"titulo\": \"X "))
        }
}
