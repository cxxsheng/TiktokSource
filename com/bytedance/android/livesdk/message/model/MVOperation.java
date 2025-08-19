package com.bytedance.android.livesdk.message.model;

/* loaded from: classes51.dex */
public enum MVOperation {
    MVOperation_Unknown(0),
    MVOperation_Start(1),
    MVOperation_Close(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    MVOperation(int i) {
        this.value = i;
    }
}
