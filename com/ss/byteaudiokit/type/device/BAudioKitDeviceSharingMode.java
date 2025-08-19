package com.ss.byteaudiokit.type.device;

/* loaded from: classes30.dex */
public enum BAudioKitDeviceSharingMode {
    EXCLUSIVE(0),
    SHARED(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitDeviceSharingMode fromId(int i) {
        for (BAudioKitDeviceSharingMode bAudioKitDeviceSharingMode : values()) {
            if (bAudioKitDeviceSharingMode.value() == i) {
                return bAudioKitDeviceSharingMode;
            }
        }
        return null;
    }

    BAudioKitDeviceSharingMode(int i) {
        this.value = i;
    }
}
