package com.ss.byteaudiokit.type.device;

/* loaded from: classes42.dex */
public enum BAudioKitAudioDeviceSourceType {
    BUILD_IN(0),
    EXTERNAL(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviceSourceType fromId(int i) {
        for (BAudioKitAudioDeviceSourceType bAudioKitAudioDeviceSourceType : values()) {
            if (bAudioKitAudioDeviceSourceType.value() == i) {
                return bAudioKitAudioDeviceSourceType;
            }
        }
        return BUILD_IN;
    }

    BAudioKitAudioDeviceSourceType(int i) {
        this.value = i;
    }
}
