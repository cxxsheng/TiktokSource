package com.bytedance.ies.argus.api.params;

/* loaded from: classes26.dex */
public enum TimestampStatus {
    UNKNOWN("unknown"),
    LessOrEqual("le"),
    Greater("g");

    public final String strValue;

    public final String getStrValue() {
        return this.strValue;
    }

    TimestampStatus(String str) {
        this.strValue = str;
    }
}
