package com.bytedance.timon.network.api.model;

/* loaded from: classes21.dex */
public enum TMContentDetectionItemType {
    NETWORKREQUEST("network_request"),
    APPLOG("app_log"),
    MONITOR("monitor"),
    MONITORHEADER("monitor_header"),
    MONITORBROWSER("monitor_browser");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    TMContentDetectionItemType(String str) {
        this.value = str;
    }
}
