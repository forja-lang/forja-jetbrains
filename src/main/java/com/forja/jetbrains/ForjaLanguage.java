package com.forja.jetbrains;

import com.intellij.lang.Language;

public final class ForjaLanguage extends Language {
    public static final ForjaLanguage INSTANCE = new ForjaLanguage();

    private ForjaLanguage() {
        super("Forja");
    }
}
