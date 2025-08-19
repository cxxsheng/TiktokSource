package com.example.nlecomponent.component;

/* loaded from: classes11.dex */
public enum FrameSizeOption {
    DEFAULT(-2),
    ORIGIN(-1);

    public int value;

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    FrameSizeOption(int i) {
        this.value = i;
    }
}
