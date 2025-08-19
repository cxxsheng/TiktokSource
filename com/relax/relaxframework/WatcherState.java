package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum WatcherState {
    Watching(0),
    Pending(1);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    WatcherState(long j) {
        this.value = j;
    }
}
