package com.ss.byteaudiokit.type.device;

/* loaded from: classes13.dex */
public enum BAudioKitAudioDeviceType {
    UNKNOWN(0),
    CAPTURE(1),
    PLAYBACK(2),
    PLAYBACK_AND_CAPTURE(3),
    SCREEN_CAPTURE(4),
    SCREEN_PLAYBACK(5),
    SCREEN_PLAY_AND_CAPTURE(6);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviceType fromId(int i) {
        for (BAudioKitAudioDeviceType bAudioKitAudioDeviceType : values()) {
            if (bAudioKitAudioDeviceType.value() == i) {
                return bAudioKitAudioDeviceType;
            }
        }
        return UNKNOWN;
    }

    BAudioKitAudioDeviceType(int i) {
        this.value = i;
    }
}
