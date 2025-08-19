package com.ss.android.portrait.api;

/* loaded from: classes36.dex */
public enum PortraitDataType {
    INT("int"),
    BOOL("bool"),
    DOUBLE("double"),
    STRING("string"),
    UNKNOWN("unknown");

    public final String type;

    public final String getType() {
        return this.type;
    }

    PortraitDataType(String str) {
        this.type = str;
    }
}
