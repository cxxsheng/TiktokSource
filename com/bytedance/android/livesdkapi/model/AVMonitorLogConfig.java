package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes8.dex */
public final class AVMonitorLogConfig {

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("rtc_log_type")
    public List<String> rtcLogType = CollectionsKt__CollectionsJVMKt.listOf("live_client_monitor_log");

    @SerializedName("stack_trace")
    public boolean stackTrace = true;

    @SerializedName("stack_trace_depth")
    public int stackTraceDepth = 18;

    @SerializedName("event_map")
    public Map<String, String> eventMap = MapsKt__MapsKt.mapOf(TuplesKt.to("rtc_engine_api_call", "sdk_interface_call"), TuplesKt.to("livecore_api_call", "sdk_interface_call"));
}
