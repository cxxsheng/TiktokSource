package com.ss.byteaudiokit.type.device;

/* loaded from: classes13.dex */
public enum BAudioKitAnsMode {
    DISABLE(0),
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    AUTOMATIC(4);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAnsMode fromId(int i) {
        for (BAudioKitAnsMode bAudioKitAnsMode : values()) {
            if (bAudioKitAnsMode.value() == i) {
                return bAudioKitAnsMode;
            }
        }
        return AUTOMATIC;
    }

    BAudioKitAnsMode(int i) {
        this.value = i;
    }
}
