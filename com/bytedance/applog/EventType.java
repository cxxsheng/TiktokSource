package com.bytedance.applog;

/* loaded from: classes41.dex */
public enum EventType {
    V3(0),
    V1(1),
    LogData(2),
    Launch(3),
    Terminate(4),
    IMPRESSION(5),
    FORWARD_V3(6),
    UNKNOWN(99);

    public final int value;

    public int value() {
        return this.value;
    }

    EventType(int i) {
        this.value = i;
    }
}
