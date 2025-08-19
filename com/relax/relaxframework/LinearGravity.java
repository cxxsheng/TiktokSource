package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum LinearGravity {
    None(0),
    Top(1),
    Bottom(2),
    Left(3),
    Right(4),
    CenterVertical(5),
    CenterHorizontal(6),
    SpaceBetween(7),
    Start(8),
    End(9),
    Center(10);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LinearGravity(int i) {
        this.value = i;
    }
}
