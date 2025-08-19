package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum ContainerType {
    Lynx(0),
    Web(1),
    Unknown(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ContainerType(long j) {
        this.value = j;
    }
}
