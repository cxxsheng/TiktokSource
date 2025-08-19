package com.ss.android.vesdk;

/* loaded from: classes9.dex */
public enum EventTraceType {
    DURATION(0),
    TIMESTAMP(1),
    CUSTOM_INT(2),
    CUSTOM_DOUBLE(3),
    CUSTOM_STRING(4);

    public final int mVal;

    public int getValue() {
        return this.mVal;
    }

    EventTraceType(int i) {
        this.mVal = i;
    }
}
