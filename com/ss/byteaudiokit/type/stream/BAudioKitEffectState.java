package com.ss.byteaudiokit.type.stream;

/* loaded from: classes13.dex */
public enum BAudioKitEffectState {
    START(0),
    STOP(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitEffectState fromId(int i) {
        for (BAudioKitEffectState bAudioKitEffectState : values()) {
            if (bAudioKitEffectState.value() == i) {
                return bAudioKitEffectState;
            }
        }
        return STOP;
    }

    BAudioKitEffectState(int i) {
        this.value = i;
    }
}
