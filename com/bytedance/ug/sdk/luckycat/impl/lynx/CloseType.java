package com.bytedance.ug.sdk.luckycat.impl.lynx;

/* loaded from: classes19.dex */
public enum CloseType {
    CLOSE_BY_USER(0),
    CLOSE_BY_OPEN_NEW_PAGE(1),
    CLOSE_BY_CLOSE_JSB(2),
    CLOSE_BY_CONTAINER_ID(3),
    CLOSE_BY_ERROR(4),
    CLOSE_BY_BACK(5),
    CLOSE_BY_NEW_PAGE_LAUNCH_MODE(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    CloseType(int i) {
        this.value = i;
    }
}
