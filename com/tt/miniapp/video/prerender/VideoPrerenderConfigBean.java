package com.tt.miniapp.video.prerender;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public final class VideoPrerenderConfigBean {

    @SerializedName("black_list_mp_id")
    public String[] blackListMpId;

    @SerializedName("enable_prerender")
    public boolean enablePrerender;

    @SerializedName("min_device_overall_score")
    public double minDeviceOverallScore;

    @SerializedName("use_prerendering_engine")
    public boolean usePreRenderingEngine;

    @SerializedName("max_number_of_prerender_misses")
    public int maxNumberOfPrerenderMisses = 5;

    @SerializedName("prerender_max_delay_time")
    public int prerenderMaxDelayTime = 20;

    @SerializedName("validity_period")
    public int validityPeriod = Constants.MAX_VALID_TIME_FOR_REGISTRATION_REQUEST;

    @SerializedName("max_surface_creation_wait_time_ms")
    public int maxSurfaceCreationWaitTimeMs = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("max_surface_creation_count")
    public int maxSurfaceCreationCount = 8;

    @SerializedName("min_surface_creation_device_score")
    public double minSurfaceCreationDeviceScore = -1.0d;

    @SerializedName("transfer_performance_events")
    public String[] transferPerformanceEvents = {"mp_video_error", "mp_video_initial_play", "mp_video_stuck", "mp_video_initial_play_result", "mp_video_seek", "mp_video_seek_result", "mp_video_volume_picture"};

    public final String[] getBlackListMpId() {
        return this.blackListMpId;
    }

    public final boolean getEnablePrerender() {
        return this.enablePrerender;
    }

    public final int getMaxNumberOfPrerenderMisses() {
        return this.maxNumberOfPrerenderMisses;
    }

    public final int getMaxSurfaceCreationCount() {
        return this.maxSurfaceCreationCount;
    }

    public final int getMaxSurfaceCreationWaitTimeMs() {
        return this.maxSurfaceCreationWaitTimeMs;
    }

    public final double getMinDeviceOverallScore() {
        return this.minDeviceOverallScore;
    }

    public final double getMinSurfaceCreationDeviceScore() {
        return this.minSurfaceCreationDeviceScore;
    }

    public final int getPrerenderMaxDelayTime() {
        return this.prerenderMaxDelayTime;
    }

    public final String[] getTransferPerformanceEvents() {
        return this.transferPerformanceEvents;
    }

    public final boolean getUsePreRenderingEngine() {
        return this.usePreRenderingEngine;
    }

    public final int getValidityPeriod() {
        return this.validityPeriod;
    }

    public final void setBlackListMpId(String[] strArr) {
        this.blackListMpId = strArr;
    }

    public final void setEnablePrerender(boolean z) {
        this.enablePrerender = z;
    }

    public final void setMaxNumberOfPrerenderMisses(int i) {
        this.maxNumberOfPrerenderMisses = i;
    }

    public final void setMaxSurfaceCreationCount(int i) {
        this.maxSurfaceCreationCount = i;
    }

    public final void setMaxSurfaceCreationWaitTimeMs(int i) {
        this.maxSurfaceCreationWaitTimeMs = i;
    }

    public final void setMinDeviceOverallScore(double d) {
        this.minDeviceOverallScore = d;
    }

    public final void setMinSurfaceCreationDeviceScore(double d) {
        this.minSurfaceCreationDeviceScore = d;
    }

    public final void setPrerenderMaxDelayTime(int i) {
        this.prerenderMaxDelayTime = i;
    }

    public final void setTransferPerformanceEvents(String[] strArr) {
        this.transferPerformanceEvents = strArr;
    }

    public final void setUsePreRenderingEngine(boolean z) {
        this.usePreRenderingEngine = z;
    }

    public final void setValidityPeriod(int i) {
        this.validityPeriod = i;
    }
}
