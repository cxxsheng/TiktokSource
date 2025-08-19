package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum SEIStreamUpdateEvent {
    STREAM_ADD(0),
    STREAM_REMOVE(1);

    public int value;

    public int value() {
        return this.value;
    }

    SEIStreamUpdateEvent(int i) {
        this.value = i;
    }
}
