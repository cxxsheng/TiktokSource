package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamPushMode {
    ON_STREAM(0),
    ON_START_REQUEST(1);

    public int pushMode;

    public int getValue() {
        return this.pushMode;
    }

    MixedStreamPushMode(int i) {
        this.pushMode = i;
    }
}
