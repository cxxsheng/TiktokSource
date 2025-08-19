package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum SLEndToEndStatus {
    Success(0),
    Fail(1),
    Cancel(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    SLEndToEndStatus(long j) {
        this.value = j;
    }
}
