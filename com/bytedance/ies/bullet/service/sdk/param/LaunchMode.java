package com.bytedance.ies.bullet.service.sdk.param;

/* loaded from: classes26.dex */
public enum LaunchMode {
    MODE_UNSPECIFIED("mode_unspecified"),
    REMOVE_SAME_PAGE("remove_same_page"),
    CLEAR_TOP("clear_top"),
    CLEAR_TOP_FLAG("clear_top_flag");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    LaunchMode(String str) {
        this.value = str;
    }
}
