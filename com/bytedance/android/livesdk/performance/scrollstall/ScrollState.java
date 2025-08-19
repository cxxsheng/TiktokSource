package com.bytedance.android.livesdk.performance.scrollstall;

/* loaded from: classes52.dex */
public enum ScrollState {
    DRAG("begin"),
    FLING("decelerate"),
    FULL("full"),
    SCROLL_FINISHED("scroll_finish"),
    IDEL("idel");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ScrollState(String str) {
        this.value = str;
    }
}
