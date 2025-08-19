package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ComputedState {
    Clean(0),
    Dirty(1),
    Checked(2),
    Computing(3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ComputedState(long j) {
        this.value = j;
    }
}
