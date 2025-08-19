package com.ss.bytertc.engine.type;

/* loaded from: classes13.dex */
public enum PublishFallbackOption {
    DISABLE(0),
    SIMULCAST_SMALL_VIDEO_ONLY(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static PublishFallbackOption fromId(int i) {
        for (PublishFallbackOption publishFallbackOption : values()) {
            if (publishFallbackOption.value() == i) {
                return publishFallbackOption;
            }
        }
        return null;
    }

    PublishFallbackOption(int i) {
        this.value = i;
    }
}
