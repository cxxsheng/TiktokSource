package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum AttributeNumberValuePattern {
    BOOLEAN(0),
    INT(1),
    DOUBLE(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    AttributeNumberValuePattern(int i) {
        this.value = i;
    }
}
