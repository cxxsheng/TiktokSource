package com.ss.byteaudiokit.type.device;

/* loaded from: classes13.dex */
public enum BAudioKitAudioRouteType {
    UNKNOWN(-1),
    DEFAULT(0),
    HEADSET(1),
    EARPIECE(2),
    SPEAKER_PHONE(3),
    HEADSET_BLUETOOTH(4),
    HEADSET_USB(5);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioRouteType fromId(int i) {
        for (BAudioKitAudioRouteType bAudioKitAudioRouteType : values()) {
            if (bAudioKitAudioRouteType.value() == i) {
                return bAudioKitAudioRouteType;
            }
        }
        return DEFAULT;
    }

    BAudioKitAudioRouteType(int i) {
        this.value = i;
    }
}
