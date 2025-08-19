package com.ss.bytertc.engine.live;

/* loaded from: classes4.dex */
public enum InterpolationMode {
    LAST_FRAME_FILL(0),
    BACKGROUND_IMAGE_FILL(1);

    public int mode;

    public int value() {
        return this.mode;
    }

    InterpolationMode(int i) {
        this.mode = i;
    }
}
