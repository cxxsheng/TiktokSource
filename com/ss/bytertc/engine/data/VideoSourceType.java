package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum VideoSourceType {
    VIDEO_SOURCE_TYPE_EXTERNAL(0),
    VIDEO_SOURCE_TYPE_INTERNAL(1),
    VIDEO_SOURCE_TYPE_ENCODED_WITH_SIMULCAST(2),
    VIDEO_SOURCE_TYPE_ENCODED_WITHOUT_SIMULCAST(3);

    public int value;

    public int value() {
        return this.value;
    }

    public static VideoSourceType fromId(int i) {
        for (VideoSourceType videoSourceType : values()) {
            if (videoSourceType.value() == i) {
                return videoSourceType;
            }
        }
        return null;
    }

    VideoSourceType(int i) {
        this.value = i;
    }
}
