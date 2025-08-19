package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_TextAlign {
    Left(0),
    Center(1),
    Right(2),
    Start(3),
    End(4),
    Justify(5);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_TextAlign(int i) {
        this.value = i;
    }
}
