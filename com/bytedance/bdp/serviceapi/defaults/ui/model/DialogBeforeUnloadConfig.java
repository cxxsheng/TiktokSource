package com.bytedance.bdp.serviceapi.defaults.ui.model;

/* loaded from: classes4.dex */
public final class DialogBeforeUnloadConfig {
    public AlertBeforeUnloadConfig alertConfig;
    public CustomDialogBeforeUnloadConfig customDialogConfig;

    public final AlertBeforeUnloadConfig getAlertConfig() {
        return this.alertConfig;
    }

    public final CustomDialogBeforeUnloadConfig getCustomDialogConfig() {
        return this.customDialogConfig;
    }

    public DialogBeforeUnloadConfig() {
        this(null, null);
    }

    public final void setAlertConfig(AlertBeforeUnloadConfig alertBeforeUnloadConfig) {
        this.alertConfig = alertBeforeUnloadConfig;
    }

    public final void setCustomDialogConfig(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        this.customDialogConfig = customDialogBeforeUnloadConfig;
    }

    public DialogBeforeUnloadConfig(AlertBeforeUnloadConfig alertBeforeUnloadConfig, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        this.alertConfig = alertBeforeUnloadConfig;
        this.customDialogConfig = customDialogBeforeUnloadConfig;
    }
}
