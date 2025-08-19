package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamSEIContentMode {
    MIXED_STREAM_SEI_CONTENT_MODE_DEFAULT(0),
    MIXED_STREAM_SEI_CONTENT_MODE_ENABLE_VOLUME_INDICATION(1);

    public int seiContentMode;

    public int getValue() {
        return this.seiContentMode;
    }

    MixedStreamSEIContentMode(int i) {
        this.seiContentMode = i;
    }
}
