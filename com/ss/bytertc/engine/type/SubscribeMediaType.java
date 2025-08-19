package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum SubscribeMediaType {
    NONE(0),
    AUDIO_ONLY(1),
    VIDEO_ONLY(2),
    AUDIO_AND_VIDEO(3);

    public int value;

    public int value() {
        return this.value;
    }

    SubscribeMediaType(int i) {
        this.value = i;
    }
}
