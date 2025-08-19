package com.relax.relaxframework;

/* loaded from: classes13.dex */
public enum ModifierValue_AnimationDirection {
    Normal(0),
    Reverse(1),
    Alternate(2),
    AlternateReverse(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_AnimationDirection(int i) {
        this.value = i;
    }
}
