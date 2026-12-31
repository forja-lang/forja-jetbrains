package com.forja.jetbrains;

import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.tree.IElementType;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class ForjaSyntaxHighlighter extends SyntaxHighlighterBase {
    private static final Map<IElementType, TextAttributesKey> KEYS = new HashMap<>();

    public static final TextAttributesKey KEYWORD = key("FORJA_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey TYPE = key("FORJA_TYPE", DefaultLanguageHighlighterColors.CLASS_NAME);
    public static final TextAttributesKey FUNCTION = key("FORJA_FUNCTION", DefaultLanguageHighlighterColors.FUNCTION_DECLARATION);
    public static final TextAttributesKey BUILTIN = key("FORJA_BUILTIN", DefaultLanguageHighlighterColors.PREDEFINED_SYMBOL);
    public static final TextAttributesKey STRING = key("FORJA_STRING", DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey NUMBER = key("FORJA_NUMBER", DefaultLanguageHighlighterColors.NUMBER);
    public static final TextAttributesKey COMMENT = key("FORJA_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT);
    public static final TextAttributesKey OPERATOR = key("FORJA_OPERATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN);
    public static final TextAttributesKey PUNCTUATION = key("FORJA_PUNCTUATION", DefaultLanguageHighlighterColors.BRACES);
    public static final TextAttributesKey IDENTIFIER = key("FORJA_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER);

    static {
        KEYS.put(ForjaTokenTypes.KEYWORD, KEYWORD);
        KEYS.put(ForjaTokenTypes.TYPE, TYPE);
        KEYS.put(ForjaTokenTypes.FUNCTION, FUNCTION);
        KEYS.put(ForjaTokenTypes.BUILTIN, BUILTIN);
        KEYS.put(ForjaTokenTypes.STRING, STRING);
        KEYS.put(ForjaTokenTypes.NUMBER, NUMBER);
        KEYS.put(ForjaTokenTypes.COMMENT, COMMENT);
        KEYS.put(ForjaTokenTypes.OPERATOR, OPERATOR);
        KEYS.put(ForjaTokenTypes.PUNCTUATION, PUNCTUATION);
        KEYS.put(ForjaTokenTypes.IDENTIFIER, IDENTIFIER);
    }

    private static TextAttributesKey key(String name, TextAttributesKey fallback) {
        return TextAttributesKey.createTextAttributesKey(name, fallback);
    }

    @Override
    public @NotNull com.intellij.lexer.Lexer getHighlightingLexer() {
        return new ForjaLexer();
    }

    @Override
    public @NotNull TextAttributesKey[] getTokenHighlights(IElementType tokenType) {
        TextAttributesKey key = KEYS.get(tokenType);
        if (key == null) return TextAttributesKey.EMPTY_ARRAY;
        return new TextAttributesKey[]{key};
    }
}
