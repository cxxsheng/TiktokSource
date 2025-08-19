package com.ss.byteaudiokit.type.device;

/* loaded from: classes45.dex */
public enum BAudioKitEarMonitorMode {
    OFF(0),
    ON(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitEarMonitorMode fromId(int i) {
        for (BAudioKitEarMonitorMode bAudioKitEarMonitorMode : values()) {
            if (bAudioKitEarMonitorMode.value() == i) {
                return bAudioKitEarMonitorMode;
            }
        }
        return null;
    }

    BAudioKitEarMonitorMode(int i) {
        this.value = i;
    }
}
