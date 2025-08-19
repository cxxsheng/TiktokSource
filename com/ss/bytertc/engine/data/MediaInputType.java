package com.ss.bytertc.engine.data;

/* loaded from: classes.dex */
public enum MediaInputType {
    MEDIA_INPUT_TYPE_EXTERNAL(0),
    MEDIA_INPUT_TYPE_INTERNAL(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static MediaInputType fromId(int i) {
        for (MediaInputType mediaInputType : values()) {
            if (mediaInputType.value() == i) {
                return mediaInputType;
            }
        }
        return null;
    }

    MediaInputType(int i) {
        this.value = i;
    }
}
