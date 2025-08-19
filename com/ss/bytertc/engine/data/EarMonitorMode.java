package com.ss.bytertc.engine.data;

/* loaded from: classes45.dex */
public enum EarMonitorMode {
    EAR_MONITOR_MODE_OFF(0),
    EAR_MONITOR_MODE_ON(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == EAR_MONITOR_MODE_ON) {
            return "kEarMonitorModeOn";
        }
        return "kEarMonitorModeOff";
    }

    public static EarMonitorMode fromId(int i) {
        for (EarMonitorMode earMonitorMode : values()) {
            if (earMonitorMode.value() == i) {
                return earMonitorMode;
            }
        }
        return null;
    }

    EarMonitorMode(int i) {
        this.value = i;
    }
}
