package com.ss.byteaudiokit.type;

/* loaded from: classes8.dex */
public enum BAudioKitAudioSceneType {
    INVALID(0),
    DEFAULT(1),
    CHAT_ROOM(2),
    HIGH_QUALITY_CHAT_ROOM(3),
    LOW_LATENCY(4);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioSceneType fromId(int i) {
        for (BAudioKitAudioSceneType bAudioKitAudioSceneType : values()) {
            if (bAudioKitAudioSceneType.value() == i) {
                return bAudioKitAudioSceneType;
            }
        }
        return INVALID;
    }

    BAudioKitAudioSceneType(int i) {
        this.value = i;
    }
}
