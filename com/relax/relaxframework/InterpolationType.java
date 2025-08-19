package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum InterpolationType {
    Raw(0),
    Signal(1),
    Reactive(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    InterpolationType(long j) {
        this.value = j;
    }
}
