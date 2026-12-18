---
name: receta-cronometrada
description: Diseña una receta cronometrada (gramos, cortes, potencia 0-9, tapa, hitos, mise en place, cronología hacia atrás) en data/recetas/<slug>.json, la valida y la publica. Úsala en recetas nuevas.
---

# receta-cronometrada

Una receta normal dice qué lleva. Esto dice **qué haces, cuándo, en qué recipiente, a qué potencia y con la tapa dónde**, con los tiempos cuadrados hacia atrás desde la hora de comer y el paralelismo aprovechado. Joan cocina con el móvil en la encimera. Reglas fijas: `docs/cocina/reglas.md`. Perfil: `docs/cocina/perfil.md`.

## Cuándo usarla
- Piden una receta, un plan con hora de servir, tiempos, potencias, cuadrar fuegos, escalar raciones o «qué hago con esto que tengo».

## Cuándo NO usarla
- Corregir una receta existente → `receta-revisar`.
- Crear una ficha de técnica → `tecnica-nueva`.
- Solo consultar o alinear despensa y compra → `despensa`.

## Precondiciones
- Esquema completo en `docs/cocina/esquema-receta.md` (no se copia aquí). El validador comprueba las reglas 1-8, 10-21, 23 y 24; la 9 y la 22 las revisas tú.
- Hoy solo existen `scripts/sc validar` y `scripts/sc formatear`; no hay `sc despensa`, `publicar`, `comparar` ni `historial` (ADR-0007: solo local).

## Pasos
1. **Pregunta lo que cambia el plan**, con opciones, máx. tres preguntas y ninguna ya respondida: raciones (si no lo dice, 2 y avísalo), hora de servir solo si cambia el plato (defecto 15:30), equipo solo si el plan depende de él, restricciones. Nunca preguntes qué ingredientes hay ni preferencias que puedas decidir y justificar.
2. **Despensa:** `data/despensa-semilla.md` (interna; la app ya no la muestra) más lo que Joan diga. Si dice algo distinto, ofrece actualizar la semilla para que el validador coincida (skill `despensa`). Diseña solo con eso; lo que mencione Joan cuenta como disponible.
3. **Repeticiones:** mira `data/recetas/` (si el plato existe, corrige en vez de duplicar) y pregúntale a Joan qué ha cocinado últimamente (el historial vive solo en su móvil, no hay historial en el repo): no repitas base ni técnica dos platos seguidos.
4. **Diseña** (ver abajo y `references/`) con los campos que mueven el cronómetro: `carril`, `s`, `off`, `f`, `tapa`, `dep`, `junto`, `meto`/`saco`, `nota`, `hitos`/`sinHitos` y `mep`. No hay `compra` por receta: lo que falte se añade antes a la semilla; si un plato saldría claramente mejor con algo que no hay, dilo al final bajo **Para la próxima compra** (`docs/cocina/sugerencias-compra.md`).
5. Escribe `data/recetas/<slug>.json` y ejecuta `scripts/sc formatear <slug>`.
6. `scripts/sc potencias <slug>` debe dar **0 candidatos**: toda potencia del texto va como `{N}`. Los dudosos se revisan a mano (ADR-0014).
7. `scripts/sc validar --estricto <slug>` hasta **0 errores y 0 avisos**. Incluye R27 (potencia sin marcar), R26 (`escala`: decide el rango de raciones en el que el plan vale sin cambiar pasos, tandas ni recipientes) y R35 (pasos en orden de `off`). Después `scripts/sc validar --legibilidad <slug>` sin avisos (topes de texto, reglas 30-34 y 36). Comprueba tú la aritmética además.
8. **Autorrevisión** con la lista de `receta-revisar` (vetos, equivalencias, cortes, potencia y tapa por paso, `p` argumentado, `escala` coherente con `notaEscala`, textos del paso sin repetir lo que pinta la app, reglas 9 y 22).
9. **Enseña la receta completa a Joan** y espera su OK. Sin OK no se publica.
10. **Publicar** (las recetas viajan dentro del APK): commit del JSON, gate `./gradlew ktlintCheck detekt lintDebug testDebugUnitTest assembleDebug` y skill `release` (menor o parche; la versión se calcula desde git): el workflow crea la release de GitHub (el móvil se actualiza con Obtainium o `adb install -r`).
11. En el chat: dos a cuatro frases y un resumen breve de tiempos (total, fuegos, ventanas de solape). Sin gráfico, sin cantidades, sin pasos: están en la app.

## Errores típicos
- Todo ingrediente aparece en `mep`, también los opcionales (maicena) y los condimentos (soja).
- Los títulos de corte llevan tamaño en mm/cm («en dados de 1 cm»).
- La potencia nueva se escribe marcada, en `t` (solo si el paso consiste en cambiar la potencia), en la corrección de la `nota` o en `p`: «baja al {3}», «del {4} al {5}». Nunca un número suelto, y la `nota` nunca repite la potencia de `f`.
- `p` de 120 a 600 caracteres, con el porqué físico, en párrafos de 240 como mucho y sin repetir cantidades ni potencias.
- La `nota` con porqués, tapa, minutos de reloj o avisos de paralelismo: es la señal y nada más (puede ir vacía).
- Cantidades en g/ml con equivalencia de andar por casa; nada de «al gusto».

## La receta (resumen; detalle en references/)
- **Solo lo necesario.** Que algo esté en la despensa no es motivo para meterlo. Por cada cosa que descartas y Joan podría esperar, una línea con el motivo («curry: el comino y la cúrcuma se comen el tomate») en `porque`.
- **Cantidades exactas** en g y ml (y cucharadas) con equivalencia casera entre paréntesis. Nada de «al gusto». Lo que no escala lineal (sal, especias potentes, levadura, gelificantes) lleva `esc:"sub"`.
- **Cortes con dirección y tamaño**, y el porqué físico (hacia dónde va la fibra, si el corte la cruza o la sigue, qué le pasa en la cocción). Un ingrediente, una forma de corte, una medida: en `cortes` y `mep`, nunca en `meto`.
- **Cada paso declara cinco cosas:** recipiente (`carril`), potencia (`f`), qué entra (`meto`), qué sale (`saco`) y la tapa (`tapa`).
- **La tapa es información:** puesta retiene vapor; a medias evita salpicaduras y deja reducir; fuera evapora y espesa. Di cuándo entra, cuándo sale y por qué. Si cambia a mitad de un paso largo, son dos pasos.
- **El porqué de cada decisión**, una frase anclada en física o química (evaporación, Maillard, dirección de la fibra, emulsión del almidón, punto de humo, ácido que frena el ablandamiento).
- **Aceite nunca a secas** (oliva o girasol). **Pimentón: solo picante**, cuenta con el pique; si los gramos no son prácticos con el bote de agujeros, dilo.
- **Frescos perecederos** pueden faltar: si el plato se apoya entero en uno, dilo en una línea.
- **Textos del paso (dos textos por paso):** `t` ≤ 36 · `meto`/`saco` ≤ 36 por elemento, «origen: cantidad y qué» con « + » · `nota` = la señal, ≤ 80 y 2 frases, puede ir vacía · aviso ≤ 44 en imperativo · `p` ≤ 600 en párrafos de 240. Plantilla, ejemplos buenos y malos y lo que no se escribe: `references/textos-del-paso.md`.
- **Pasos en orden de `off`** (regla 35). `porque` de receta: solo decisiones de receta; el porqué de cada paso vive en su `p`.
- Hitos, `sinHitos` y cuándo partir un paso: `references/potencias.md`.
- Tiempos, paralelismo, holgura, escalado de raciones, máx. 3 fuegos: `references/planificacion.md`.
- Recipientes, vaso medidor, tabla, `mep` completo: `references/mise-en-place.md`.
- Potencias 0-9 (escala canónica), marcado `{N}` y la inercia de la vitro: `references/potencias.md`.
- **Lo que hace la app y no escribes:** la potencia de `f` y la tapa en prosa, la duración, horas de reloj, «tras N» y «a la vez que N», avisos de solape («Mientras esto corre»), recuperación de retrasos (`holgura`), marcado y pitidos de hitos, historial, favorito y raciones elegidas (lista completa en `references/textos-del-paso.md`).

## Tono
Español, de tú, directo, sin relleno ni «¡delicioso plato!». Si algo puede salir mal, di la señal concreta («cuando el fondo esté casi seco», «si burbujea fuerte, baja al 2»), no un aviso genérico.

## Validaciones / tests
- `scripts/sc formatear <slug>` y `scripts/sc validar --estricto <slug>` con 0 errores y 0 avisos; `scripts/sc validar --legibilidad <slug>` sin avisos.
- Lista numerada de comprobaciones: `docs/cocina/esquema-receta.md § Validación`.

## Definition of Done
- [ ] JSON en `data/recetas/<slug>.json` con formato canónico, `validar --estricto` en verde y `validar --legibilidad` sin avisos.
- [ ] Sin vetados; todo ingrediente en la despensa (sin `compra` por receta); todo ingrediente en `mep` con cantidad y minuto.
- [ ] Joan ha visto la receta completa y dado su OK; publicada vía release (versión subida, gate en verde, workflow lanzado).

## Docs a actualizar
- `docs/cocina/*` solo si cambia una regla · docs/ESTADO.md (skill session-handoff).
