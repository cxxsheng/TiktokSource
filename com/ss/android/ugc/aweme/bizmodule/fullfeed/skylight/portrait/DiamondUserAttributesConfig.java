package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class DiamondUserAttributesConfig {

    @SerializedName("skylight_stay_time_thresh")
    public long skylightStayTimeThresh = 5;

    @SerializedName("skylight_click_times_thresh")
    public long skylightClickTimesThresh = 1;

    @SerializedName("skylight_usage_depth_thresh")
    public long skylightUsageDepthThresh = 1;

    @SerializedName("stay_time_diff_thresh")
    public long stayTimeDiffThresh = 10;

    @SerializedName("life_service_video_count_thresh")
    public long lifeServiceVideoCountThresh = 3;

    @SerializedName("anchor_click_times_thresh")
    public long anchorClickTimesThresh = 1;

    @SerializedName("life_service_video_operation_thresh")
    public long lifeServiceVideoOperationThresh = 3;

    public final long getAnchorClickTimesThresh() {
        return this.anchorClickTimesThresh;
    }

    public final long getLifeServiceVideoCountThresh() {
        return this.lifeServiceVideoCountThresh;
    }

    public final long getLifeServiceVideoOperationThresh() {
        return this.lifeServiceVideoOperationThresh;
    }

    public final long getSkylightClickTimesThresh() {
        return this.skylightClickTimesThresh;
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

    public final void setAnchorClickTimesThresh(long j) {
        this.anchorClickTimesThresh = j;
    }

    public final void setLifeServiceVideoCountThresh(long j) {
        this.lifeServiceVideoCountThresh = j;
    }

    public final void setLifeServiceVideoOperationThresh(long j) {
        this.lifeServiceVideoOperationThresh = j;
    }

    public final void setSkylightClickTimesThresh(long j) {
        this.skylightClickTimesThresh = j;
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
