package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum VideoContentType {
    NORMAL_FRAME(0),
    BLACK_FRAME(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == NORMAL_FRAME) {
            return "kVideoContentTypeNormalFrame";
        }
        return "kVideoContentTypeBlackFrame";
    }

    public static VideoContentType fromId(int i) {
        for (VideoContentType videoContentType : values()) {
            if (videoContentType.value() == i) {
                return videoContentType;
            }
        }
        return null;
    }

    VideoContentType(int i) {
        this.value = i;
    }
}
