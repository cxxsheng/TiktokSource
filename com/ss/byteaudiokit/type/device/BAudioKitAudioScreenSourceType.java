package com.ss.byteaudiokit.type.device;

/* loaded from: classes42.dex */
public enum BAudioKitAudioScreenSourceType {
    BUILD_IN(0),
    EXTERNAL(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioScreenSourceType fromId(int i) {
        for (BAudioKitAudioScreenSourceType bAudioKitAudioScreenSourceType : values()) {
            if (bAudioKitAudioScreenSourceType.value() == i) {
                return bAudioKitAudioScreenSourceType;
            }
        }
        return BUILD_IN;
    }

    BAudioKitAudioScreenSourceType(int i) {
        this.value = i;
    }
}
