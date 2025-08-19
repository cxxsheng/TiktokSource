package com.ss.byteaudiokit.type.stream;

/* loaded from: classes13.dex */
public enum BAudioKitAudioStreamType {
    INPUT(0),
    OUTPUT(1),
    AUX(2),
    INVALID(9);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioStreamType fromId(int i) {
        for (BAudioKitAudioStreamType bAudioKitAudioStreamType : values()) {
            if (bAudioKitAudioStreamType.value() == i) {
                return bAudioKitAudioStreamType;
            }
        }
        return INVALID;
    }

    BAudioKitAudioStreamType(int i) {
        this.value = i;
    }
}
