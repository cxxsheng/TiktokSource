package com.ss.byteaudiokit.type;

/* loaded from: classes13.dex */
public enum BAudioKitAppState {
    ACTIVE(0),
    INACTIVE(1),
    BACKGROUND(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAppState fromId(int i) {
        for (BAudioKitAppState bAudioKitAppState : values()) {
            if (bAudioKitAppState.value() == i) {
                return bAudioKitAppState;
            }
        }
        return ACTIVE;
    }

    BAudioKitAppState(int i) {
        this.value = i;
    }
}
