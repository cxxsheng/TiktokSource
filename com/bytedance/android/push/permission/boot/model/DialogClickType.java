package com.bytedance.android.push.permission.boot.model;

import X.C451160Hfr;

/* loaded from: classes3.dex */
public enum DialogClickType {
    OUT_APP("out_app"),
    IN_APP("in_app"),
    SYSTEM_PUSH_DIALOG("system_push_dialog"),
    CANCEL("cancel");

    public static final C451160Hfr Companion = new Object() { // from class: X.0Hfr
    };
    public final String type;

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }

    DialogClickType(String str) {
        this.type = str;
    }
}
