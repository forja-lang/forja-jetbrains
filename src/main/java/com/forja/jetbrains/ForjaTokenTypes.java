package com.forja.jetbrains;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.tree.TokenType;

public final class ForjaTokenTypes {
    private ForjaTokenTypes() {}

    public static final IElementType KEYWORD = new TokenType("FORJA_KEYWORD");
    public static final IElementType TYPE = new TokenType("FORJA_TYPE");
    public static final IElementType FUNCTION = new TokenType("FORJA_FUNCTION");
    public static final IElementType BUILTIN = new TokenType("FORJA_BUILTIN");
    public static final IElementType STRING = new TokenType("FORJA_STRING");
    public static final IElementType NUMBER = new TokenType("FORJA_NUMBER");
    public static final IElementType COMMENT = new TokenType("FORJA_COMMENT");
    public static final IElementType OPERATOR = new TokenType("FORJA_OPERATOR");
    public static final IElementType PUNCTUATION = new TokenType("FORJA_PUNCTUATION");
    public static final IElementType IDENTIFIER = new TokenType("FORJA_IDENTIFIER");
}
