package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_Visibility {
    Hidden(0),
    Visible(1),
    None(2),
    Collapse(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_Visibility(int i) {
        this.value = i;
    }
}
