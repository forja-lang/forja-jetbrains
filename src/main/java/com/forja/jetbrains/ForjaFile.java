package com.forja.jetbrains;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;

public class ForjaFile extends PsiFileBase {
    public ForjaFile(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, ForjaLanguage.INSTANCE);
    }

    @Override
    public @NotNull FileType getFileType() {
        return ForjaFileType.INSTANCE;
    }
}
