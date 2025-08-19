package com.bytedance.timonbase.utils;

/* loaded from: classes21.dex */
public enum EnumUtils$Priority {
    LOW(-10),
    MIDDLE(0),
    HIGH(10);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    EnumUtils$Priority(int i) {
        this.value = i;
    }
}
