package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class SettingsInterval {

    @SerializedName("enable_polling")
    public final boolean enablePolling;

    @SerializedName("polling_time")
    public final long pollingInterval;

    public final boolean getEnablePolling() {
        return this.enablePolling;
    }

    public final long getPollingInterval() {
        return this.pollingInterval;
    }

    public SettingsInterval() {
        this(false, 3600L);
    }

    public SettingsInterval(boolean z, long j) {
        this.enablePolling = z;
        this.pollingInterval = j;
    }
}
