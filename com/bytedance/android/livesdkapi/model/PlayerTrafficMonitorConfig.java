package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerTrafficMonitorConfig {

    @SerializedName("log_keep_alive_interval")
    public final long appLogKeepAliveInterval;

    @SerializedName("enable_app_log_keep_alive")
    public final boolean enableAppLogKeepAlive;

    @SerializedName("max_traffic_before_notify_mb")
    public final long maxTrafficBeforeNotify;

    public final long getAppLogKeepAliveInterval() {
        return this.appLogKeepAliveInterval;
    }

    public final boolean getEnableAppLogKeepAlive() {
        return this.enableAppLogKeepAlive;
    }

    public final long getMaxTrafficBeforeNotify() {
        return this.maxTrafficBeforeNotify;
    }

    public PlayerTrafficMonitorConfig() {
        this(true, 600L, 500L);
    }

    public PlayerTrafficMonitorConfig(boolean z, long j, long j2) {
        this.enableAppLogKeepAlive = z;
        this.appLogKeepAliveInterval = j;
        this.maxTrafficBeforeNotify = j2;
    }
}
