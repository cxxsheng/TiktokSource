package com.ss.byteaudiokit.type;

/* loaded from: classes49.dex */
public enum BAudioKitChannelNumber {
    CHANNEL_NONE(0),
    CHANNEL_MONO(1),
    CHANNEL_STEREO(2),
    CHANNEL_3_POINT_1(4),
    CHANNEL_5_POINT_1(6),
    CHANNEL_7_POINT_1(8);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitChannelNumber fromId(int i) {
        for (BAudioKitChannelNumber bAudioKitChannelNumber : values()) {
            if (bAudioKitChannelNumber.value() == i) {
                return bAudioKitChannelNumber;
            }
        }
        return CHANNEL_NONE;
    }

    BAudioKitChannelNumber(int i) {
        this.value = i;
    }
}
