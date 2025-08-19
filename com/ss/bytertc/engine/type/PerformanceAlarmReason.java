package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum PerformanceAlarmReason {
    BANDWIDTH_FALLBACKED(0),
    BANDWIDTH_RESUMED(1),
    PERFORMANCE_FALLBACKED(2),
    PERFORMANCE_RESUMED(3);

    public int value;

    public int value() {
        return this.value;
    }

    PerformanceAlarmReason(int i) {
        this.value = i;
    }
}
