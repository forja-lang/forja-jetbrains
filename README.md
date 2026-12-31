# forja-jetbrains

Plugin de IntelliJ IDEA / JetBrains IDEs para el lenguaje Forja (fa).

Incluye:

- Tipo de archivo `.fa` y lenguaje `Forja`.
- Resaltado de sintaxis con la paleta de la app (lexer propio).
- Acciones con atajos: **ejecutar**, **compilar**, **aot** y **transmitir**.
- Compatible con el LSP `forja-lsp` mediante el plugin **LSP4IJ** (ver abajo).

## Compilar

```bash
cd forja-jetbrains
./gradlew buildPlugin
```

El plugin queda en `build/distributions/`. Requiere JDK 17+ y un IDE JetBrains 2023.3+.

## Atajos

| Atajo | Acción |
|---|---|
| `Ctrl+Alt+R` | `forja ejecutar <archivo.fa>` |
| `Ctrl+Alt+B` | `forja compilar <archivo.fa>` |
| `Ctrl+Alt+A` | `forja aot <archivo.fa>` |
| `Ctrl+Alt+H` | `forja transmitir <archivo.fa>` |

Las acciones se ejecutan desde el archivo `.fa` activo y muestran la salida de la CLI en un diálogo.

## LSP y debugger

Para autocompletado/diagnósticos instalá el plugin **LSP4IJ** y agregá un servidor de lenguaje:

- Command: `forja-lsp`
- Mappings: `Forja (fa)` / `.fa`

El debugger DAP se puede conectar con un plugin DAP compatible usando:

- Command: `forja-dap`
- Configuración: `type = forja`, `request = launch`, `program = <archivo.fa>`

## Paleta

| Token | Color |
|---|---|
| keyword | `#ff8c69` |
| type | `#82b1ff` |
| function/builtin | `#ffd666` |
| string | `#a3e68f` |
| number | `#ffb74d` |
| comment | `#8e807a` |
| operator/punctuation | `#b0a09a` |
| variable | `#f5ede8` |
| fondo del editor | `#080607` |
