package com.ss.android.ugc.aweme.search.component.ui.utils;

/* loaded from: classes46.dex */
public enum NavigationBarType {
    CLASSIC(0),
    GESTURES(1),
    GESTURES_THREE_STAGE(2),
    DOUBLE(3),
    UNKNOWN(-1);

    public final int type;

    public int getType() {
        return this.type;
    }

    NavigationBarType(int i) {
        this.type = i;
    }
}
