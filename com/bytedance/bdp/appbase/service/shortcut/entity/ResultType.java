package com.bytedance.bdp.appbase.service.shortcut.entity;

/* loaded from: classes3.dex */
public enum ResultType {
    PERMISSION_DENY("permission_denied"),
    ROM_PERMISSION_DENY("rom_permission_denied"),
    DEVICE_UNSUPPORTED("device_unsupported"),
    FEATURE_UNSUPPORTED("feature is not supported in app"),
    SAME_SHORTCUT("shortcut is exist and shortcut info same"),
    NEED_UPDATE("shortcut is exist but need update"),
    INSTALL_SUCCESS("add shortcut success"),
    INSTALL_FAIL("add shortcut fail"),
    NATIVE_EXCEPTION("native exception"),
    TIME_OUT("time out"),
    USER_CANCEL("user cancel"),
    PROCESS_FINISH("process finish"),
    ACTIVITY_IS_NULL("current activity is null");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ResultType(String str) {
        this.value = str;
    }
}
