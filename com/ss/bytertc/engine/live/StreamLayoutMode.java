package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum StreamLayoutMode {
    AUTO(0),
    CUSTOM(2);

    public int mode;

    public int value() {
        return this.mode;
    }

    StreamLayoutMode(int i) {
        this.mode = i;
    }
}
