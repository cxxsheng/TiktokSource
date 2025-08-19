package com.bytedance.libcore.runnable;

/* loaded from: classes21.dex */
public enum RunnableTag {
    RT_DEFAULT(0),
    RT_HF(1),
    RT_TC(2),
    RT_NORMAL(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    RunnableTag(int i) {
        this.value = i;
    }
}
