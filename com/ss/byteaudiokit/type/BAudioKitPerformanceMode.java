package com.ss.byteaudiokit.type;

/* loaded from: classes12.dex */
public enum BAudioKitPerformanceMode {
    None(0),
    POWER_SAVING(1),
    LOW_LATENCY(2);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitPerformanceMode(int i) {
        this.value = i;
    }
}
