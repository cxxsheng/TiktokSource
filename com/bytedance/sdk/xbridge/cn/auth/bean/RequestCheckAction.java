package com.bytedance.sdk.xbridge.cn.auth.bean;

/* loaded from: classes13.dex */
public enum RequestCheckAction {
    DISABLE(0),
    REPORT_ONLY(1),
    CHECK(2),
    TOGGLE_OFF(99);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    RequestCheckAction(int i) {
        this.value = i;
    }
}
