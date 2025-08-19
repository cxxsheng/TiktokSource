package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_FlexAlign {
    Auto(0),
    Stretch(1),
    Start(2),
    End(3),
    Center(4),
    Baseline(5);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_FlexAlign(int i) {
        this.value = i;
    }
}
