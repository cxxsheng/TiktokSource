package com.bytedance.salamander.anniex;

/* loaded from: classes13.dex */
public enum ManualState {
    DEFAULT(0),
    ON(1),
    OFF(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ManualState(long j) {
        this.value = j;
    }
}
