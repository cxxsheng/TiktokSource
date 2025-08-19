package com.bytedance.locallife.dito.common.settings;

import X.C1913370zmW;
import X.C1913400zmZ;
import X.C1915010zpA;
import com.bytedance.locallife.dito.host.settings.DitoSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public final class DitoCommonSetting extends DitoSettings {

    @SerializedName("dito_disable_append_params_fmp")
    public final boolean disableAppendParamsOfFmp;

    @SerializedName("disable_fmp_view_diff")
    public boolean disableFmpViewDiff;

    @SerializedName("dito_chunk_interceptor_check_state")
    public final boolean ditoChunkInterceptorCheckState;

    @SerializedName("dito_component_stats_tea_rate")
    public final double ditoComponentStatsTeaRate;

    @SerializedName("dito_immediate_recovery_config_timeout")
    public final Long ditoImmediateRecoveryConfigTimeout;

    @SerializedName("dito_lynx_prefetch_config")
    public final Map<String, List<C1915010zpA>> ditoLynxPrefetchConfig;

    @SerializedName("dito_page_recovery_config")
    public final Map<String, C1913400zmZ> ditoPageRecoveryConfig;

    @SerializedName("dito_performance_chain_tea_rate")
    public final double ditoPerformanceChainTeaRate;

    @SerializedName("dito_recovery_config")
    public final Map<String, C1913370zmW> ditoRecoveryConfig;

    @SerializedName("dito_report_event_tea_rate")
    public final int ditoReportEventToTeaRate;

    @SerializedName("dito_chunk_downgrade_threshold")
    public final int ditoChunkDowngradeThreshold = 5;

    @SerializedName("dito_online_log_open")
    public final boolean ditoOnlineLogOpen = true;

    @SerializedName("dito_online_log_level")
    public final int ditoOnlineLogLevel = 5;

    @SerializedName("dito_component_stats_switch")
    public final boolean ditoComponentStatsSwitch = true;

    @SerializedName("dito_page_parse_stats_tea_rate")
    public final double ditoParseStatsTeaRate = 0.001d;

    @SerializedName("dito_lynx_decode_stats_tea_rate")
    public final double ditoLynxDecodeStateTeaRate = 0.001d;

    @SerializedName("dito_decoration_enable")
    public final boolean ditoDecorationEnable = true;

    @SerializedName("dito_fix_group_margin_error")
    public final boolean ditoFixGroupMarginError = true;

    @SerializedName("dito_fix_stick_space_view")
    public final boolean ditoFixStickSpaceView = true;

    @SerializedName("dito_report_dito_event_to_slardar")
    public final boolean ditoReportDitoEventToSlardar = true;

    @SerializedName("dito_fix_update_data_illegal_state")
    public final boolean ditoFixUpdateDataIllegalState = true;

    @SerializedName("dito_use_lynx_self_complete_show")
    public final boolean useLynxSelfCheckCompleteShow = true;

    @SerializedName("dito_nested_scroll_v2_enable_by_scene")
    public final Map<String, Object> nestedScrollV2EnableByScene = new LinkedHashMap();

    @SerializedName("dito_destroy_headless_lynx_timeout")
    public final long destroyHeadlessLynxTimeout = PageSessionHandleDelay.DEFAULT;

    @SerializedName("dito_adapter_scrolling_view_in_sub_stick")
    public final boolean adapterScrollingViewInSubStick = true;

    @SerializedName("fix_lynx_layout_call_api_error")
    public final boolean fixLynxLayoutCallApiError = true;

    @SerializedName("enable_btm_params_to_lynx_data")
    public boolean enableBtmParamsToLynxData = true;

    @SerializedName("enable_btm_component_size_check")
    public boolean enableBtmComponentSizeCheck = true;

    @SerializedName("btm_component_max_watch_layout_ts")
    public long btmComponentMaxWatchLayoutTs = 5000;

    @SerializedName("send_dito_body_scroll_dy")
    public final boolean sendDitoBodyScrollDy = true;

    public final boolean getAdapterScrollingViewInSubStick() {
        return this.adapterScrollingViewInSubStick;
    }

    public final long getBtmComponentMaxWatchLayoutTs() {
        return this.btmComponentMaxWatchLayoutTs;
    }

    public final long getDestroyHeadlessLynxTimeout() {
        return this.destroyHeadlessLynxTimeout;
    }

    public final boolean getDisableAppendParamsOfFmp() {
        return this.disableAppendParamsOfFmp;
    }

    public final boolean getDisableFmpViewDiff() {
        return this.disableFmpViewDiff;
    }

    public final int getDitoChunkDowngradeThreshold() {
        return this.ditoChunkDowngradeThreshold;
    }

    public final boolean getDitoChunkInterceptorCheckState() {
        return this.ditoChunkInterceptorCheckState;
    }

    public final boolean getDitoComponentStatsSwitch() {
        return this.ditoComponentStatsSwitch;
    }

    public final double getDitoComponentStatsTeaRate() {
        return this.ditoComponentStatsTeaRate;
    }

    public final boolean getDitoDecorationEnable() {
        return this.ditoDecorationEnable;
    }

    public final boolean getDitoFixGroupMarginError() {
        return this.ditoFixGroupMarginError;
    }

    public final boolean getDitoFixStickSpaceView() {
        return this.ditoFixStickSpaceView;
    }

    public final boolean getDitoFixUpdateDataIllegalState() {
        return this.ditoFixUpdateDataIllegalState;
    }

    public final Long getDitoImmediateRecoveryConfigTimeout() {
        return this.ditoImmediateRecoveryConfigTimeout;
    }

    public final double getDitoLynxDecodeStateTeaRate() {
        return this.ditoLynxDecodeStateTeaRate;
    }

    public final Map<String, List<C1915010zpA>> getDitoLynxPrefetchConfig() {
        return this.ditoLynxPrefetchConfig;
    }

    public final int getDitoOnlineLogLevel() {
        return this.ditoOnlineLogLevel;
    }

    public final boolean getDitoOnlineLogOpen() {
        return this.ditoOnlineLogOpen;
    }

    public final Map<String, C1913400zmZ> getDitoPageRecoveryConfig() {
        return this.ditoPageRecoveryConfig;
    }

    public final double getDitoParseStatsTeaRate() {
        return this.ditoParseStatsTeaRate;
    }

    public final double getDitoPerformanceChainTeaRate() {
        return this.ditoPerformanceChainTeaRate;
    }

    public final Map<String, C1913370zmW> getDitoRecoveryConfig() {
        return this.ditoRecoveryConfig;
    }

    public final boolean getDitoReportDitoEventToSlardar() {
        return this.ditoReportDitoEventToSlardar;
    }

    public final int getDitoReportEventToTeaRate() {
        return this.ditoReportEventToTeaRate;
    }

    public final boolean getEnableBtmComponentSizeCheck() {
        return this.enableBtmComponentSizeCheck;
    }

    public final boolean getEnableBtmParamsToLynxData() {
        return this.enableBtmParamsToLynxData;
    }

    public final boolean getFixLynxLayoutCallApiError() {
        return this.fixLynxLayoutCallApiError;
    }

    public final Map<String, Object> getNestedScrollV2EnableByScene() {
        return this.nestedScrollV2EnableByScene;
    }

    public final boolean getSendDitoBodyScrollDy() {
        return this.sendDitoBodyScrollDy;
    }

    public final boolean getUseLynxSelfCheckCompleteShow() {
        return this.useLynxSelfCheckCompleteShow;
    }

    public final void setBtmComponentMaxWatchLayoutTs(long j) {
        this.btmComponentMaxWatchLayoutTs = j;
    }

    public final void setDisableFmpViewDiff(boolean z) {
        this.disableFmpViewDiff = z;
    }

    public final void setEnableBtmComponentSizeCheck(boolean z) {
        this.enableBtmComponentSizeCheck = z;
    }

    public final void setEnableBtmParamsToLynxData(boolean z) {
        this.enableBtmParamsToLynxData = z;
    }
}
