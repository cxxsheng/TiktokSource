package com.ss.byteaudiokit.type.device;

/* loaded from: classes6.dex */
public enum BAudioKitAudioBlueToothMode {
    AUTO(0),
    A2DP(1),
    HFP(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioBlueToothMode fromId(int i) {
        for (BAudioKitAudioBlueToothMode bAudioKitAudioBlueToothMode : values()) {
            if (bAudioKitAudioBlueToothMode.value() == i) {
                return bAudioKitAudioBlueToothMode;
            }
        }
        return AUTO;
    }

    BAudioKitAudioBlueToothMode(int i) {
        this.value = i;
    }
}
