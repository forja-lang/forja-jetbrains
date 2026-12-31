package com.forja.jetbrains;

import com.intellij.openapi.fileTypes.LanguageFileType;
import javax.swing.Icon;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ForjaFileType extends LanguageFileType {
    public static final ForjaFileType INSTANCE = new ForjaFileType();

    private ForjaFileType() {
        super(ForjaLanguage.INSTANCE);
    }

    @Override
    public @NotNull String getName() {
        return "Forja";
    }

    @Override
    public @NotNull String getDescription() {
        return "Archivo Forja (.fa)";
    }

    @Override
    public @NotNull String getDefaultExtension() {
        return "fa";
    }

    @Override
    public @Nullable Icon getIcon() {
        return null;
    }
}
