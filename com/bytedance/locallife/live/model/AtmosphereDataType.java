package com.bytedance.locallife.live.model;

/* loaded from: classes47.dex */
public enum AtmosphereDataType {
    Default(0),
    SoldCount(1),
    Stock(2),
    ExclusivePrice(3),
    ExclusiveChannel(4),
    ReviewCount(5),
    SoldCount30Day(6),
    Repurchase(7),
    ReviewRating(8),
    Refund(9);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    AtmosphereDataType(int i) {
        this.value = i;
    }
}
