package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamRenderMode {
    MIXED_STREAM_RENDER_MODE_HIDDEN(1),
    MIXED_STREAM_RENDER_MODE_FIT(2),
    MIXED_STREAM_RENDER_MODE_ADAPTIVE(3);

    public int renderMode;

    public int getValue() {
        return this.renderMode;
    }

    MixedStreamRenderMode(int i) {
        this.renderMode = i;
    }
}
