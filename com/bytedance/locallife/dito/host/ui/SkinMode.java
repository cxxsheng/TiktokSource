package com.bytedance.locallife.dito.host.ui;

/* loaded from: classes32.dex */
public enum SkinMode {
    AUTO_SKIN(0),
    FORCE_WHITE(1),
    FORCE_NIGHT(2);

    public final int mode;

    public final int getMode() {
        return this.mode;
    }

    SkinMode(int i) {
        this.mode = i;
    }
}
