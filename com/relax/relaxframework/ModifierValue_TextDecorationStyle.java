package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_TextDecorationStyle {
    Solid(4),
    Double(8),
    Dotted(16),
    Dashed(32),
    Wavy(64);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_TextDecorationStyle(int i) {
        this.value = i;
    }
}
