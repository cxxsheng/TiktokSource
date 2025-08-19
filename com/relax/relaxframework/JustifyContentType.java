package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum JustifyContentType {
    Start(0),
    Center(1),
    End(2),
    SpaceBetween(3),
    SpaceAround(4),
    SpaceEvenly(5),
    Stretch(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    JustifyContentType(int i) {
        this.value = i;
    }
}
