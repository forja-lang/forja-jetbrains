package com.forja.jetbrains;

import com.intellij.execution.configurations.GeneralCommandLine;
import com.intellij.execution.process.CapturingProcessHandler;
import com.intellij.execution.process.ProcessOutput;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

public abstract class ForjaAction extends AnAction {
    protected abstract String subcomando();

    @Override
    public void actionPerformed(@NotNull AnActionEvent event) {
        Project project = event.getProject();
        VirtualFile file = event.getData(CommonDataKeys.VIRTUAL_FILE);
        if (project == null || file == null || !"fa".equalsIgnoreCase(file.getExtension())) {
            Messages.showWarningDialog("Abrí un archivo .fa primero.", "Forja");
            return;
        }
        try {
            GeneralCommandLine cmd = new GeneralCommandLine("forja")
                .withParameters(subcomando(), file.getPath())
                .withWorkDirectory(project.getBasePath());
            CapturingProcessHandler handler = new CapturingProcessHandler(cmd);
            ProcessOutput output = handler.runProcess(120000);
            String texto = output.getStdout() + output.getStderr();
            if (texto.isBlank()) {
                texto = "(sin salida · código " + output.getExitCode() + ")";
            }
            if (output.getExitCode() == 0) {
                Messages.showInfoMessage(texto, "Forja: " + subcomando());
            } else {
                Messages.showErrorDialog(texto, "Forja: " + subcomando() + " (código " + output.getExitCode() + ")");
            }
        } catch (Exception e) {
            Messages.showErrorDialog(e.getMessage() == null ? e.toString() : e.getMessage(), "Forja: " + subcomando());
        }
    }
}
