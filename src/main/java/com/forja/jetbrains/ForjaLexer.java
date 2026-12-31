package com.forja.jetbrains;

import com.intellij.lexer.LexerBase;
import com.intellij.lexer.LexerPosition;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ForjaLexer extends LexerBase {
    private static final Set<String> KEYWORDS = Set.of(
        "importar", "variable", "var", "constante", "const", "mut", "si", "sino", "o",
        "mientras", "para", "repetir", "romper", "continuar", "funcion", "fun", "retornar",
        "clase", "constructor", "nuevo", "prestado", "tipo", "coincidir", "caso", "BD",
        "externo", "externa", "hilo", "canal", "enviar", "recibir", "unir", "rasgo",
        "implementa", "donde", "seleccionar", "tiempo", "otro", "cuando", "requiere",
        "asegura", "siempre", "resultado", "anterior", "este", "asincrona", "verdadero",
        "falso", "nulo"
    );
    private static final Set<String> TYPES = Set.of(
        "Entero", "Decimal", "Texto", "Booleano", "Nulo", "Exacto", "Arreglo", "Mapa",
        "Resultado", "Opcion", "Funcion", "CanalEmisor", "CanalReceptor", "Tarea",
        "Ok", "Error", "Alguno", "Ninguno"
    );
    private static final Set<String> BUILTINS = Set.of(
        "escribir", "leer", "asegurar", "longitud", "aleatorio", "redondear", "potencia",
        "raiz", "maximo", "minimo", "concatenar", "insertar", "eliminar", "contiene",
        "claves", "valores", "a_caracter", "a_texto", "a_entero", "a_decimal", "es_entero",
        "es_texto", "es_decimal", "es_booleano", "es_lista", "es_mapa", "es_nulo",
        "es_arreglo", "tiempo_actual", "esperar", "abrir_archivo", "leer_archivo",
        "escribir_archivo", "crear_directorio", "existe_archivo"
    );

    private CharSequence buffer = "";
    private int endOffset = 0;
    private int tokenStart = 0;
    private int tokenEnd = 0;
    private IElementType tokenType = null;

    @Override
    public void start(@NotNull CharSequence buffer, int startOffset, int endOffset, int initialState) {
        this.buffer = buffer;
        this.endOffset = endOffset;
        int offset = Math.max(0, Math.min(startOffset, endOffset));
        locateToken(offset);
    }

    private static boolean esLetra(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' || c >= 128;
    }

    private static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    private static boolean esOperador(char c) {
        return "+-*/%=<>!&|:".indexOf(c) >= 0;
    }

    private static boolean esPuntuacion(char c) {
        return "{}()[];,.?@".indexOf(c) >= 0;
    }

    private void locateToken(int offset) {
        tokenStart = offset;
        if (offset >= endOffset) {
            tokenEnd = endOffset;
            tokenType = null;
            return;
        }
        char c = buffer.charAt(offset);
        if (Character.isWhitespace(c)) {
            int i = offset + 1;
            while (i < endOffset && Character.isWhitespace(buffer.charAt(i))) i++;
            tokenEnd = i;
            tokenType = TokenType.WHITE_SPACE;
            return;
        }
        if (c == '/' && offset + 1 < endOffset && buffer.charAt(offset + 1) == '/') {
            tokenEnd = lineaFin(offset + 2);
            tokenType = ForjaTokenTypes.COMMENT;
            return;
        }
        if (c == '#') {
            tokenEnd = lineaFin(offset + 1);
            tokenType = ForjaTokenTypes.COMMENT;
            return;
        }
        if (c == '/' && offset + 1 < endOffset && buffer.charAt(offset + 1) == '*') {
            int i = offset + 2;
            while (i + 1 < endOffset && !(buffer.charAt(i) == '*' && buffer.charAt(i + 1) == '/')) i++;
            tokenEnd = Math.min(endOffset, i + 2);
            tokenType = ForjaTokenTypes.COMMENT;
            return;
        }
        if (c == '"' || c == '\'') {
            int i = offset + 1;
            while (i < endOffset) {
                if (buffer.charAt(i) == '\\' && i + 1 < endOffset) {
                    i += 2;
                    continue;
                }
                if (buffer.charAt(i) == c) {
                    i++;
                    break;
                }
                i++;
            }
            tokenEnd = i;
            tokenType = ForjaTokenTypes.STRING;
            return;
        }
        if (esDigito(c)) {
            int i = offset + 1;
            while (i < endOffset && (esDigito(buffer.charAt(i)) || buffer.charAt(i) == '.')) i++;
            tokenEnd = i;
            tokenType = ForjaTokenTypes.NUMBER;
            return;
        }
        if (esLetra(c)) {
            int i = offset + 1;
            while (i < endOffset && (esLetra(buffer.charAt(i)) || esDigito(buffer.charAt(i)))) i++;
            String palabra = buffer.subSequence(offset, i).toString();
            tokenEnd = i;
            if (KEYWORDS.contains(palabra)) tokenType = ForjaTokenTypes.KEYWORD;
            else if (TYPES.contains(palabra)) tokenType = ForjaTokenTypes.TYPE;
            else if (BUILTINS.contains(palabra)) tokenType = ForjaTokenTypes.BUILTIN;
            else {
                int j = i;
                while (j < endOffset && Character.isWhitespace(buffer.charAt(j))) j++;
                if (j < endOffset && buffer.charAt(j) == '(') tokenType = ForjaTokenTypes.FUNCTION;
                else tokenType = ForjaTokenTypes.IDENTIFIER;
            }
            return;
        }
        if (esOperador(c)) {
            int i = offset + 1;
            if (i < endOffset) {
                char d = buffer.charAt(i);
                if (c == '-' && d == '>' || c == '=' && d == '>' || c == '=' && d == '='
                    || c == '!' && d == '=' || c == '>' && d == '=' || c == '<' && d == '='
                    || c == '&' && d == '&' || c == '|' && d == '|' || c == '+' && d == '='
                    || c == '-' && d == '=' || c == '*' && d == '=' || c == '/' && d == '='
                    || c == '%' && d == '=' || c == '+' && d == '+' || c == '-' && d == '-') {
                    i++;
                }
            }
            tokenEnd = i;
            tokenType = ForjaTokenTypes.OPERATOR;
            return;
        }
        if (esPuntuacion(c)) {
            tokenEnd = offset + 1;
            tokenType = ForjaTokenTypes.PUNCTUATION;
            return;
        }
        tokenEnd = offset + 1;
        tokenType = ForjaTokenTypes.IDENTIFIER;
    }

    private int lineaFin(int desde) {
        int i = Math.max(0, desde);
        while (i < endOffset && buffer.charAt(i) != '\n') i++;
        return i;
    }

    @Override
    public int getState() {
        return 0;
    }

    @Override
    public @Nullable IElementType getTokenType() {
        return tokenType;
    }

    @Override
    public int getTokenStart() {
        return tokenStart;
    }

    @Override
    public int getTokenEnd() {
        return tokenEnd;
    }

    @Override
    public void advance() {
        locateToken(tokenEnd);
    }

    @Override
    public @NotNull LexerPosition getCurrentPosition() {
        return new LexerPosition() {
            @Override
            public int getOffset() {
                return tokenStart;
            }

            @Override
            public int getState() {
                return 0;
            }

            @Override
            public boolean getLeftBias() {
                return false;
            }
        };
    }

    @Override
    public void restore(@NotNull LexerPosition position) {
        locateToken(position.getOffset());
    }

    @Override
    public @NotNull CharSequence getBufferSequence() {
        return buffer;
    }

    @Override
    public int getBufferEnd() {
        return endOffset;
    }
}
