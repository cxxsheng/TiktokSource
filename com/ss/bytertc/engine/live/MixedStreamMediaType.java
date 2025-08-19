package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamMediaType {
    MIXED_STREAM_MEDIA_TYPE_AUDIO_AND_VIDEO(0),
    MIXED_STREAM_MEDIA_TYPE_AUDIO_ONLY(1),
    MIXED_STREAM_MEDIA_TYPE_VIDEO_ONLY(2);

    public int contentControlType;

    public int getValue() {
        return this.contentControlType;
    }

    MixedStreamMediaType(int i) {
        this.contentControlType = i;
    }
}
