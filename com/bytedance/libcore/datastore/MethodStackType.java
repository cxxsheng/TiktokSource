package com.bytedance.libcore.datastore;

/* loaded from: classes21.dex */
public enum MethodStackType {
    SliverType(1),
    PrimitiveType(2),
    NativeType(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    MethodStackType(int i) {
        this.value = i;
    }
}
