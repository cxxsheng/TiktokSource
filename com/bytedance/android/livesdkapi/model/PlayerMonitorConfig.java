package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerMonitorConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_alogger")
    public final boolean enableALogger;

    @SerializedName("enable_app_log")
    public final boolean enableAppLog;

    @SerializedName("enable_black_screen_monitor")
    public final boolean enableBlackScreenMonitor;

    @SerializedName("enable_exception_logger")
    public final boolean enableExceptionLogger;

    @SerializedName("enable_npth_logger")
    public final boolean enableNpthLogger;

    @SerializedName("enable_npth_logger_v2")
    public final boolean enableNpthLoggerV2;

    @SerializedName("enable_outer_logger")
    public final boolean enableOuterLogger;

    @SerializedName("enable_render_monitor")
    public final boolean enableRenderMonitor;

    @SerializedName("enable_sei_logger")
    public final boolean enableSeiLogger;

    @SerializedName("enable_sei_parse_report")
    public final boolean enableSeiParseReport;

    @SerializedName("enable_spmLogger_logger")
    public final boolean enableSpmLoggerLogger;

    @SerializedName("enable_stall_monitor")
    public final boolean enableStallMonitor;

    @SerializedName("enable_stream_info_for_slardar")
    public final boolean enableStreamInfoSlardar;

    @SerializedName("enable_trace_logger")
    public final boolean enableTraceLogger;

    @SerializedName("enable_traffic_monitor")
    public final boolean enableTrafficMonitor;

    @SerializedName("enable_vqos_logger")
    public final boolean enableVqosLogger;

    @SerializedName("monitor_listeners_opt")
    public final boolean monitorListenersOpt;

    @SerializedName("report_mute_call_stack")
    public final boolean reportMuteCallStack;

    @SerializedName("report_mute_to_trace")
    public final boolean reportMuteToTrace;

    @SerializedName("report_video_codec2")
    public final boolean reportVideoCodec2;

    @SerializedName("vqos_params_collect")
    public final boolean vqosParamsCollect;

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableALogger() {
        return this.enableALogger;
    }

    public final boolean getEnableAppLog() {
        return this.enableAppLog;
    }

    public final boolean getEnableBlackScreenMonitor() {
        return this.enableBlackScreenMonitor;
    }

    public final boolean getEnableExceptionLogger() {
        return this.enableExceptionLogger;
    }

    public final boolean getEnableNpthLogger() {
        return this.enableNpthLogger;
    }

    public final boolean getEnableNpthLoggerV2() {
        return this.enableNpthLoggerV2;
    }

    public final boolean getEnableOuterLogger() {
        return this.enableOuterLogger;
    }

    public final boolean getEnableRenderMonitor() {
        return this.enableRenderMonitor;
    }

    public final boolean getEnableSeiLogger() {
        return this.enableSeiLogger;
    }

    public final boolean getEnableSeiParseReport() {
        return this.enableSeiParseReport;
    }

    public final boolean getEnableSpmLoggerLogger() {
        return this.enableSpmLoggerLogger;
    }

    public final boolean getEnableStallMonitor() {
        return this.enableStallMonitor;
    }

    public final boolean getEnableStreamInfoSlardar() {
        return this.enableStreamInfoSlardar;
    }

    public final boolean getEnableTraceLogger() {
        return this.enableTraceLogger;
    }

    public final boolean getEnableTrafficMonitor() {
        return this.enableTrafficMonitor;
    }

    public final boolean getEnableVqosLogger() {
        return this.enableVqosLogger;
    }

    public final boolean getMonitorListenersOpt() {
        return this.monitorListenersOpt;
    }

    public final boolean getReportMuteCallStack() {
        return this.reportMuteCallStack;
    }

    public final boolean getReportMuteToTrace() {
        return this.reportMuteToTrace;
    }

    public final boolean getReportVideoCodec2() {
        return this.reportVideoCodec2;
    }

    public final boolean getVqosParamsCollect() {
        return this.vqosParamsCollect;
    }

    public PlayerMonitorConfig() {
        this(false, false, false, false, true, true, true, true, true, true, false, false);
    }

    public PlayerMonitorConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.enableAppLog = z;
        this.enableBlackScreenMonitor = z2;
        this.enableTrafficMonitor = z3;
        this.enableStallMonitor = z4;
        this.enableVqosLogger = z5;
        this.enableALogger = z6;
        this.enableExceptionLogger = z7;
        this.enableSpmLoggerLogger = z8;
        this.enableOuterLogger = z9;
        this.enable = z10;
        this.enableNpthLogger = z11;
        this.enableTraceLogger = z12;
        this.vqosParamsCollect = true;
        this.reportMuteToTrace = true;
        this.monitorListenersOpt = true;
        this.enableSeiParseReport = true;
    }
}
