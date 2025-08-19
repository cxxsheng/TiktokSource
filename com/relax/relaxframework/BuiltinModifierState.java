package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum BuiltinModifierState {
    Init(0),
    Locked(1);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    BuiltinModifierState(long j) {
        this.value = j;
    }
}
