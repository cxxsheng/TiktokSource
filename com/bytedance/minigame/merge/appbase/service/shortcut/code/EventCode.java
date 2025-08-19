package com.bytedance.minigame.merge.appbase.service.shortcut.code;

/* loaded from: classes51.dex */
public enum EventCode {
    SUCCESS(0),
    INSTALL_ERROR(1),
    DOWNLOAD_ERROR(2),
    PERMISSION_DENY(3),
    DOWNLOAD_CANCEL(4);

    public int code;

    public int getCode() {
        return this.code;
    }

    EventCode(int i) {
        this.code = i;
    }
}
