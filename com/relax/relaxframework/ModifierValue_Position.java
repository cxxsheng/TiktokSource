package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_Position {
    Absolute(0),
    Relative(1),
    Fixed(2),
    Sticky(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_Position(int i) {
        this.value = i;
    }
}
