package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum WebviewType {
    TTWebView(0),
    System(1),
    Unknown(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    WebviewType(long j) {
        this.value = j;
    }
}
