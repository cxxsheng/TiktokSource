package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum BidSource {
    Schema(0),
    Default(1);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    BidSource(long j) {
        this.value = j;
    }
}
