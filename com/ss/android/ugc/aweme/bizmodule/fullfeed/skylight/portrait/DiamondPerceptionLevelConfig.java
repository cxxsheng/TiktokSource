package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class DiamondPerceptionLevelConfig {

    @SerializedName("nearby_stay_time_thresh")
    public long nearbyStayTimeThresh = 2;

    @SerializedName("skylight_show_time_thresh")
    public long skyLightShowTimeThresh = 2;

    @SerializedName("skylight_stay_time_thresh")
    public long skylightStayTimeThresh = 5;

    @SerializedName("skylight_first_click_interval_thresh")
    public long skylightFirstClickIntervalThresh = 3;

    @SerializedName("skylight_click_times_thresh")
    public long skylightClickTimesThresh = 3;

    @SerializedName("skylight_usage_depth_thresh")
    public long skylightUsageDepthThresh = 5;

    @SerializedName("stay_time_diff_thresh")
    public long stayTimeDiffThresh = 10;

    @SerializedName("skylight_retention_interval_thresh")
    public long skylightRetentionIntervalThresh = 4;

    public final long getNearbyStayTimeThresh() {
        return this.nearbyStayTimeThresh;
    }

    public final long getSkyLightShowTimeThresh() {
        return this.skyLightShowTimeThresh;
    }

    public final long getSkylightClickTimesThresh() {
        return this.skylightClickTimesThresh;
    }

    public final long getSkylightFirstClickIntervalThresh() {
        return this.skylightFirstClickIntervalThresh;
    }

    public final long getSkylightRetentionIntervalThresh() {
        return this.skylightRetentionIntervalThresh;
    }

    public final long getSkylightStayTimeThresh() {
        return this.skylightStayTimeThresh;
    }

    public final long getSkylightUsageDepthThresh() {
        return this.skylightUsageDepthThresh;
    }

    public final long getStayTimeDiffThresh() {
        return this.stayTimeDiffThresh;
    }

    public final void setNearbyStayTimeThresh(long j) {
        this.nearbyStayTimeThresh = j;
    }

    public final void setSkyLightShowTimeThresh(long j) {
        this.skyLightShowTimeThresh = j;
    }

    public final void setSkylightClickTimesThresh(long j) {
        this.skylightClickTimesThresh = j;
    }

    public final void setSkylightFirstClickIntervalThresh(long j) {
        this.skylightFirstClickIntervalThresh = j;
    }

    public final void setSkylightRetentionIntervalThresh(long j) {
        this.skylightRetentionIntervalThresh = j;
    }

    public final void setSkylightStayTimeThresh(long j) {
        this.skylightStayTimeThresh = j;
    }

    public final void setSkylightUsageDepthThresh(long j) {
        this.skylightUsageDepthThresh = j;
    }

    public final void setStayTimeDiffThresh(long j) {
        this.stayTimeDiffThresh = j;
    }
}
