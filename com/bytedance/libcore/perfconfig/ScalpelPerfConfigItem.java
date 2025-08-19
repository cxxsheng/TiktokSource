package com.bytedance.libcore.perfconfig;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class ScalpelPerfConfigItem {

    @SerializedName("min_cpu_time")
    public long minCpuTime;

    @SerializedName("min_wall_time")
    public long minWallTime;

    public final long getMinCpuTime() {
        return this.minCpuTime;
    }

    public final long getMinWallTime() {
        return this.minWallTime;
    }

    public ScalpelPerfConfigItem() {
        this(Long.MAX_VALUE, Long.MAX_VALUE);
    }

    public final void setMinCpuTime(long j) {
        this.minCpuTime = j;
    }

    public final void setMinWallTime(long j) {
        this.minWallTime = j;
    }

    public ScalpelPerfConfigItem(long j, long j2) {
        this.minWallTime = j;
        this.minCpuTime = j2;
    }
}
