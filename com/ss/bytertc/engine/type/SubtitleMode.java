package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum SubtitleMode {
    SUBTITLE_MODE_RECOGINTE(0),
    SUBTITLE_MODE_TRANSLATION(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static SubtitleMode fromId(int i) {
        for (SubtitleMode subtitleMode : values()) {
            if (subtitleMode.value() == i) {
                return subtitleMode;
            }
        }
        return SUBTITLE_MODE_RECOGINTE;
    }

    SubtitleMode(int i) {
        this.value = i;
    }
}
