package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public final class PowerSubScoreConfig {

    @SerializedName("concerned_collectors")
    public List<String> concernedCollectors;

    @SerializedName("min_interval")
    public long minInterval = 60000;

    @SerializedName("recent_cal_type")
    public Integer recentCalType;

    @SerializedName("recent_pool_size")
    public Integer recentPoolSize;

    @SerializedName("stable_window_size")
    public Integer stableWindowSize;

    @SerializedName("trigger_events")
    public List<String> triggerEvents;

    public final List<String> getConcernedCollectors() {
        return this.concernedCollectors;
    }

    public final long getMinInterval() {
        return this.minInterval;
    }

    public final Integer getRecentCalType() {
        return this.recentCalType;
    }

    public final Integer getRecentPoolSize() {
        return this.recentPoolSize;
    }

    public final Integer getStableWindowSize() {
        return this.stableWindowSize;
    }

    public final List<String> getTriggerEvents() {
        return this.triggerEvents;
    }

    public final void setConcernedCollectors(List<String> list) {
        this.concernedCollectors = list;
    }

    public final void setMinInterval(long j) {
        this.minInterval = j;
    }

    public final void setRecentCalType(Integer num) {
        this.recentCalType = num;
    }

    public final void setRecentPoolSize(Integer num) {
        this.recentPoolSize = num;
    }

    public final void setStableWindowSize(Integer num) {
        this.stableWindowSize = num;
    }

    public final void setTriggerEvents(List<String> list) {
        this.triggerEvents = list;
    }
}
