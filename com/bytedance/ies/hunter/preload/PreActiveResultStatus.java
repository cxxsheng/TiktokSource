package com.bytedance.ies.hunter.preload;

/* loaded from: classes13.dex */
public enum PreActiveResultStatus {
    FAILED("failed"),
    SUCCESS("success");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    PreActiveResultStatus(String str) {
        this.value = str;
    }
}
