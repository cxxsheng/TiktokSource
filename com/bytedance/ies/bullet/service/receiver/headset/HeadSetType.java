package com.bytedance.ies.bullet.service.receiver.headset;

/* loaded from: classes3.dex */
public enum HeadSetType {
    BLUETOOTH("bluetooth"),
    WIRED("wired"),
    UNKNOWN("unknown");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    HeadSetType(String str) {
        this.value = str;
    }
}
