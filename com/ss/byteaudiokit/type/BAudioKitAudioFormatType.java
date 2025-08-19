package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitAudioFormatType {
    PCM_I16(0),
    PCM_I32(1),
    PCM_FLOAT(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioFormatType fromId(int i) {
        for (BAudioKitAudioFormatType bAudioKitAudioFormatType : values()) {
            if (bAudioKitAudioFormatType.value() == i) {
                return bAudioKitAudioFormatType;
            }
        }
        return PCM_I16;
    }

    BAudioKitAudioFormatType(int i) {
        this.value = i;
    }
}
