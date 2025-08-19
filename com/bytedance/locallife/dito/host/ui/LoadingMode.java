package com.bytedance.locallife.dito.host.ui;

/* loaded from: classes32.dex */
public enum LoadingMode {
    FORCE_DOUBLE_BALL(0),
    LOCAL_LIFE_FULL_SCREEN(1),
    LOCAL_LIFE_LOAD_MORE(2);

    public final int mode;

    public final int getMode() {
        return this.mode;
    }

    LoadingMode(int i) {
        this.mode = i;
    }
}
