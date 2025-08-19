package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum TimingFunction_Type___ {
    Linear(0),
    EaseIn(1),
    EaseOut(2),
    EaseInEaseOut(3),
    SquareBezier(4),
    CubicBezier(5),
    Steps(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TimingFunction_Type___(int i) {
        this.value = i;
    }
}
