package com.ss.byteaudiokit.type.device;

/* loaded from: classes45.dex */
public enum BAudioKitAGCMode {
    OFF(0),
    ON(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAGCMode fromId(int i) {
        for (BAudioKitAGCMode bAudioKitAGCMode : values()) {
            if (bAudioKitAGCMode.value() == i) {
                return bAudioKitAGCMode;
            }
        }
        return OFF;
    }

    BAudioKitAGCMode(int i) {
        this.value = i;
    }
}
