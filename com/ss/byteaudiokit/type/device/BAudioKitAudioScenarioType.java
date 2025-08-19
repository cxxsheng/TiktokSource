package com.ss.byteaudiokit.type.device;

/* loaded from: classes49.dex */
public enum BAudioKitAudioScenarioType {
    MUSIC(0),
    HIGH_QUALITY_COMMUNICATION(1),
    COMMUNICATION(2),
    MEDIA(3),
    GAME_STREAMING(4),
    HIGH_QUALITY_CHAT(5);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioScenarioType fromId(int i) {
        for (BAudioKitAudioScenarioType bAudioKitAudioScenarioType : values()) {
            if (bAudioKitAudioScenarioType.value() == i) {
                return bAudioKitAudioScenarioType;
            }
        }
        return MUSIC;
    }

    BAudioKitAudioScenarioType(int i) {
        this.value = i;
    }
}
