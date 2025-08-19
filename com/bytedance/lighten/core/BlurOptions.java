package com.bytedance.lighten.core;

/* loaded from: classes32.dex */
public class BlurOptions {
    public final int LIZ;
    public final int LIZIZ;

    public BlurOptions() {
        this(5);
    }

    public BlurOptions(int i) {
        this(i, 3);
    }

    public BlurOptions(int i, int i2) {
        this(i, i2, 0);
    }

    public BlurOptions(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
