package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamAlternateImageFillMode {
    FIT(0),
    FILL(1);

    public int imageFillMode;

    public int getValue() {
        return this.imageFillMode;
    }

    MixedStreamAlternateImageFillMode(int i) {
        this.imageFillMode = i;
    }
}
