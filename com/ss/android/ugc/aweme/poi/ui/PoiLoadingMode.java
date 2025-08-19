package com.ss.android.ugc.aweme.poi.ui;

/* loaded from: classes45.dex */
public enum PoiLoadingMode {
    FORCE_DOUBLE_BALL(0),
    LOCAL_LIFE_FULL_SCREEN(1),
    LOCAL_LIFE_LOAD_MORE(2);

    public final int mode;

    public final int getMode() {
        return this.mode;
    }

    PoiLoadingMode(int i) {
        this.mode = i;
    }
}
