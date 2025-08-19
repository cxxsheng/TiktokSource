package com.ss.bytertc.engine.type;

/* loaded from: classes45.dex */
public enum AttenuationType {
    ATTENUATION_TYPE_NONE(0),
    ATTENUATION_TYPE_LINEAR(1),
    ATTENUATION_TYPE_EXPONENTIAL(2);

    public final int value;

    public int value() {
        return this.value;
    }

    AttenuationType(int i) {
        this.value = i;
    }
}
