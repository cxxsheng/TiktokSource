package com.ss.bytertc.engine.data;

/* loaded from: classes45.dex */
public enum AudioFrameType {
    FRAME_TYPE_PCM16(0);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == FRAME_TYPE_PCM16) {
            return "kFrameTypePCM16";
        }
        return "kFrameTypeUnknown";
    }

    public static AudioFrameType fromId(int i) {
        for (AudioFrameType audioFrameType : values()) {
            if (audioFrameType.value() == i) {
                return audioFrameType;
            }
        }
        return null;
    }

    AudioFrameType(int i) {
        this.value = i;
    }
}
