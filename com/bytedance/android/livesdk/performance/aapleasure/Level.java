package com.bytedance.android.livesdk.performance.aapleasure;

/* loaded from: classes49.dex */
public enum Level {
    High(1),
    Normal(0),
    Serious(-1),
    Critical(-2);

    public final int level;

    public final int getLevel() {
        return this.level;
    }

    Level(int i) {
        this.level = i;
    }
}
