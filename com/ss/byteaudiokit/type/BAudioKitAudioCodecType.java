package com.ss.byteaudiokit.type;

/* loaded from: classes43.dex */
public enum BAudioKitAudioCodecType {
    RAW(0),
    OPUS(1),
    AAC(2),
    AAC_LC(2),
    AAC_HEV1(3),
    AAC_HEV2(4),
    AAC_LC_ADTS(5);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == RAW) {
            return "RAW";
        }
        if (this == OPUS) {
            return "OPUS";
        }
        if (this == AAC) {
            return "AAC";
        }
        if (this == AAC_LC) {
            return "AAC_LC";
        }
        if (this == AAC_HEV1) {
            return "AAC_HEV1";
        }
        if (this == AAC_HEV2) {
            return "AAC_HEV2";
        }
        if (this == AAC_LC_ADTS) {
            return "AAC_LC_ADTS";
        }
        return "null";
    }

    public static BAudioKitAudioCodecType fromId(int i) {
        for (BAudioKitAudioCodecType bAudioKitAudioCodecType : values()) {
            if (bAudioKitAudioCodecType.value() == i) {
                return bAudioKitAudioCodecType;
            }
        }
        return RAW;
    }

    BAudioKitAudioCodecType(int i) {
        this.value = i;
    }
}
