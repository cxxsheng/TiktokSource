package com.bytedance.ug.sdk.luckydog.api.model;

/* loaded from: classes45.dex */
public enum LuckyDogCrossType {
    TYPE_CROSS_ACK_TIME("luckydog_cross_type_ack_time"),
    TYPE_CROSS_REACK_INSTALL("luckydog_cross_type_reack_install"),
    UNKNOWN("unknown");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    LuckyDogCrossType(String str) {
        this.value = str;
    }
}
