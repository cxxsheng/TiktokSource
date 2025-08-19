package com.bytedance.locallife.dito.data;

/* loaded from: classes32.dex */
public enum DitoConstantType {
    Null(0),
    String(1),
    Object(2),
    Array(3),
    Number(4);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    DitoConstantType(int i) {
        this.value = i;
    }
}
