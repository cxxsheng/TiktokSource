package com.bytedance.bdinstall;

/* loaded from: classes3.dex */
public enum Level {
    L0(0),
    L1(1);

    public final int mLevel;

    public int value() {
        return this.mLevel;
    }

    Level(int i) {
        this.mLevel = i;
    }
}
