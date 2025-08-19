package com.bytedance.timonbase.v2.kit;

/* loaded from: classes21.dex */
public enum Domain {
    Security("security"),
    Privacy("privacy"),
    Test("test");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    Domain(String str) {
        this.value = str;
    }
}
