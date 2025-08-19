package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum FlexWrap {
    Wrap(0),
    NoWrap(1),
    WrapReverse(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    FlexWrap(int i) {
        this.value = i;
    }
}
