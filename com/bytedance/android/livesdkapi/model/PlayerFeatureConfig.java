package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerFeatureConfig {

    @SerializedName("enable_audio_watermark")
    public final int enableAudioWatermark;

    @SerializedName("enable_player_base_new")
    public final boolean enablePlayerBasenew;

    @SerializedName("enable_player_performance_data")
    public final boolean enablePlayerPerformanceData;

    @SerializedName("enable_player_used_metrics")
    public final boolean enablePlayerUsedMetrics;

    @SerializedName("enable_pre_connect")
    public final boolean enablePreConnect;

    @SerializedName("get_metrics_from_vqos")
    public final boolean getMetricsFromVqos;

    @SerializedName("inner_setting")
    public final boolean innerSetting;

    @SerializedName("listen_ttvideoengine_player")
    public final boolean listenTTVideoEnginePlayer;

    @SerializedName("lynx_new_api")
    public final boolean lynxNewApi;

    @SerializedName("enable_feature_manager")
    public boolean enableFeatureManager = true;

    @SerializedName("enable_inner_timer")
    public final boolean enableInnerTimer = true;

    @SerializedName("enable_new_event_notify")
    public final boolean enableNewEventNotify = true;

    @SerializedName("enable_global_control")
    public final boolean enableGlobalControl = true;

    @SerializedName("enable_abr_control")
    public final boolean enableABRControl = true;

    @SerializedName("enable_wtn_rtc_player")
    public final boolean enableWtnRtcPlayer = true;

    public final boolean getEnableABRControl() {
        return this.enableABRControl;
    }

    public final int getEnableAudioWatermark() {
        return this.enableAudioWatermark;
    }

    public final boolean getEnableFeatureManager() {
        return this.enableFeatureManager;
    }

    public final boolean getEnableGlobalControl() {
        return this.enableGlobalControl;
    }

    public final boolean getEnableInnerTimer() {
        return this.enableInnerTimer;
    }

    public final boolean getEnableNewEventNotify() {
        return this.enableNewEventNotify;
    }

    public final boolean getEnablePlayerBasenew() {
        return this.enablePlayerBasenew;
    }

    public final boolean getEnablePlayerPerformanceData() {
        return this.enablePlayerPerformanceData;
    }

    public final boolean getEnablePlayerUsedMetrics() {
        return this.enablePlayerUsedMetrics;
    }

    public final boolean getEnablePreConnect() {
        return this.enablePreConnect;
    }

    public final boolean getEnableWtnRtcPlayer() {
        return this.enableWtnRtcPlayer;
    }

    public final boolean getGetMetricsFromVqos() {
        return this.getMetricsFromVqos;
    }

    public final boolean getInnerSetting() {
        return this.innerSetting;
    }

    public final boolean getListenTTVideoEnginePlayer() {
        return this.listenTTVideoEnginePlayer;
    }

    public final boolean getLynxNewApi() {
        return this.lynxNewApi;
    }

    public final void setEnableFeatureManager(boolean z) {
        this.enableFeatureManager = z;
    }
}
