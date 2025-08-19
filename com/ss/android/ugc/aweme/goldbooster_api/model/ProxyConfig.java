package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes.dex */
public final class ProxyConfig {

    @SerializedName("begin_time")
    public final long beginTime;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("proxy")
    public final Map<String, String> proxy;

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final Map<String, String> getProxy() {
        return this.proxy;
    }

    public ProxyConfig() {
        this(0L, 0L, null);
    }

    public ProxyConfig(long j, long j2, Map<String, String> map) {
        this.beginTime = j;
        this.endTime = j2;
        this.proxy = map;
    }
}
