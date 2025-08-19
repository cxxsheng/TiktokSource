package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum AudioRenderType {
    AUDIO_RENDER_TYPE_EXTERNAL(0),
    AUDIO_RENDER_TYPE_INTERNAL(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == AUDIO_RENDER_TYPE_EXTERNAL) {
            return "AUDIO_RENDER_TYPE_EXTERNAL";
        }
        return "AUDIO_RENDER_TYPE_INTERNAL";
    }

    public static AudioRenderType fromId(int i) {
        for (AudioRenderType audioRenderType : values()) {
            if (audioRenderType.value() == i) {
                return audioRenderType;
            }
        }
        return null;
    }

    AudioRenderType(int i) {
        this.value = i;
    }
}
