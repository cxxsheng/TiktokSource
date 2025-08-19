package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum AudioSourceType {
    AUDIO_SOURCE_TYPE_EXTERNAL(0),
    AUDIO_SOURCE_TYPE_INTERNAL(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == AUDIO_SOURCE_TYPE_EXTERNAL) {
            return "AUDIO_SOURCE_TYPE_EXTERNAL";
        }
        return "AUDIO_SOURCE_TYPE_INTERNAL";
    }

    public static AudioSourceType fromId(int i) {
        for (AudioSourceType audioSourceType : values()) {
            if (audioSourceType.value() == i) {
                return audioSourceType;
            }
        }
        return null;
    }

    AudioSourceType(int i) {
        this.value = i;
    }
}
