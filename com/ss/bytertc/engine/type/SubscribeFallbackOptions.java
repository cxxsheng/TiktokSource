package com.ss.bytertc.engine.type;

/* loaded from: classes45.dex */
public enum SubscribeFallbackOptions {
    SUBSCRIBE_FALLBACK_OPTIONS_DISABLED(0),
    SUBSCRIBE_FALLBACK_OPTIONS_STREAM_LOW(1),
    SUBSCRIBE_FALLBACK_OPTIONS_AUDIO_ONLY(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static SubscribeFallbackOptions fromId(int i) {
        for (SubscribeFallbackOptions subscribeFallbackOptions : values()) {
            if (subscribeFallbackOptions.value() == i) {
                return subscribeFallbackOptions;
            }
        }
        return null;
    }

    SubscribeFallbackOptions(int i) {
        this.value = i;
    }
}
