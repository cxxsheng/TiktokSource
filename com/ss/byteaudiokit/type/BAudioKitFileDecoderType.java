package com.ss.byteaudiokit.type;

/* loaded from: classes.dex */
public enum BAudioKitFileDecoderType {
    System(0),
    FFmpeg(1),
    Unknown(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitFileDecoderType fromValue(int i) {
        for (BAudioKitFileDecoderType bAudioKitFileDecoderType : values()) {
            if (bAudioKitFileDecoderType.value == i) {
                return bAudioKitFileDecoderType;
            }
        }
        return Unknown;
    }

    BAudioKitFileDecoderType(int i) {
        this.value = i;
    }
}
