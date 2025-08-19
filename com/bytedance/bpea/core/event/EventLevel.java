package com.bytedance.bpea.core.event;

/* loaded from: classes21.dex */
public enum EventLevel {
    INFO(0),
    WARN(2),
    ERROR(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    EventLevel(int i) {
        this.value = i;
    }
}
