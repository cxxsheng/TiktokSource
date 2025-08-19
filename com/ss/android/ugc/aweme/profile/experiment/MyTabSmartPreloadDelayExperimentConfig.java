package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class MyTabSmartPreloadDelayExperimentConfig {

    @SerializedName("cold_delay_time")
    public long coldDelayTime = 5000;

    @SerializedName("allow_next_preload_gap")
    public long nextPreloadGapTime = 180000;

    @SerializedName("max_run_times")
    public int maxTimes = 2;

    public final long getColdDelayTime() {
        return this.coldDelayTime;
    }

    public final int getMaxTimes() {
        return this.maxTimes;
    }

    public final long getNextPreloadGapTime() {
        return this.nextPreloadGapTime;
    }

    public final void setColdDelayTime(long j) {
        this.coldDelayTime = j;
    }

    public final void setMaxTimes(int i) {
        this.maxTimes = i;
    }

    public final void setNextPreloadGapTime(long j) {
        this.nextPreloadGapTime = j;
    }
}
