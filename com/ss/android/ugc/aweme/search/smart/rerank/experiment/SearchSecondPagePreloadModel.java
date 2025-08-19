package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchSecondPagePreloadModel implements Serializable {

    @SerializedName("enable")
    public int enable;

    @SerializedName("business_name")
    public String businessName = "poi_search_shelf_preload_galileo";

    @SerializedName("interval_duration")
    public long intervalDuration = 1000;

    @SerializedName("delay_run_time")
    public long delayRunTime = 5000;

    public final String getBusinessName() {
        return this.businessName;
    }

    public final long getDelayRunTime() {
        return this.delayRunTime;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final long getIntervalDuration() {
        return this.intervalDuration;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setDelayRunTime(long j) {
        this.delayRunTime = j;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setIntervalDuration(long j) {
        this.intervalDuration = j;
    }
}
