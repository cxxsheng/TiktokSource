package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum LinearCrossGravity {
    None(0),
    Start(1),
    End(2),
    Center(3),
    Stretch(4);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LinearCrossGravity(int i) {
        this.value = i;
    }
}
