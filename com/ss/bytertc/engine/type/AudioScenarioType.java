package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum AudioScenarioType {
    DEFAULT(0),
    CHATROOM(1),
    GAMESTREAMING(2),
    CHORUS(3),
    AIGC(4);

    public final int value;

    public int value() {
        return this.value;
    }

    public static AudioScenarioType fromId(int i) {
        for (AudioScenarioType audioScenarioType : values()) {
            if (audioScenarioType.value() == i) {
                return audioScenarioType;
            }
        }
        return DEFAULT;
    }

    AudioScenarioType(int i) {
        this.value = i;
    }
}
