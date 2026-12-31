package com.forja.jetbrains;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.TokenType;

public final class ForjaTokenTypes {
    private ForjaTokenTypes() {}

    public static final IElementType KEYWORD = new IElementType("FORJA_KEYWORD", ForjaLanguage.INSTANCE);
    public static final IElementType TYPE = new IElementType("FORJA_TYPE", ForjaLanguage.INSTANCE);
    public static final IElementType FUNCTION = new IElementType("FORJA_FUNCTION", ForjaLanguage.INSTANCE);
    public static final IElementType BUILTIN = new IElementType("FORJA_BUILTIN", ForjaLanguage.INSTANCE);
    public static final IElementType STRING = new IElementType("FORJA_STRING", ForjaLanguage.INSTANCE);
    public static final IElementType NUMBER = new IElementType("FORJA_NUMBER", ForjaLanguage.INSTANCE);
    public static final IElementType COMMENT = new IElementType("FORJA_COMMENT", ForjaLanguage.INSTANCE);
    public static final IElementType OPERATOR = new IElementType("FORJA_OPERATOR", ForjaLanguage.INSTANCE);
    public static final IElementType PUNCTUATION = new IElementType("FORJA_PUNCTUATION", ForjaLanguage.INSTANCE);
    public static final IElementType IDENTIFIER = new IElementType("FORJA_IDENTIFIER", ForjaLanguage.INSTANCE);
}
