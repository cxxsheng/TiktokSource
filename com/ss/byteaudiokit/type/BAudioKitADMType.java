package com.ss.byteaudiokit.type;

/* loaded from: classes30.dex */
public enum BAudioKitADMType {
    UNKNOWN(-1),
    BUILDIN(0),
    VENDOR(1),
    DUMMY(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitADMType fromId(int i) {
        for (BAudioKitADMType bAudioKitADMType : values()) {
            if (bAudioKitADMType.value() == i) {
                return bAudioKitADMType;
            }
        }
        return UNKNOWN;
    }

    BAudioKitADMType(int i) {
        this.value = i;
    }
}
