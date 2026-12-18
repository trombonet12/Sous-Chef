# Estado

> Actualizado: 2026-12-18 · Desarrollo en **Orca IDE** (orca.dev, que ejecuta Claude Code por debajo); las reglas comunes de las tres apps (Trombito, Sous Chef, Rally Copilot) viven en `~/.claude/CLAUDE.md`.

| Fase | Estado |
|---|---|
| F0 Repo y gobierno | completada |
| F1 Esqueleto Android, CI, release, spike de alarmas | completada |
| MVP local-first (modo ahorro, ver plan) | **completado**: app funcional sin backend |
| F3/F4 Supabase + sync + login | **descartada** (ADR-0007) |
| F9b Revisión culinaria | completada (lotes 1-3) |
| Ronda 9 · cierre de la versión 1 | **completada**: v1.0.0 |
| Ronda 10 · lista de recetas y lasaña | **completada**: v1.1.0 (OK de Joan a la receta) |
| Ronda 11 · Ajustes, tema y hora de servir | **completada**: v1.2.0 |
| Ronda 12 · Paquete, listas coherentes y sin red | **completada**: v1.3.0 a v1.3.3 |
| Ronda 13 · Vídeo promocional con Remotion | **completada** |
| Ronda 14 · v1.4.0 cocina configurable, intro, ficha y checklist | **completada**: v1.4.0 (GitHub y pista interna de Play) |
| Ronda 15 · v1.5.0 costillar, notas de la última vez, compartir ingredientes | **completada**: publicada dentro de la v1.6 |
| Ronda 16 · v1.6 novedades con confeti, a11y, limpieza, informe, «Tu ritmo», «Nueva» y 6 recetas | **completada**: v1.6.4 (GitHub y pista interna; OK de Joan en el móvil) |
| Ronda 17 · cabos sueltos, Play interna + prueba cerrada y análisis v1.7 | **completada** |
| Ronda 18 · v1.7 todo el backlog (F1-F18, U1-U8, A1-A11, S6, S7) y 9 recetas | **completada**: v1.7.18 (GitHub, pista interna y prueba cerrada Alpha) |
| Ronda 19 · legibilidad del cronómetro y de los textos | **completada**: lotes 1-9, auditoría final con Fable y arreglos; **v1.8.3** publicada (ver Próxima acción) |

## Completado
- 2026-10-13 · F0 y F1 (gobierno, `.claude/`, docs, datos legados, esqueleto, tema, icono, CI, keystore, spike de alarmas).
- 2026-10-14 · MVP local-first:
  - `:receta`: modelos, JSON canónico, escalado, gantt, validador estructural (reglas 1-7, 10, 11, 16-18, 21, 23) y
    motor puro del cronómetro (`crono/`).
  - `sc validar [--estricto]` / `sc formatear [--comprobar]`: 13 recetas y 17 técnicas sin errores ni avisos.
  - App: recetas/técnicas empaquetadas en el APK desde `data/`; Room local (historial, preferencias, despensa,
    compra, estado del crono). Desde el parche 1.8.4 no se siembra nada: la despensa es interna
    (`data/despensa-semilla.md`) y el historial legado (`data/legado/`) se eliminó (ver «Próxima acción»).
  - Pantallas: lista de recetas, ficha, técnicas, historial, despensa + compra, cronómetro con cadena de
    `setAlarmClock`, notificaciones y deep link `souschef://crono/{slug}`.
  - APK release firmado instalado en el emulador; capturas `docs/capturas/mvp-*.png`.
- 2026-10-14 · Ronda 2 (probado en el móvil, Android 16): avisos HIGH verificados con pantalla apagada; notificación
  "En marcha" promocionada (Live Update) con cuenta atrás y acción Siguiente; avisos con id estable y caducidad;
  full-screen intent; plan plegable y hoja del porqué rediseñados; Deshacer al cerrar; letra del sistema.
- 2026-10-14 · Ronda 3 (v0.2.0): alarma estilo reloj (`AlarmaActivity` sobre el bloqueo, sonido en bucle hasta
  Parar, máx. 60 s); una sola cocinada viva a la vez (diálogo para abandonar, menú ⋮ con Abandonar/Reiniciar);
  sin "En marcha" fantasma; pulido de crono (plan en una línea, línea de tiempo, tapada/destapada en pestañas) y de
  lista/ficha/despensa/historial; CI `android.yml` solo en PR o a mano; release sin secretos de Supabase.
- 2026-10-14 · Ronda 4 (v0.3.1): `scripts/gh.mjs` y subida de secretos por script; CI en push a main y main
  protegida; validador con reglas 8, 12-15, 19, 20, 24 (13 recetas: 0 errores, 0 avisos); imprimir/guardar la ficha
  en PDF y "Compartir despensa" (probados en el móvil; releases v0.3.0 y v0.3.1 publicadas); skill `receta-cronometrada` al flujo real (sin `sc publicar/despensa`).
- 2026-10-16 · Ronda 5 (v0.4.0, v0.5.0): una notificación por carril (paso i/n, cuenta atrás, barra por pasos) y al
  vencer, la misma en canal de alarma insistente (sonido del sistema; probado en el móvil con pantalla apagada); sin
  "En marcha" (el chip lo lleva el carril más próximo); Trombito chef con consejos en el cronómetro; etiqueta pescado;
  skills sin comandos sc inexistentes; F9b lote 1 (arroz cubana, curry, emperador, ensalada de ñoquis, huevos rotos).
- 2026-10-17 · Ronda 6 (v0.6.0):
  - Backlog cerrado. Supabase descartado (ADR-0007); `docs/legado/` y el roadmap viejo, históricos.
  - Release automática al cambiar `version.properties` y hacer push a main.
  - Despensa sin `compra`: todo ingrediente está en la semilla (R12); la ficha dice «Te falta».
  - Regla R25 «baja/sube al N».
  - Huevos rotos rehecha (47 min) y F9b lotes 2 y 3.
  - Fuera el Trombito. Cronómetro sin scroll con disposiciones FOCO y APILADA en Ajustes.
  - Notificaciones: ninguna en pantalla, una fija y una alarma agrupada (ADR-0005 actualizado).
  - Voz «Chef» con TTS (ADR-0008).
- 2026-10-17 · Ronda 7 → v0.7.0:
  - APILADA por defecto.
  - Gramática de voz ampliada: prórroga arbitraria, por qué, info, qué tengo que hacer, y carriles por número.
  - Insignia con el número en cada carril.
  - Salir de la cocina pide abandonarla.
  - Receta nueva `pollo-almendras` (136 min, 24 pasos, 2 fuegos).
- 2026-10-17 · Ronda 8 → v0.7.1:
  - Arreglado el cierre al abrir `pollo-almendras` (barra final del gantt).
  - Tarjeta compacta cuando falta alto: 4 carriles o letra grande.
  - Probado en el emulador con letra a 1,0× y 1,3×.
- 2026-10-17 · v0.7.2:
  - La tarjeta compacta muestra además el próximo hito, «Después» y la nota, si caben.
  - Repo hecho público.
- 2026-10-17 · v0.8.0: aviso de versión nueva (ADR-0009), al abrir y una vez al día; al tocar abre Obtainium.
- 2026-10-17 · v0.8.1: el texto largo se desplaza; «Después» lleva la duración del siguiente paso.
- 2026-10-18 · Ronda 9 → **v1.0.0** (probada en el móvil por Joan, OK):
  - Ficha: «Empieza a las HH:mm» según la hora de servir.
  - Receta nueva `aros-de-cebolla` (47 min, huevo espesado con harina; OK de Joan) y fuera la técnica del mismo nombre.
  - Fuera la despensa de la app (Room 1 → 2); Técnicas es la pestaña del medio.
  - Cronómetro: «Diagrama de tiempos» en el ⋮, el de la ficha a pantalla completa con scroll y la línea de «ahora».
  - Google Play preparado (ADR-0010): el CI genera el AAB y lo sube a la pista interna si hay credenciales; sin aviso de GitHub si se instala desde Play.
  - Interfaz CLÁSICA del cronómetro (la de antes de la v0.6) como tercera disposición; selector con miniaturas en Ajustes y en el ⋮ de la cocina («Interfaz»).
  - Voz: el carril por número se entiende también como «info dos», «de 2», «en el dos» o «de los», y entre alternativas gana la que nombra carril; orden nueva «próximos pasos» (general o de un carril).
  - Deshacer el último Hecho de un carril: minibotón ↶ en las tarjetas, filas y clásica, y por voz («deshaz», «atrás», «paso anterior» [+ carril]).
  - Atrás en el cronómetro vuelve a la ficha con la cocinada viva («Cocinando · N recipientes», botón «Volver a la cocina»); salir de la ficha pide abandonarla. Abandonar desde la cocina, solo en el ⋮.
  - Revisión de código de la ronda aplicada (voz: alternativas y número suelto más prudentes, «deshaz» detrás de las preguntas; deshacer caduca al tocar el carril y encadena por orden; horas de inicio coherentes).
  - Copia del historial (y favoritos/raciones) en un archivo del móvil: Ajustes → Historial → «Guardar copia» / «Cargar copia» (añade sin pisar).
  - Cronómetro: hora prevista de cada paso en las tarjetas, con «+N» (tarde) o «−N» (adelantado) en minutos.
  - Ficha: ingredientes «Todo junto» (suma los repetidos entre zonas) o «Por zona»; la impresa lleva las dos.

- 2026-10-19 · Ronda 10 → **v1.1.0**:
  - Lista de recetas con tres diseños elegibles en Ajustes. Tinte, por defecto, es la tarjeta teñida por familia de
    base con el tiempo grande; Franja lleva una franja de color; Clásica es la de antes. Las tres con una línea de
    descripción, «empieza HH:mm», base y proteína, fuegos y horno, y «hace…».
  - Filtros en una hoja inferior: mostrar, tiempo, base, proteína y equipo, con recuentos y chips activos con ✕.
    Desde la misma hoja se elige el orden (cuatro opciones), que se guarda; los filtros no.
  - Receta `lasana-carne-berenjena` (4 raciones, 136 min, placas El Pavo) y técnica `bechamel`. Ya tiene la revisión
    del `chef-reviewer`.
  - Capturas `docs/capturas/v1.1-*.png`, tomadas en el emulador en claro y en oscuro, con letra a 1,3×.

- 2026-10-19 · Ronda 11 → **v1.2.0**:
  - Ajustes es un menú: Apariencia, Horario, Cronómetro e Historial, cada uno con su resumen y su pantalla, y la
    versión al pie.
  - Tema automático, claro u oscuro. **El cronómetro sigue al tema** (paleta clara `CronoClaro`; en claro, los textos
    de carril van oscurecidos a 4,5:1), alarma incluida. Las miniaturas de los selectores, con los colores del tema.
  - Hora de servir por defecto global: es el punto de partida de la ficha (± solo esa vez) y del cronómetro sin hora.
  - Hora de las tarjetas de la lista: «empieza HH:mm» o «acabas HH:mm» (ahora + duración, se refresca cada minuto).
  - Probado en el emulador (claro y oscuro, cronómetro Clásica y Apilada en claro); capturas en
    `docs/capturas/v1.2-*.png`.

- 2026-10-20 · Ronda 12 → **v1.3.0**:
  - **Id de paquete `app.trombito.souschef`** (también el código de `:app`, `:receta` y `:tools`). Es otra app en el
    móvil: hay que guardar la copia del historial en la vieja, cargarla en la nueva y desinstalar la vieja. En
    Obtainium, quitar la app y volver a añadirla.
  - **Sin aviso de versión nueva** (ADR-0011): la app ya no pide `INTERNET`, comprobado en el emulador.
  - Recetas: **cuadraditos por familia de base** arriba, que abren la lista de esa familia; debajo, «Todas las
    recetas». Técnicas, igual con cuadraditos por categoría, que sustituyen a los chips.
  - Historial y Técnicas **siguen el diseño de lista** de Ajustes (Tinte, Franja o Clásica). El apartado se llama
    ahora «Diseño de las listas».
  - Ajustes: apartado «Acerca de» con el icono, la versión, el autor y el contacto (correo y web). En el pie del menú,
    solo la versión y el autor.
  - **v1.3.3**: la ficha de Play está en `distribution/listing/`, con textos, icono, gráfico y 6 capturas 9:16. El
    CI sube los símbolos nativos y el AAB a la pista interna como borrador, con el secreto
    `PLAY_SERVICE_ACCOUNT_JSON`.
  - **v1.3.2**: preparada para Play. Sin `datastore-preferences` (no se usaba), notas de Play en
    `distribution/whatsnew/whatsnew-es-ES`, y el aviso de símbolos nativos documentado como ignorable. Skills de
    publicación al día.
  - **v1.3.1**: en Recetas y Técnicas, el buscador y el orden van arriba; debajo, los
    cuadraditos (ocultos al buscar o filtrar) y una raya antes de la lista.
  - Capturas en `docs/capturas/v1.3-*.png`, tomadas en el emulador.

- 2026-10-20 · Ronda 13 · vídeo promocional:
  - Vídeo horizontal (1920×1080, unos 31 s, con música CC0) hecho con Remotion en `video/` (ADR-0012).
  - Se genera con `node scripts/video/promo.mjs [--grabar] [--control]`; skill `video-promo`.
  - La ficha de Play está en `distribution/listing/`. El vídeo vertical anterior está en YouTube
    (`ZcVUNMAC-Uc`) y hay que sustituirlo.

## Ronda 14 · v1.4.0 (publicada el 2026-10-21)
Plan: `~/.claude/plans/pasted-content-id-acab-vamos-a-nifty-nygaard.md`. Decisiones: `docs/decisiones.md` § Ronda 14,
ADR-0013 y ADR-0014. Gate completo en verde (545 tests en app).
- Hecho:
  - bunyols de les Verges;
  - cocina configurable en toda la app (`{N}`, R27) y «Tu cocina»;
  - rango de raciones por receta (R26), aceite `fijo` y aviso fuera de la base;
  - etiquetas «Pide N fuegos» / «Pide horno»;
  - ficha en pestañas y checklist por bloques;
  - intro guiada y guía de la primera cocinada;
  - Buzón y «¿Qué me da tiempo?»;
  - actualización obligatoria de Play (prioridad 5; sin bucle si se cancela);
  - tests Compose aislados (`LimpiezaCompose`).
- Revisión de arquitectura: aplicados en la ronda 15 todos los nombrados salvo `CuerpoCrono` compartido.

## Ronda 15 · v1.5.0 (2026-10-24, publicada dentro de la v1.6.4 el 2026-10-24)
Plan: `~/.claude/plans/buenos-d-as-vamos-a-modular-quasar.md`. Último commit: `278cb49 feat(crono): «La última vez» en la portada del cronómetro`.
- Hecho:
  - Receta `costillar-bbq-con-boniato` (172 min, 1 fuego, horno 150 → 200 °C; OK de Joan: tiene aluminio, 1 g de
    pimentón, boniato en gajos de 3 cm) y «costillar de cerdo» en la despensa. `SeederTest` cuenta 18 recetas.
  - Revisión v1.4.0: `Notificador.cocina/alarma` suspend (sin `runBlocking`); `fijarCocina` en una transacción y
    `AjustesRepoRoom.observar()` en una sola consulta; `hayViva` releído antes de lanzar Play; `pasosReales` guardados
    canónicos con `{N}`; R27 da AVISO (estricto) por las potencias dudosas; `docs/arquitectura.md` con ADR-0013/0014.
  - Notas de la última vez: `domain/NotaCocinada.kt` (`notasDe`), `FichaUiState.notas` y `CronoUi.notas`, tarjeta
    `ui/comun/UltimaVez.kt` arriba del Resumen de la ficha y en la portada del cronómetro (la última + «Ver N más»).
  - Compartir ingredientes: botón al pie de la pestaña Ingredientes, texto según el selector (`TextoCompartir.kt`),
    `ACTION_SEND` sin permisos.
  - `version.properties` 1.5.0 (21) y `distribution/whatsnew/whatsnew-es-ES`.
- Tests: `./gradlew ktlintCheck detekt lintDebug testDebugUnitTest assembleDebug :receta:test :tools:installDist` en
  verde; `scripts/sc validar --estricto` 0 errores y 0 avisos (18 recetas); check-docs y check-claude-assets sin errores.
- Fuera: `CuerpoCrono` compartido (sin alcance claro), los LOW sin nombre de la revisión v1.4.0, `/code-review` del diff
  (lo lanza Joan).

## Entorno
| Herramienta | Estado |
|---|---|
| JDK 21 (Gradle) | OK vía `~/.gradle/gradle.properties` |
| Android SDK 36 y 37 / build-tools 36.0.0 | OK (compileSdk 37, targetSdk 36) |
| Emulador | AVD `trombito-36` |
| Keystore release | `~/.souschef/` (`node scripts/android-release.mjs`) |

## Pendiente del usuario
- **Vídeo:** subir `build/promo/sous-chef-promo-1920x1080.mp4` a YouTube como oculto y poner su URL en Play Console
  (`https://www.youtube.com/watch?v=<id>`).
- **Recetas:** revisar `pollo-almendras` antes de cocinarla (cantidades de la salsa y tostado de las almendras al 5) y
  cocinar el `katsu-curry-pollo` (napado de la salsa y fritura de 3:30 por cara).
- **Probar en el móvil** lo listado en «Sin probar en el móvil» (Problemas conocidos).
- Guardar una copia del historial de vez en cuando (Ajustes → Historial → «Guardar copia»).
- Spike de voz (ADR-0008, `VERIFICAR`):
  - reconocimiento en español sin red;
  - latencia;
  - si el bucle de escucha pita;
  - convivencia con el TTS.

## Problemas conocidos / TODO
- Para la 1.9 (auditoría final, `docs/analisis/auditoria-final-ronda19.md` §6): el carril que te necesita no crece
  (M5) y la SEÑAL a 2 líneas (M11); regla de validador para `saco` que no es una cosa (M9); eje del diagrama vivo
  (L1), código muerto (L3), relaciones de la franja (L5), insignia a 1,3× (L6), `mep` sin tope (L7), `entregables.md`
  desfasado (L8); retirar CLÁSICA; la «i» de la tarjeta compacta mide 48×28 dp.
- Recetas, sin aplicar por tocar tiempos o enlaces: `pollo-almendras:agua` (dep con 7 min de hueco),
  `quesadillas-pollo-pimiento:calentar-aceite`, `tacos-de-fiesta:carne-2` y la cebollita de la ensalada de ñoquis.
- Sin probar en el móvil (ronda 19): voz («Chef, info»), avisos con la pantalla apagada, Doze, muerte del proceso y
  una cocinada real de huevos rotos (seguimiento de ADR-0018).
- Sin probar en el móvil (pasado de `docs/archivo/revision-v1.6.md` y `revision-v1.7.md`, archivadas): «Avísame a las
  HH:mm» con la pantalla apagada y el temporizador libre con la pantalla bloqueada; copia automática en carpeta
  (ADR-0015: se crea el archivo tras cerrar o anotar una cocinada y quedan 5); valoración de Play (solo en la versión de
  Play, tras la 3.ª cocinada); TalkBack (carril y paso en «Hecho», «Vencido») y «Quitar animaciones» (confeti quieto,
  tarjeta compacta sin movimiento); Cargar copia sin duplicar (y error con un archivo cualquiera).
- La ficha calcula «cocinando» al abrirse y cuando cambia el estado guardado: si la cocinada caduca con la ficha
  abierta horas sin tocar nada, la banda sigue hasta salir y volver (riesgo bajo, revisión de la ronda 9).
- Sin probar en el móvil: el chip de Live Update de la fija y la pantalla completa de la alarma agrupada.
- La alarma agrupada no se reconstruye tras la muerte del proceso (aceptado, ver decisiones.md).
- Sin probar en el móvil: el diálogo al salir (ronda 7), la tarjeta compacta (ronda 8, solo emulador) y los
  cuadraditos y las listas de la v1.3 (solo emulador).
- Worktrees en Windows: si `git worktree remove` falla con «Filename too long», se borra con
  `cmd //c rmdir /s /q "\\?\<ruta>"` y después `git worktree prune`.

## Próxima acción exacta
2026-12-18 · **Última release publicada: v1.8.3** (2026-11-23, tags v1.8.0 → v1.8.3; no hay tags v1.8.1 ni v1.8.2). Desde la
v1.8.0 (2026-11-15) lo único nuevo es la receta 34 `katsu-curry-pollo` (pechuga en panko, curry japonés casero liso y
suave, arroz redondo y encurtido rápido; revisada por `chef-reviewer`, panko añadido a la despensa) y su nota en este
archivo; salió como parche por el workflow. Pendiente: que Joan cocine el katsu curry y diga qué ajustar (sobre todo el
napado de la salsa y la fritura de 3:30 por cara).

**Novedades del parche 1.8.4** (hechas en el árbol, sin publicar; sale con el siguiente parche por el workflow):
- `katsu-curry-pollo` pasa a `tags.base` «fritura», es decir, a la familia Carnes de la lista (decisión de Joan).
- El historial legado se elimina del repo (`data/legado/`) y del APK: la app arranca sin historial y `Seeder` ya no
  siembra historial ni preferencias (`SeederTest` actualizado). Sigue en el historial de git (decisiones.md § Parche 1.8.4).

Siguiente trabajo: por decidir con Joan. Candidatos ya apuntados: lo de «Para la 1.9» en Problemas conocidos y probar
en el móvil lo listado como «Sin probar».

Ronda 19 completada: los 9 lotes (`docs/analisis/legibilidad-crono-y-textos.md` §8), ADR-0017 y ADR-0018, las 33
recetas con los dos textos y la auditoría final con Fable (`docs/analisis/auditoria-final-ronda19.md`, capturas
`docs/capturas/auditoria-final-*.png`). Arreglados antes de publicar: B1 (voz con SEÑAL vacía), B2, H1 (el plan se
adelanta aunque el carril tuviera hueco, anexo de ADR-0018), H2, R-H1 a R-H10 (emperador a 60 °C en el centro),
M1-M4, M6-M10, M12-M14 y L4. v1.8.0 publicada el 2026-11-15 por el workflow (GitHub con APK, AAB y checksums; pista
interna y prueba cerrada de Play).

v1.7.18 publicada: GitHub, pista interna y promoción automática a la prueba cerrada (Alpha, versionCode 282). El
primer intento (v1.7.17) falló en R8 por `review-ktx` (`-dontwarn` de `NoNullnessRewrite` en `proguard-rules.pro`);
conviene añadir `:app:minifyReleaseWithR8` al gate local. PR #5 de Dependabot: pedido `@dependabot recreate`
(compileSdk 37 ya en main); PR #4 en verde, pendiente del merge de Joan. Pendiente: S4 y el plan semanal (fuera de alcance).
