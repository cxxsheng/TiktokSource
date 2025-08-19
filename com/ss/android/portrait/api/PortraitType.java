package com.ss.android.portrait.api;

/* loaded from: classes36.dex */
public enum PortraitType {
    USER(1),
    VIDEO(16),
    ALL(17);

    public final int type;

    public final int getType() {
        return this.type;
    }

    PortraitType(int i) {
        this.type = i;
    }
}
