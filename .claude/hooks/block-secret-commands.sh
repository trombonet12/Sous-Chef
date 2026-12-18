#!/usr/bin/env bash
# PreToolUse (Bash|PowerShell): bloquea comandos que imprimirían o filtrarían secretos, y operaciones
# remotas peligrosas. Defensa best-effort; la protección principal son las reglas deny de
# .claude/settings.json. Falla CERRADO.
set -u
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
if ! CMD="$(node "$DIR/hook-input.mjs" command)"; then
  echo "BLOQUEADO: no se pudo leer la entrada del hook (fallo cerrado)." >&2
  exit 2
fi
block() {
  echo "BLOQUEADO: el comando podría exponer secretos o tocar el remoto de forma peligrosa ($1). Consulta nombres, nunca valores; usa un script que no imprima." >&2
  exit 2
}
# Sin procesos externos: en Windows cada fork cuesta 0,2-0,3 s (antivirus) y con ~35 grep el hook tardaba 9 s por
# comando. Misma semántica que `grep -iE` línea a línea, con [[ =~ ]] (ERE) y nocasematch.
shopt -s nocasematch
has() {
  local l
  for l in "${LINES[@]}"; do [[ $l =~ $1 ]] && return 0; done
  return 1
}
# .env.example es público: se elimina antes de comprobar lecturas de .env
C="${CMD//.env.example/}"
mapfile -t LINES <<<"$C"
READERS='(cat|less|more|head|tail|type|bat|nl|strings|xxd|od|sed|awk|grep|rg|cut|base64|get-content|gc|select-string|sls)'
SENSITIVE='(\.env([^[:alnum:]]|$)|local\.properties|[/\\~]\.souschef|[/\\~]\.trombito|supabase\.env|supabase[/\\]\.temp|\.p12|\.pfx|\.jks|\.keystore|\.pem|id_rsa|id_ed25519|\.ssh[/\\])'
B='(^|[^[:alnum:]_-])'
has "$B$READERS[[:space:]][^|;&]*$SENSITIVE" && block "lectura de archivo sensible"
has "${B}(cp|copy|copy-item|scp)[[:space:]][^|;&]*$SENSITIVE" && block "copia de archivo sensible"
# Variables de entorno
has "${B}printenv([^[:alnum:]_-]|$)" && block "printenv"
if has '(^|[;&|][[:space:]]*)env[[:space:]]*($|[;&|])'; then
  has '(^|[;&|][[:space:]]*)env[[:space:]]*\|[[:space:]]*(grep[[:space:]]+-c|wc)([[:space:]]|$)' || block "env sin filtro"
fi
has '(^|[;&|][[:space:]]*)set[[:space:]]*($|[;&|])' && block "set sin argumentos"
has "${B}(export[[:space:]]+-p|declare[[:space:]]+-[px]|compgen[[:space:]]+-v)" && block "listado de variables"
has '(get-childitem|gci|dir|ls)[[:space:]]+env:' && block "listado de variables de entorno"
has '(echo|printf|write-output|write-host)[^|;&]*\$(\{)?(env:)?[[:alnum:]_]*(key|secret|token|password|passwd)' && block "eco de variable sensible"
has '\$env:[[:alnum:]_]*(key|secret|token|password|passwd)' && block "lectura de variable sensible en PowerShell"
has 'getenvironmentvariable' && block "lectura de variables con .NET"
has "${B}(node|deno|bun|python3?|py)[[:space:]][^|;&]*(-e|-p|--eval|--print|-c)[[:space:]].*(process\.env|os\.environ|deno\.env)" && block "variables de entorno en código inline"
# Git: push permitido (solo a origin, sin forzar); nunca add forzado ni push --force
has "${B}git([[:space:]]+-C[[:space:]]+[^[:space:]]+)?[[:space:]]+push[^|;&]*[[:space:]](-f|--force|--force-with-lease|--mirror|--delete)([[:space:]=]|$)" && block "git push forzado"
has "${B}git([[:space:]]+-C[[:space:]]+[^[:space:]]+)?[[:space:]]+add([[:space:]][^|;&]*)?[[:space:]](-f|--force)([[:space:]]|$)" && block "git add forzado"
# Supabase: claves y operaciones remotas peligrosas
has "${B}supabase[[:space:]]+secrets[[:space:]]+(set|unset)" && block "supabase secrets set/unset (solo el usuario)"
has "${B}supabase[[:space:]]+projects[[:space:]]+api-keys" && block "supabase projects api-keys"
has "${B}supabase[[:space:]]+db[[:space:]]+dump" && block "supabase db dump"
has "${B}supabase[[:space:]]+status" && block "supabase status imprime claves locales"
if has "${B}(supabase[[:space:]]+start|pnpm[[:space:]]+(run[[:space:]]+)?db:start)"; then
  has '>[[:space:]]*[^[:space:]&]' || block "supabase start imprime claves locales (redirige la salida)"
fi
exit 0
