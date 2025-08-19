package com.bytedance.user.engagement.service.model;

/* loaded from: classes3.dex */
public enum DonationTiming {
    MAIN_BACKGROUND("main_background"),
    SUB_START("sub_start"),
    WIDGET_CALL("widget_call"),
    APP_START("app_start");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    DonationTiming(String str) {
        this.value = str;
    }
}
