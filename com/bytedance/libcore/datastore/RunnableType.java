package com.bytedance.libcore.datastore;

/* loaded from: classes21.dex */
public enum RunnableType {
    Runnable(0),
    Callable(1);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    RunnableType(int i) {
        this.value = i;
    }
}
