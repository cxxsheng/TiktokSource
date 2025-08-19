package com.bytedance.ies.ugc.aweme.dito.config;

import X.C1913380zmX;
import X.C1913390zmY;
import X.C1915000zp9;
import X.C376201Rl;
import com.bytedance.ies.ugc.aweme.dito.settings.DitoSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public final class AwemeDitoSetting extends DitoSettings {

    @SerializedName("dito_disable_append_params_fmp")
    public final boolean disableAppendParamsOfFmp;

    @SerializedName("disable_fmp_view_diff")
    public boolean disableFmpViewDiff;

    @SerializedName("disable_report_ugc_dito")
    public final boolean disableReportUgcDito;

    @SerializedName("dito_chunk_interceptor_check_state")
    public final boolean ditoChunkInterceptorCheckState;

    @SerializedName("dito_component_stats_tea_rate")
    public final double ditoComponentStatsTeaRate;

    @SerializedName("dito_immediate_recovery_config_timeout")
    public final Long ditoImmediateRecoveryConfigTimeout;

    @SerializedName("dito_lynx_prefetch_config")
    public final Map<String, List<C1915000zp9>> ditoLynxPrefetchConfig;

    @SerializedName("dito_page_recovery_config")
    public final Map<String, C1913390zmY> ditoPageRecoveryConfig;

    @SerializedName("dito_performance_chain_tea_rate")
    public final double ditoPerformanceChainTeaRate;

    @SerializedName("dito_recovery_config")
    public final Map<String, C1913380zmX> ditoRecoveryConfig;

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

    @SerializedName("prefetch_interceptor_enable")
    public final boolean prefetchInterceptorEnable = true;

    @SerializedName("prefetch_interceptor_upload_rate")
    public final double prefetchInterceptorUploadRate = 1.0E-4d;

    @SerializedName("dito_report_event_tea_rate")
    public final double ditoReportEventToTeaRate = 1.0d;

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
    public final transient Lazy ditoNestedScrollConfig$delegate = LazyKt__LazyJVMKt.lazy((AwemeDitoSetting$ditoNestedScrollConfig$2) new Function0<C376201Rl>() { // from class: com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSetting$ditoNestedScrollConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C376201Rl invoke() {
            return new C376201Rl();
        }
    });

    @SerializedName("dito_destroy_headless_lynx_timeout")
    public final long destroyHeadlessLynxTimeout = PageSessionHandleDelay.DEFAULT;

    @SerializedName("dito_adapter_scrolling_view_in_sub_stick")
    public final boolean adapterScrollingViewInSubStick = true;

    @SerializedName("fix_lynx_layout_call_api_error")
    public final boolean fixLynxLayoutCallApiError = true;

    @SerializedName("send_dito_body_scroll_dy")
    public final boolean sendDitoBodyScrollDy = true;

    public final boolean getAdapterScrollingViewInSubStick() {
        return this.adapterScrollingViewInSubStick;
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

    public final boolean getDisableReportUgcDito() {
        return this.disableReportUgcDito;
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

    public final Map<String, List<C1915000zp9>> getDitoLynxPrefetchConfig() {
        return this.ditoLynxPrefetchConfig;
    }

    public final int getDitoOnlineLogLevel() {
        return this.ditoOnlineLogLevel;
    }

    public final boolean getDitoOnlineLogOpen() {
        return this.ditoOnlineLogOpen;
    }

    public final Map<String, C1913390zmY> getDitoPageRecoveryConfig() {
        return this.ditoPageRecoveryConfig;
    }

    public final double getDitoParseStatsTeaRate() {
        return this.ditoParseStatsTeaRate;
    }

    public final double getDitoPerformanceChainTeaRate() {
        return this.ditoPerformanceChainTeaRate;
    }

    public final Map<String, C1913380zmX> getDitoRecoveryConfig() {
        return this.ditoRecoveryConfig;
    }

    public final boolean getDitoReportDitoEventToSlardar() {
        return this.ditoReportDitoEventToSlardar;
    }

    public final double getDitoReportEventToTeaRate() {
        return this.ditoReportEventToTeaRate;
    }

    public final boolean getFixLynxLayoutCallApiError() {
        return this.fixLynxLayoutCallApiError;
    }

    public final Map<String, Object> getNestedScrollV2EnableByScene() {
        return this.nestedScrollV2EnableByScene;
    }

    public final boolean getPrefetchInterceptorEnable() {
        return this.prefetchInterceptorEnable;
    }

    public final double getPrefetchInterceptorUploadRate() {
        return this.prefetchInterceptorUploadRate;
    }

    public final boolean getSendDitoBodyScrollDy() {
        return this.sendDitoBodyScrollDy;
    }

    public final boolean getUseLynxSelfCheckCompleteShow() {
        return this.useLynxSelfCheckCompleteShow;
    }

    public final C376201Rl getDitoNestedScrollConfig() {
        return (C376201Rl) this.ditoNestedScrollConfig$delegate.getValue();
    }

    public final void setDisableFmpViewDiff(boolean z) {
        this.disableFmpViewDiff = z;
    }
}
