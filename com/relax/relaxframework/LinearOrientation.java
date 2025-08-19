package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum LinearOrientation {
    Horizontal(0),
    Vertical(1),
    HorizontalReverse(2),
    VerticalReverse(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LinearOrientation(int i) {
        this.value = i;
    }
}
