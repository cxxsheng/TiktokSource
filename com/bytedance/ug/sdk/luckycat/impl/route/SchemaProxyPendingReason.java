package com.bytedance.ug.sdk.luckycat.impl.route;

/* loaded from: classes19.dex */
public enum SchemaProxyPendingReason {
    SDK_INIT("sdk_init"),
    STATIC_SETTINGS_UPDATE("static_settings_update"),
    UNKNOWN("unknown");

    public final String reason;

    public final String getReason() {
        return this.reason;
    }

    SchemaProxyPendingReason(String str) {
        this.reason = str;
    }
}
