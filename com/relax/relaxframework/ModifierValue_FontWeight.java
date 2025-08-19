package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValue_FontWeight {
    Normal(0),
    Bold(1),
    k100(2),
    k200(3),
    k300(4),
    k400(5),
    k500(6),
    k600(7),
    k700(8),
    k800(9),
    k900(10);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValue_FontWeight(int i) {
        this.value = i;
    }
}
