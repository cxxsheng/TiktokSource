package com.bytedance.locallife.dito.host.ui;

/* loaded from: classes32.dex */
public enum LoadingShowStyle {
    DOUBLE_BALL(0),
    LOCAL_LIFE(1),
    LOCAL_LIFE_WITH_DOUBLE_BALL(2);

    public final int style;

    public final int getStyle() {
        return this.style;
    }

    LoadingShowStyle(int i) {
        this.style = i;
    }
}
