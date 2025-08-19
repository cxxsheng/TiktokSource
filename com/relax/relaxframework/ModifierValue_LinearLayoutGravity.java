package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_LinearLayoutGravity {
    None(0),
    Top(1),
    Bottom(2),
    Left(3),
    Right(4),
    CenterVertical(5),
    CenterHorizontal(6),
    FillVertical(7),
    FillHorizontal(8),
    Center(9),
    Stretch(10),
    Start(11),
    End(12);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_LinearLayoutGravity(int i) {
        this.value = i;
    }
}
