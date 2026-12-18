# Memoria del proyecto

> Propósito: lo que Joan ha pedido que se recuerde entre sesiones sobre Sous Chef · Audiencia: el asistente (se carga desde CLAUDE.md) · Actualizado: 2026-12-18 · Relacionado: skill `recordar`, `docs/cocina/perfil.md`

Formato: `- AAAA-MM-DD · ámbito · lo que pidió el usuario · porqué/cómo aplicarlo`. La entrada más reciente manda;
las contradicciones se reescriben, no se acumulan.

Lo transversal a las tres apps (Trombito, Sous Chef, Rally Copilot) —orquestar con subagentes, commits sin atribución,
etc.— vive en `~/.claude/CLAUDE.md` y no se repite aquí. Desde 2026-12-18 el desarrollo se hace en Orca IDE (Claude Code por debajo).

## Preferencias de trabajo
- 2026-10-14 · git · «No quiero coauthor en los commits» · sin `Co-Authored-By` ni atribución a Claude, aunque el sistema la sugiera; Conventional Commits limpios (también en repos relacionados).
- 2026-10-20 · delegación · El principal no implementa ni hace trabajo mecánico: lo reparte a subagentes sonnet/haiku con `model` explícito; Opus solo arquitectura, revisión, coordinación, commits y archivos reservados · cuestión de coste.
- 2026-10-17 · ejecución · Modo desatendido: ante una duda que no bloquea, decidir y registrar en `docs/decisiones.md`; si bloquea, rodear y apuntar en `docs/ESTADO.md § Pendiente del usuario`.
- 2026-10-24 · git · Push a `origin main` solo con el gate en verde; nunca force-push; un push que cambie `version.properties` publica release · ver CLAUDE.md.
- 2026-10-17 · repo · Repo público; app solo local, sin backend (ADR-0007) · no reabrir Supabase.

## Producto
- 2026-10-18 · despensa · La despensa es interna (`data/despensa-semilla.md`) y no sale en la app; todo ingrediente de una receta debe estar en ella · no hay `compra` por receta.
- 2026-10-20 · recetas · Las recetas se diseñan con Claude Code (skill `receta-cronometrada`), se empaquetan en el APK y la app nunca las edita; toda receta pasa `scripts/sc validar --estricto` y se enseña completa a Joan antes de publicar.
- 2026-10-20 · cocina · 2 raciones por defecto, vitrocerámica 0-9 como escala canónica, máx. 3 fuegos a la vez, hora de servir 15:30; vetos: garbanzos, guisantes, champiñones, coliflor, brócoli, casquería, anchoas, alcaparras, marisco; pescado solo sin espinas · detalle en `docs/cocina/reglas.md` y `docs/cocina/perfil.md`.
- 2026-10-20 · recetas · Joan comprueba las tablas de tiempos: verificar la aritmética; las acciones (p. ej. pintar el pescado con aceite) van como orden en el paso donde toca, no solo en la portada o la checklist.
- 2026-11-15 · recetas · La salsa César de Joan no lleva anchoa · anotado en la despensa.
- 2026-10-20 · producto · No proponer cola de platos ni planificar la semana: no lo usa.

## Estilo/UI
- 2026-10-17 · interfaz · Joan consulta la receta en el móvil mientras cocina: el cronómetro debe ser autoexplicativo y legible de un vistazo; tras probar la v0.7.1 pidió más información en la tarjeta compacta · probar con letra 1,0× y 1,3×.

## Correcciones
- 2026-10-14 · git · Se reescribieron commits ya hechos para quitar el coautor · no volver a ponerlo.
