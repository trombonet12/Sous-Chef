# Prompt genérico: vídeo promocional con Remotion + Claude Code

Pega todo lo que hay debajo de la línea en Claude Code, desde la raíz del proyecto que quieras promocionar. Sirve para
cualquier tipo de proyecto: app móvil, web, SaaS, CLI, librería, videojuego, servicio o producto físico.
Sale de cómo se hizo el vídeo de Sous Chef (`video/`, `scripts/video/`, ADR-0012).

---

Quiero un **vídeo promocional** de este proyecto: fluido, con animación cuidada y aire publicitario, no un montaje de
capturas. Hazlo con **Remotion** (React + TypeScript) y sigue estas fases en orden. No te saltes la fase 2: antes de
escribir código, pregúntame lo que no puedas deducir.

## Fase 0 · Skills de Remotion

1. Mira si ya tienes las skills oficiales de Remotion (`remotion-best-practices`, `remotion-render`,
   `remotion-multimedia`) en `.claude/skills/` o en `~/.claude/skills/`.
2. Si no están, instálalas:
   - Primero prueba `npx skills add remotion-dev/skills`.
   - Si falla, clona <https://github.com/remotion-dev/skills> (es el espejo de `packages/skills` del monorepo de
     Remotion) y copia sus carpetas a `.claude/skills/`. Anota la versión y la fecha de la copia en cada `SKILL.md`.
3. Lee el router de `remotion-best-practices` y carga solo las guías que vayas a usar: crear proyecto, markup,
   transiciones, secuencias, audio, vídeo embebido, fuentes y render.
4. Recuérdame la licencia de Remotion: es gratis para particulares y para empresas de hasta 3 personas. Por encima
   de eso hace falta licencia de empresa (<https://www.remotion.dev/license>). Si no sabes en qué caso estoy,
   pregúntamelo.

## Fase 1 · Descubrimiento (tú solo, sin preguntarme)

Explora el repo y prepara un resumen breve de lo que encuentres:
- **Qué es el producto**, para quién es y sus 3 a 6 funciones más vistosas. Sácalo de README, docs, pantallas,
  rutas y changelog.
- **Identidad visual:**
  - Logo o icono en SVG. Si hay mascota, más todavía: se puede animar.
  - Colores: tokens del tema, Tailwind, `colors.xml`, `Theme.kt`, variables CSS...
  - Tipografía.
  - Tono de los textos.
- **Material para enseñar el producto**, de mejor a peor:
  1. Clips reales grabados de forma automática: emulador o dispositivo con `adb screenrecord` y uiautomator;
     web con Playwright y `recordVideo`; escritorio con ffmpeg u OBS.
  2. UI recreada en React dentro de Remotion: queda nítida a cualquier resolución.
  3. Capturas con paneos y zooms suaves.
  4. Para una CLI o una librería: un terminal o un editor dibujado, con el texto tecleado letra a letra.
- **Herramientas que ya tengo:** Node (versión), ffmpeg/ffprobe, Python con Pillow, emulador o navegador headless.
- **Reglas del destino**, si aplica. Por ejemplo, Google Play: horizontal, la app real en los primeros 10 s y en
  ≥ 80 % del vídeo, poco texto, nada de «el mejor», «#1» ni «descarga ya»; solo se reproducen solos los primeros
  30 s y en silencio. Los Shorts, Reels y TikTok son verticales.

## Fase 2 · Preguntas (una sola tanda, con AskUserQuestion y opciones)

Pregúntame solo lo que no hayas podido deducir. Ofrece opciones y marca como «(Recomendado)» la que mejor encaje con
lo que encontraste:

1. **Destino y formato:**
   - 16:9 a 1920×1080: YouTube, ficha de tienda, web.
   - 9:16 a 1080×1920: Shorts, Reels, TikTok.
   - 1:1 a 1080×1080 o 4:5 a 1080×1350: feed.
   - Varios formatos a partir del mismo guion.
2. **Duración:** 15 s, unos 30 s (recomendado) o 45-60 s.
3. **Estilo visual.** Enséñame una vista previa ASCII de cada opción:
   - **Cálido / acogedor:** fondo papel, manchas pastel desenfocadas que se mueven despacio, mascota con
     personalidad, muelles suaves y música tranquila de unos 100-110 bpm. Es el estilo de Sous Chef.
   - **Tech minimal:** fondo blanco o negro, tipografía enorme, dispositivo con inclinación 3D y brillos, zooms lentos
     y música electrónica ambiental.
   - **Enérgico / kinetic typography:** colores saturados, palabras que entran de golpe, cortes al ritmo de la música
     (120-128 bpm, los cortes caen en frames de beat) y transiciones rápidas.
   - **Explainer SaaS:** navegador dibujado, cursor que resalta, zoom a zonas de la UI y bocadillos con llamadas.
4. **Cómo se enseña el producto:** clips reales, UI recreada, capturas o terminal (según lo que encontraste).
5. **Música:**
   - Una pista CC0 que busco yo según el estilo (OpenGameArt, Free Music Archive filtrado por CC0, o la que me digas).
   - Una que me pasas tú.
   - Sin música.
   - Con locución.
6. **Textos:** idioma, el mensaje principal (lema) y el cierre. Puede ser nombre y tres rasgos, o una llamada a la
   acción si la plataforma la permite.

Con las respuestas, propón un **guion** (tabla con escena, segundos, qué se ve, título y subtítulo) y espera a que te
dé el OK antes de seguir.

## Fase 3 · Proyecto Remotion

- Crea un proyecto Node aparte en `video/`. Si el proyecto ya es Node, puede ser un workspace.
- **Versiones exactas**, sin `^`. Todos los paquetes `remotion` y `@remotion/*` van a la misma versión, publicada hace
  al menos dos semanas. Haz commit del `package-lock.json`.
- Paquetes base: `remotion`, `@remotion/cli`, `@remotion/media` (`<Video>` y `<Audio>`), `@remotion/transitions`,
  `react`, `react-dom`, `typescript` y `@types/react`.
- Si `npm audit` da una alerta alta en una dependencia transitiva, como zod, fuérzala con `overrides` y apúntalo.
- `remotion.config.ts`:
  ```ts
  Config.setVideoImageFormat("jpeg");
  Config.setOverwriteOutput(true);
  Config.setColorSpace("bt709"); // yuv420p estándar (no yuvj420p): mismos colores en YouTube y en cualquier reproductor
  ```
- Scripts: `studio`, `render` y `typecheck` (`tsc --noEmit`).
- Al `.gitignore`: `video/public/clips/`, `build/`, `node_modules`. El MP4 no se versiona.
- La música va en `video/public/musica/`, con un `LICENCIA.md` que diga obra, autor, licencia, origen, fecha y
  recorte. Recórtala a la duración del vídeo más unos segundos con ffmpeg; los fundidos se hacen en la composición.

## Fase 4 · Arquitectura de la composición (esto es lo que la hace fluida)

### Guion como datos: `src/guion.ts`
Todo lo editable vive aquí y los componentes solo lo leen:
- `fps`, `entrada` (s), `cierre` (s), `transicion` (s, solape entre tramos), `musica` (archivo y volumen, o `null`).
- `tramos[]`, cada uno con `clip`, `inicio` (segundo del clip donde empieza, para recortar el arranque), `duracion`,
  `titulo`, `subtitulo` y `tono` (color de acento del tramo).
- Funciones puras:
  - `frames(s)`.
  - `inicioTramo(i)`: cada tramo empieza `duracion - transicion` después del anterior.
  - `finTramos()`.
  - `duracionTotal()`.
- `Root.tsx` registra la composición con `durationInFrames` y `calculateMetadata` sacados de `duracionTotal()`, así
  que cambiar el guion nunca descuadra la duración.

### Capas (de abajo arriba)
1. **Fondo vivo** (`Fondo.tsx`): color base más 5 o 6 formas grandes con los colores de la marca.
   - Cada una con `opacity` 0.2, `filter: blur(70px)` y `borderRadius` de 40-55 %.
   - Se mueven con `sin`/`cos` del frame: amplitud 50-80 px, velocidad 0.008-0.013 y fase distinta en cada una.
   - Giran un poco (±12°).
   - Nunca hay un frame quieto.
2. **Entrada** (unos 2,5 s):
   - El logo o la mascota cae con un `spring` rebotón (`damping` 8, `stiffness` 110), estirándose y aplastándose.
   - El nombre aparece letra a letra: un `spring` por letra, con `delay: 14 + i*2.5` frames y subida de 70 px.
   - El lema entra unos 20 frames después.
   - Al final sale con un fundido y un desplazamiento lateral de unos 260 px, para dejar sitio al dispositivo.
3. **Dispositivo** (`Movil.tsx`, o navegador / terminal según el producto):
   - Marco dibujado en CSS: borde, radio, cámara y doble `boxShadow`, para que haya profundidad.
   - **Entra 0,5 s antes de que acabe la entrada**, con un `spring` lateral (desde unos 420 px). El solape evita
     huecos.
   - Movimiento continuo:
     - flota en vertical (±4 px, periodo de 4 s);
     - gira un poco (±0,5°, periodo de 6 s);
     - en cada tramo, un «respiro» de escala `1 + 0.04·sin²(π·p)`, que vuelve a 1 justo en las transiciones.
   - Dentro, un `TransitionSeries` con los tramos: `<Video muted trimBefore=... objectFit="cover">` y transición
     `slide({direction: "from-right"})` con `linearTiming` de `transicion` segundos.
4. **Rótulos** (`Rotulo.tsx`), en el lado contrario al dispositivo, uno por tramo, dentro de su `Sequence`:
   - Una barra de acento del color del tramo que crece de ancho (`spring`, delay 3).
   - Un título grande (unos 104 px, peso 800, `letterSpacing` negativo, `textWrap: "balance"`) que sube 60 px
     (delay 7).
   - Un subtítulo (unos 44 px, color secundario) que sube 40 px (delay 14).
   - Muelle común: `{damping: 16, stiffness: 110, mass: 0.8}`.
   - Sale con un fundido en los últimos 14 frames de su ranura, para que no se pise con el siguiente.
5. **Transición al cierre:** el dispositivo y los rótulos se funden juntos (de 14 frames antes del fin de los tramos
   a 6 después). El fondo sigue.
6. **Cierre** (unos 3 s):
   - El logo o la mascota baja con un `spring`.
   - Debajo, el nombre grande y una línea con 3 rasgos separados por «·».
   - Si hay mascota, un guiño a mitad del cierre.
   - Fundido final en los últimos 8 frames.
7. **Música:** un `<Audio>` con `volume` en función del frame. Sube de 0 a 1 en el primer segundo, baja a 0 en los
   últimos 1,5 s y se multiplica por el volumen del guion (unos 0.55).

### Reglas de animación
- **Todo con `spring()`.** Usa `interpolate()` solo para fundidos y `clamp` en los dos extremos. Nada de movimientos
  lineales, salvo las transiciones entre clips.
- **Escalonar siempre:** primero el elemento principal y luego lo secundario, con 4-7 frames entre uno y otro.
- **Solapar escenas:** ninguna escena empieza cuando acaba la anterior, sino un poco antes.
- **Movimiento ambiental continuo:** fondo, flotación y parpadeos. Eso es lo que hace que «se sienta vivo».
- **Todo depende de `useCurrentFrame()`:** nada de `Math.random()`, `Date` ni animaciones CSS. Si hace falta azar,
  `random(seed)` de Remotion.
- **Logo o mascota como componente React** a partir de su SVG, con props animables: parpadeo (unos 0,15 s cada
  2,5 s), rebote (escala Y +10 %, X −6 % con `transformOrigin` en la base), balanceo de accesorios y guiño.
- **Paleta en `paleta.ts`**, copiada de los tokens del producto: pares acento/tinte, color de papel y dos tintas
  (principal y suave).
- **Poco texto:** títulos de 3 a 5 palabras y subtítulos de 6 a 9. Si se puede decir con la imagen, sobra el texto.
- En vertical o cuadrado, el mismo guion con otro layout: dispositivo centrado y rótulos arriba o abajo. Cada formato
  es una `<Composition>` distinta.

## Fase 5 · Material real (si hay clips)

- Un script de grabación **automático y repetible** (`scripts/video/grabar-clips.*`), un clip por tramo:
  - **Estado conocido al empezar:** resolución, tema claro, escala de fuente 1.0, zona horaria y datos de ejemplo
    reales.
  - Los permisos van concedidos de antemano, para que no salga ningún diálogo.
  - Los toques se localizan por texto o accesibilidad (uiautomator, selectores de Playwright), no por coordenadas
    fijas.
  - Graba un poco más de lo necesario; el recorte lo hace `inicio` en el guion.
  - Desplazamientos lentos (unos 900 ms) y pausas para que se lea.
  - Al terminar, `trap` que **restaura** el dispositivo o el navegador.
  - Si un clip falla, sigue con el siguiente y al final avisa de cuál.
- Si el producto depende de la hora, de la red o de datos, prepara el estado fuera de la grabación.

## Fase 6 · Un solo comando: `scripts/video/promo.mjs`

Escríbelo en Node, que funciona igual en Windows, macOS y Linux. En Windows, `npx.cmd` y `npm.cmd` necesitan
`shell: true`, y el bash tiene que ser Git Bash, no el de System32. Opciones:
- `--grabar`: graba antes los clips.
- `--solo-grabar`.
- `--sin-render`: solo comprueba clips y dependencias.
- `--control`: saca 6 stills repartidos por el vídeo y una hoja de contacto 3×2 con Pillow.

Pasos:
1. Graba, si se ha pedido.
2. Copia los clips nuevos a `video/public/clips/`.
3. Falla con un remedio claro si falta alguno.
4. Ejecuta `npm ci` si no hay `node_modules`.
5. Renderiza con `npx remotion render src/index.ts <Id> ../build/promo/<nombre>-<ancho>x<alto>.mp4`.
6. Saca el control, si se ha pedido.
7. Resume ruta, tamaño y duración (ffprobe), más los pasos manuales de subida.

Sale con un código distinto de 0 si falla cualquier paso.

## Fase 7 · Control de calidad (lo haces tú antes de darme el vídeo)

- `npm run typecheck` sin errores.
- `node scripts/video/promo.mjs --control`. **Mira tú la hoja de contacto** (léela como imagen) y busca:
  - textos cortados o que se pisan;
  - escenas vacías;
  - diálogos o errores en los clips;
  - contraste insuficiente;
  - frases que prohíba la plataforma.
- Un still de un frame concreto con `npx remotion still ... --frame=N` cuando haya que comprobar algo puntual. Por
  ejemplo, que el producto se vea antes del segundo 10.
- ffprobe:
  - resolución y fps esperados (`1920,1080,30/1`);
  - duración dentro de ±2 s del objetivo;
  - pista de audio presente si hay música;
  - `pix_fmt` `yuv420p`.
- Si algo no cuadra, corrígelo y vuelve a renderizar. No me pases un vídeo que no hayas revisado.

## Fase 8 · Dejarlo repetible

- Crea una skill del proyecto en `.claude/skills/video-promo/SKILL.md` con:
  - cuándo usarla;
  - precondiciones;
  - pasos, con los comandos exactos;
  - validaciones de ffprobe;
  - Definition of Done;
  - qué es manual (la subida).
  Ponle `disable-model-invocation: true` para que solo se ejecute cuando yo la pida.
- Añade un `video/README.md` con los comandos y la nota de licencia.
- Si el proyecto tiene ADRs o un registro de decisiones, apunta la decisión: Remotion, licencia, render en local y
  no en el CI.
- Al final, dame:
  - la ruta del MP4;
  - la hoja de contacto;
  - cómo cambiar textos y tiempos (solo con `guion.ts`);
  - cómo previsualizar (`cd video && npm run studio`);
  - los pasos de subida. Para una ficha de tienda: YouTube como «No listado», no dirigido a niños, y pegar la URL
    `watch?v=`.

## Lo que no quiero
- Plantillas genéricas de stock ni textos de marketing vacíos («revoluciona tu forma de...»).
- Elementos quietos más de medio segundo, cortes secos o transiciones de PowerPoint (zoom giratorio, cortinillas).
- Música sin licencia clara, o fuentes que no se puedan usar.
- Renderizar en CI, versionar el MP4 o los clips, o subir nada a internet por mi cuenta.
