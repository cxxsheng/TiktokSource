package com.ss.byteaudiokit.type;

/* loaded from: classes49.dex */
public enum BAudioKitSampleRate {
    SAMPLE_RATE_8000(8000),
    SAMPLE_RATE_16000(16000),
    SAMPLE_RATE_22050(22050),
    SAMPLE_RATE_24000(24000),
    SAMPLE_RATE_32000(32000),
    SAMPLE_RATE_44100(44100),
    SAMPLE_RATE_48000(48000),
    SAMPLE_RATE_96000(96000),
    SAMPLE_RATE_192000(192000);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitSampleRate fromId(int i) {
        for (BAudioKitSampleRate bAudioKitSampleRate : values()) {
            if (bAudioKitSampleRate.value() == i) {
                return bAudioKitSampleRate;
            }
        }
        return null;
    }

    BAudioKitSampleRate(int i) {
        this.value = i;
    }
}
