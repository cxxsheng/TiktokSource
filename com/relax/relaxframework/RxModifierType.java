package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum RxModifierType {
    Builtin(0),
    Composed(1),
    Computed(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    RxModifierType(long j) {
        this.value = j;
    }
}
