package com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity;

/* loaded from: classes3.dex */
public class ShortcutRequest {
    public int requestCaller;
    public ShortcutEntity shortcutEntity;
    public boolean showGuideDialog;
    public boolean triggerByMicroApk;

    public int getRequestCaller() {
        return this.requestCaller;
    }

    public ShortcutEntity getShortcutEntity() {
        return this.shortcutEntity;
    }

    public boolean isShowGuideDialog() {
        return this.showGuideDialog;
    }

    public boolean isTriggerByMicroApk() {
        return this.triggerByMicroApk;
    }

    public String getEnterFrom() {
        int i = this.requestCaller;
        if (i != 1) {
            if (i != 2) {
                if (i != 6) {
                    return "unknown";
                }
                return "user_exit";
            }
            return "user_setting";
        }
        return "api";
    }

    public void setTriggerByMicroApk(boolean z) {
        this.triggerByMicroApk = z;
    }

    public ShortcutRequest(int i, ShortcutEntity shortcutEntity) {
        this.showGuideDialog = true;
        this.requestCaller = i;
        this.shortcutEntity = shortcutEntity;
    }

    public ShortcutRequest(int i, ShortcutEntity shortcutEntity, boolean z) {
        this.requestCaller = i;
        this.shortcutEntity = shortcutEntity;
        this.showGuideDialog = z;
    }
}
