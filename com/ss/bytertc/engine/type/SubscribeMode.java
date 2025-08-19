package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum SubscribeMode {
    AUTO_SUBSCRIBE_MODE(0),
    MANUAL_SUBSCRIBE_MODE(1);

    public int value;

    public int value() {
        return this.value;
    }

    SubscribeMode(int i) {
        this.value = i;
    }
}
