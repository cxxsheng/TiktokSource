package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerInnerDrawerConfig {

    @SerializedName("disable_gone_player_view_when_scrolled")
    public final boolean disableGonePlayerViewWhenScrolled;

    @SerializedName("fix_paid_lifecycle_error")
    public final boolean fixPaidLifeCycleError;

    @SerializedName("fix_phone_call_unmute_when_lost_focus")
    public boolean fixPhoneCallUnmuteWhenLostFocus;

    @SerializedName("fix_player_view_client_abnormal")
    public final boolean fixPlayerViewClientAbnormal;

    @SerializedName("fix_player_widget_datacenter_crash")
    public boolean fixPlayerWidgetDatacenterCrash;

    @SerializedName("fix_share_player_mixed_audio")
    public final boolean fixSharePlayerMixedAudio;

    @SerializedName("force_remove_static_frame")
    public final boolean forceRemoveStaticFrame;

    @SerializedName("force_remove_static_frame_delay_time")
    public final long forceRemoveStaticFrameDelayTime;

    @SerializedName("force_remove_static_frame_safe_v2")
    public final boolean forceRemoveStaticFrameV2;

    @SerializedName("game_resolution_optimize")
    public boolean gameResolutionOptimize;

    @SerializedName("live_player_search_resume_black_screen_fix")
    public final boolean livePlayerSearchResumeBlackScreenFix;

    @SerializedName("live_player_view_fit_vr_landscape")
    public final boolean livePlayerViewFitVrLandscape;

    @SerializedName("live_player_widget_resume_fix")
    public final boolean livePlayerWidgetResumeFix;

    @SerializedName("lynx_share_player_adapter")
    public final boolean lynxSharePlayerAdapter;

    @SerializedName("opt_share_outer_float_window_resolution_strategy")
    public int optShareOuterFloatWindowResolutionStrategy;

    @SerializedName("opt_update_live_request_quality")
    public boolean optUpdateLiveRequestQuality;

    @SerializedName("optimize_config")
    public final boolean optimizeConfig;

    @SerializedName("optimize_pull_stream_task")
    public final boolean optimizePullStreamTask;

    @SerializedName("phone_ring_call_mixed_fix")
    public final boolean phoneRingCallMixedFix;

    @SerializedName("platform_leak_optimize")
    public boolean platformLeakOptimize;

    @SerializedName("player_release_check")
    public final boolean playerReleaseCheck;

    @SerializedName("stop_preview_share_player")
    public final boolean stopPreviewSharePlayer;

    @SerializedName("system_float_window_black_fix")
    public final boolean systemFloatWindowBlackFix;

    @SerializedName("ugc_public_screen_height_optimize")
    public boolean ugcPublicScreenHeightOptimize;

    @SerializedName("vr_recenter_enable")
    public boolean vrRecenterEnable;

    public final boolean getDisableGonePlayerViewWhenScrolled() {
        return this.disableGonePlayerViewWhenScrolled;
    }

    public final boolean getFixPaidLifeCycleError() {
        return this.fixPaidLifeCycleError;
    }

    public final boolean getFixPhoneCallUnmuteWhenLostFocus() {
        return this.fixPhoneCallUnmuteWhenLostFocus;
    }

    public final boolean getFixPlayerViewClientAbnormal() {
        return this.fixPlayerViewClientAbnormal;
    }

    public final boolean getFixPlayerWidgetDatacenterCrash() {
        return this.fixPlayerWidgetDatacenterCrash;
    }

    public final boolean getFixSharePlayerMixedAudio() {
        return this.fixSharePlayerMixedAudio;
    }

    public final boolean getForceRemoveStaticFrame() {
        return this.forceRemoveStaticFrame;
    }

    public final long getForceRemoveStaticFrameDelayTime() {
        return this.forceRemoveStaticFrameDelayTime;
    }

    public final boolean getForceRemoveStaticFrameV2() {
        return this.forceRemoveStaticFrameV2;
    }

    public final boolean getGameResolutionOptimize() {
        return this.gameResolutionOptimize;
    }

    public final boolean getLivePlayerSearchResumeBlackScreenFix() {
        return this.livePlayerSearchResumeBlackScreenFix;
    }

    public final boolean getLivePlayerViewFitVrLandscape() {
        return this.livePlayerViewFitVrLandscape;
    }

    public final boolean getLivePlayerWidgetResumeFix() {
        return this.livePlayerWidgetResumeFix;
    }

    public final boolean getLynxSharePlayerAdapter() {
        return this.lynxSharePlayerAdapter;
    }

    public final int getOptShareOuterFloatWindowResolutionStrategy() {
        return this.optShareOuterFloatWindowResolutionStrategy;
    }

    public final boolean getOptUpdateLiveRequestQuality() {
        return this.optUpdateLiveRequestQuality;
    }

    public final boolean getOptimizeConfig() {
        return this.optimizeConfig;
    }

    public final boolean getOptimizePullStreamTask() {
        return this.optimizePullStreamTask;
    }

    public final boolean getPhoneRingCallMixedFix() {
        return this.phoneRingCallMixedFix;
    }

    public final boolean getPlatformLeakOptimize() {
        return this.platformLeakOptimize;
    }

    public final boolean getPlayerReleaseCheck() {
        return this.playerReleaseCheck;
    }

    public final boolean getStopPreviewSharePlayer() {
        return this.stopPreviewSharePlayer;
    }

    public final boolean getSystemFloatWindowBlackFix() {
        return this.systemFloatWindowBlackFix;
    }

    public final boolean getUgcPublicScreenHeightOptimize() {
        return this.ugcPublicScreenHeightOptimize;
    }

    public final boolean getVrRecenterEnable() {
        return this.vrRecenterEnable;
    }

    public PlayerInnerDrawerConfig() {
        this(true, true, 300L, true, true, true, true, false, true, true, true, true, true, true, true, true, -1, false, false, true, false, true, true);
    }

    public final void setFixPhoneCallUnmuteWhenLostFocus(boolean z) {
        this.fixPhoneCallUnmuteWhenLostFocus = z;
    }

    public final void setFixPlayerWidgetDatacenterCrash(boolean z) {
        this.fixPlayerWidgetDatacenterCrash = z;
    }

    public final void setGameResolutionOptimize(boolean z) {
        this.gameResolutionOptimize = z;
    }

    public final void setOptShareOuterFloatWindowResolutionStrategy(int i) {
        this.optShareOuterFloatWindowResolutionStrategy = i;
    }

    public final void setOptUpdateLiveRequestQuality(boolean z) {
        this.optUpdateLiveRequestQuality = z;
    }

    public final void setPlatformLeakOptimize(boolean z) {
        this.platformLeakOptimize = z;
    }

    public final void setUgcPublicScreenHeightOptimize(boolean z) {
        this.ugcPublicScreenHeightOptimize = z;
    }

    public final void setVrRecenterEnable(boolean z) {
        this.vrRecenterEnable = z;
    }

    public PlayerInnerDrawerConfig(boolean z, boolean z2, long j, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
        this.stopPreviewSharePlayer = z;
        this.forceRemoveStaticFrame = z2;
        this.forceRemoveStaticFrameDelayTime = j;
        this.fixPaidLifeCycleError = z3;
        this.livePlayerWidgetResumeFix = z4;
        this.livePlayerViewFitVrLandscape = z5;
        this.livePlayerSearchResumeBlackScreenFix = z6;
        this.lynxSharePlayerAdapter = z7;
        this.playerReleaseCheck = z8;
        this.optimizePullStreamTask = z9;
        this.optimizeConfig = z10;
        this.fixPlayerWidgetDatacenterCrash = z11;
        this.optUpdateLiveRequestQuality = z12;
        this.vrRecenterEnable = z13;
        this.ugcPublicScreenHeightOptimize = z14;
        this.fixPhoneCallUnmuteWhenLostFocus = z15;
        this.optShareOuterFloatWindowResolutionStrategy = i;
        this.forceRemoveStaticFrameV2 = z16;
        this.fixSharePlayerMixedAudio = z17;
        this.fixPlayerViewClientAbnormal = z18;
        this.disableGonePlayerViewWhenScrolled = z19;
        this.gameResolutionOptimize = z20;
        this.platformLeakOptimize = z21;
        this.phoneRingCallMixedFix = true;
        this.systemFloatWindowBlackFix = true;
    }
}
