package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_BorderStyle {
    Solid(0),
    Dashed(1),
    Dotted(2),
    Double(3),
    Groove(4),
    Ridge(5),
    Inset(6),
    Outset(7),
    Hide(8),
    None(9);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_BorderStyle(int i) {
        this.value = i;
    }
}
