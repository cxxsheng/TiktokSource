package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class NearbyInnerCacheConfig {

    @SerializedName("cache_expired_time")
    public final long cacheTimeout;

    @SerializedName("enable")
    public final int enable;

    @SerializedName("poll_count")
    public final int pollCnt;

    @SerializedName("req_threshold")
    public final int reqThreshold;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enable), Integer.valueOf(this.reqThreshold), Integer.valueOf(this.pollCnt), Long.valueOf(this.cacheTimeout)};
    }

    public final NearbyInnerCacheConfig copy(int i, int i2, int i3, long j) {
        return new NearbyInnerCacheConfig(i, i2, i3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyInnerCacheConfig) {
            return CheckNpe.checkEqual(((NearbyInnerCacheConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyInnerCacheConfig:%s,%s,%s,%s", getObjects());
    }

    public final long getCacheTimeout() {
        return this.cacheTimeout;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final int getPollCnt() {
        return this.pollCnt;
    }

    public final int getReqThreshold() {
        return this.reqThreshold;
    }

    public NearbyInnerCacheConfig() {
        this(0, 2, 1, 1200000L);
    }

    public NearbyInnerCacheConfig(int i, int i2, int i3, long j) {
        this.enable = i;
        this.reqThreshold = i2;
        this.pollCnt = i3;
        this.cacheTimeout = j;
    }
}
