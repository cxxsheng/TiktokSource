package com.bytedance.ies.bullet.schema.param;

/* loaded from: classes26.dex */
public enum GravityType {
    CENTER("center", 17),
    BOTTOM("bottom", 80),
    RIGHT("right", 5),
    END("end", 8388613);

    public final int clientValue;
    public final String value;

    public final int getClientValue() {
        return this.clientValue;
    }

    public final String getValue() {
        return this.value;
    }

    GravityType(String str, int i) {
        this.value = str;
        this.clientValue = i;
    }
}
