package com.ss.byteaudiokit.type.device;

/* loaded from: classes42.dex */
public enum BAudioKitAudioDeviceRenderType {
    BUILD_IN(0),
    EXTERNAL(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviceRenderType fromId(int i) {
        for (BAudioKitAudioDeviceRenderType bAudioKitAudioDeviceRenderType : values()) {
            if (bAudioKitAudioDeviceRenderType.value() == i) {
                return bAudioKitAudioDeviceRenderType;
            }
        }
        return BUILD_IN;
    }

    BAudioKitAudioDeviceRenderType(int i) {
        this.value = i;
    }
}
