package com.bytedance.bdp.serviceapi.defaults.ui.model;

/* loaded from: classes4.dex */
public final class AlertBeforeUnloadConfig {
    public String cancelText;
    public String confirmText;
    public boolean enable;
    public String message;

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setCancelText(String str) {
        this.cancelText = str;
    }

    public final void setConfirmText(String str) {
        this.confirmText = str;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public AlertBeforeUnloadConfig(boolean z, String str, String str2, String str3) {
        this.enable = z;
        this.message = str;
        this.cancelText = str2;
        this.confirmText = str3;
    }
}
