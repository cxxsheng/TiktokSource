package com.ss.byteaudiokit.type.device;

/* loaded from: classes13.dex */
public enum BAudioKitAudioDeviveState {
    UNKONWN(-1),
    INACTIVE(0),
    ACTIVE(1),
    DISABLE(2),
    NOTPRESENT(3),
    UNPLUGGED(4);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDeviveState fromId(int i) {
        for (BAudioKitAudioDeviveState bAudioKitAudioDeviveState : values()) {
            if (bAudioKitAudioDeviveState.value() == i) {
                return bAudioKitAudioDeviveState;
            }
        }
        return UNKONWN;
    }

    BAudioKitAudioDeviveState(int i) {
        this.value = i;
    }
}
