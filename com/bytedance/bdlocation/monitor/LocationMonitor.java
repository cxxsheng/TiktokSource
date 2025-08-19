package com.bytedance.bdlocation.monitor;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.store.BDLightLocationCache;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LocationMonitor {
    public static AtomicBoolean isUploadLightLocationMonitor = new AtomicBoolean(false);

    public static void getLightLocationMonitor() throws JSONException {
        if (isUploadLightLocationMonitor.getAndSet(true)) {
            return;
        }
        JSONObject andClearRequestCellUpdateMonitorData = BDLightLocationCache.getAndClearRequestCellUpdateMonitorData();
        JSONObject andClearRequestWifiCacheUpdateMonitorData = BDLightLocationCache.getAndClearRequestWifiCacheUpdateMonitorData();
        JSONObject andClearLightLocationMonitorData = BDLightLocationCache.getAndClearLightLocationMonitorData();
        requestLightLocationInfoUpdateMonitor(andClearRequestCellUpdateMonitorData, "cell");
        requestLightLocationInfoUpdateMonitor(andClearRequestWifiCacheUpdateMonitorData, "wifi");
        getLightLocationInfoMonitor(andClearLightLocationMonitorData);
        lightLocationInfoUpdateWholeMonitor(andClearRequestCellUpdateMonitorData, andClearRequestWifiCacheUpdateMonitorData, andClearLightLocationMonitorData);
    }

    public static void locationExtraDataTraceLogSuccessReport(LocationOption locationOption) {
        LocationExtraDataTraceLogger locationExtraDataTraceLogger;
        if (locationOption == null || (locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger()) == null) {
            return;
        }
        locationExtraDataTraceLogger.locationExtraDataSuccessReport();
    }

    public static void fetchStationDuration(long j) {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutLong(jSONObject, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_fetch_station_duration", null, jSONObject);
    }

    public static void overseasLocationFailedGetCache(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_validity", z);
        JsonUtil.safePutLong(jSONObject, "cache_time", BDLocationConfig.getOverseasGetLocationFailedUseCacheValidity());
        LocationMonitorUtil.monitorEvent("bd_location_overseas_cache_validity", jSONObject, null, null);
    }

    public static void doFirstSubmitDuration(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_main_process", ProcessUtils.isMainProcess(BDLocationConfig.getContext()));
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_first_submit_duration", jSONObject, jSONObject2);
    }

    public static void withoutCert(String str) {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "method_name", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "stack_trace", Log.getStackTraceString(new Throwable()));
        LocationMonitorUtil.monitorEvent("bd_location_without_bpea_interface", jSONObject, null, jSONObject2);
    }

    public static void getLightLocationInfoMonitor(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_cold_boot");
        boolean zOptBoolean2 = jSONObject.optBoolean("is_downgrade");
        long jOptLong = jSONObject.optLong("app_boot_time");
        String strOptString = jSONObject.optString("light_location_type");
        boolean zOptBoolean3 = jSONObject.optBoolean("has_cell_location_info");
        boolean zOptBoolean4 = jSONObject.optBoolean("has_wifi_location_info");
        long jOptLong2 = jSONObject.optLong("cold_boot_to_get_light_location_info_duration");
        boolean zOptBoolean5 = jSONObject.optBoolean("has_light_location_info");
        boolean zOptBoolean6 = jSONObject.optBoolean("is_start_cell_light_request");
        boolean zOptBoolean7 = jSONObject.optBoolean("is_end_cell_light_request");
        boolean zOptBoolean8 = jSONObject.optBoolean("is_start_wifi_light_request");
        boolean zOptBoolean9 = jSONObject.optBoolean("is_end_wifi_light_request");
        int iOptInt = jSONObject.optInt("has_location_permission");
        boolean zOptBoolean10 = jSONObject.optBoolean("is_activity_component_type");
        int iOptInt2 = jSONObject.optInt("feed_has_available_data");
        int iOptInt3 = jSONObject.optInt("feed_call_type");
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject2, "is_cold_boot", zOptBoolean);
        JsonUtil.safePutBoolean(jSONObject2, "is_downgrade", zOptBoolean2);
        JsonUtil.safePutBoolean(jSONObject2, "has_cell_location_info", zOptBoolean3);
        JsonUtil.safePutBoolean(jSONObject2, "has_wifi_location_info", zOptBoolean4);
        JsonUtil.safePutString(jSONObject2, "light_location_type", strOptString);
        JsonUtil.safePutBoolean(jSONObject2, "has_light_location_info", zOptBoolean5);
        JsonUtil.safePutBoolean(jSONObject2, "is_start_cell_light_request", zOptBoolean6);
        JsonUtil.safePutBoolean(jSONObject2, "is_end_cell_light_request", zOptBoolean7);
        JsonUtil.safePutBoolean(jSONObject2, "is_start_wifi_light_request", zOptBoolean8);
        JsonUtil.safePutBoolean(jSONObject2, "is_end_wifi_light_request", zOptBoolean9);
        JsonUtil.safePutInt(jSONObject2, "has_location_permission", iOptInt);
        JsonUtil.safePutBoolean(jSONObject2, "is_activity_component_type", zOptBoolean10);
        JsonUtil.safePutInt(jSONObject2, "feed_has_available_data", iOptInt2);
        JsonUtil.safePutInt(jSONObject2, "feed_call_type", iOptInt3);
        JSONObject jSONObject3 = new JSONObject();
        if (jOptLong2 != 0) {
            JsonUtil.safePutLong(jSONObject3, "cold_boot_to_get_light_location_info_duration", jOptLong2);
        }
        JSONObject jSONObject4 = new JSONObject();
        if (jOptLong > 0) {
            JsonUtil.safePutLong(jSONObject4, "app_boot_time", jOptLong);
        }
        LocationMonitorUtil.monitorEvent("bd_location_cold_boot_get_light_location_duration", jSONObject2, jSONObject3, jSONObject4);
    }

    public static void lbsLightLocationTraceMetricBegin(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str) {
        lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, str, false);
    }

    public static void lbsLightLocationTraceMetricEnd(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str) {
        lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, str, false);
    }

    public static void locationExtraDataTraceLogBegin(LocationExtraDataTraceLogger locationExtraDataTraceLogger, String str) {
        if (locationExtraDataTraceLogger == null) {
            return;
        }
        locationExtraDataTraceLogger.begin(str);
    }

    public static void locationExtraDataTraceLogEnd(LocationExtraDataTraceLogger locationExtraDataTraceLogger, String str) {
        if (locationExtraDataTraceLogger == null) {
            return;
        }
        locationExtraDataTraceLogger.end(str);
    }

    public static void locationTraceLogBegin(LocationTraceLogger locationTraceLogger, String str) {
        if (locationTraceLogger == null) {
            return;
        }
        locationTraceLogger.begin(str);
    }

    public static void locationTraceLogEnd(LocationTraceLogger locationTraceLogger, String str) {
        if (locationTraceLogger == null) {
            return;
        }
        locationTraceLogger.end(str);
    }

    public static void locationExtraDataTraceLogErrorReport(LocationOption locationOption, BDLocationException bDLocationException) {
        LocationExtraDataTraceLogger locationExtraDataTraceLogger;
        if (locationOption == null || (locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger()) == null) {
            return;
        }
        locationExtraDataTraceLogger.locationExtraDataErrorReport(bDLocationException);
    }

    public static void locationTraceLogErrorReport(LocationOption locationOption, BDLocationException bDLocationException) throws JSONException {
        LocationTraceLogger locationTraceLogger;
        if (locationOption == null || (locationTraceLogger = locationOption.getLocationTraceLogger()) == null) {
            return;
        }
        locationTraceLogger.locationErrorReport(bDLocationException);
    }

    public static void locationTraceLogSuccessReport(BDLocation bDLocation, LocationOption locationOption) throws JSONException {
        LocationTraceLogger locationTraceLogger;
        if (locationOption == null || (locationTraceLogger = locationOption.getLocationTraceLogger()) == null) {
            return;
        }
        locationTraceLogger.locationSuccessReport(bDLocation, locationOption);
    }

    public static void doBpeaCertParamsNull(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "bpea_action", str2);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "cert_token", str);
        LocationMonitorUtil.monitorEvent("bd_location_bpea_check_params_null", jSONObject, null, jSONObject2);
    }

    public static void fetchWifiDuration(long j, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_cache", z);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_fetch_wifi_duration", jSONObject, jSONObject2);
    }

    public static void gpsCheckRegion(boolean z, boolean z2) {
        if (z != z2) {
            JSONObject jSONObject = new JSONObject();
            JsonUtil.safePutBoolean(jSONObject, "is_gps_chinese_channel", z);
            JsonUtil.safePutBoolean(jSONObject, "is_region_in_chinese_channel", z2);
            LocationMonitorUtil.monitorEvent("bd_location_gps_check_region", jSONObject, null, null);
        }
    }

    public static void checkLocationProviderEnabledError(Exception exc, String str) {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "location_provider", str);
        JSONObject jSONObject2 = new JSONObject();
        if (exc != null) {
            JsonUtil.safePutString(jSONObject2, "detail_err_msg", exc.getMessage());
        }
        LocationMonitorUtil.monitorEvent("check_location_provider_enabled_error", jSONObject, null, jSONObject2);
    }

    public static void doConnectWifiInfo(boolean z, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_open", LocationUtil.isWifiOpen());
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_cache", z);
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_null", TextUtils.isEmpty(str));
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "connect_wifi_info", str);
        JsonUtil.safePutString(jSONObject2, "stack_trace", Log.getStackTraceString(new Throwable()));
        LocationMonitorUtil.monitorEvent("bd_location_connect_wifi_info", jSONObject, null, jSONObject2);
    }

    public static void doFirstLocationDuration(long j, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_cache", z);
        JsonUtil.safePutBoolean(jSONObject, "is_main_process", ProcessUtils.isMainProcess(BDLocationConfig.getContext()));
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_first_location_duration", jSONObject, jSONObject2);
    }

    public static void doScanWiFiList(boolean z, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_open", LocationUtil.isWifiOpen());
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_cache", z);
        JsonUtil.safePutBoolean(jSONObject, "is_wifi_null", TextUtils.isEmpty(str));
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "scan_wifi_list", str);
        JsonUtil.safePutString(jSONObject2, "stack_trace", Log.getStackTraceString(new Throwable()));
        LocationMonitorUtil.monitorEvent("bd_location_scan_wifi_list", jSONObject, null, jSONObject2);
    }

    public static void uploadAllStackTraces(String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JSONObject jSONObject = new JSONObject();
            JsonUtil.safePutString(jSONObject, "method_name", str);
            JSONObject jSONObject2 = new JSONObject();
            JsonUtil.safePutString(jSONObject2, "stack_trace", str2);
            LocationMonitorUtil.monitorEvent("bd_location_all_traces", jSONObject, null, jSONObject2);
        }
    }

    public static void certNullCheck(String str, Object obj) throws JSONException {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bpea cert is null:");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(stackTraceElement.toString());
                sb3.append("\n");
                sb2.append(StringBuilderCache.release(sb3));
            }
        }
        doBpeaCertIsNull(str, System.currentTimeMillis() - jCurrentTimeMillis, sb2.toString());
    }

    public static void requestLightLocationInfoUpdateMonitor(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_success");
        boolean zOptBoolean2 = jSONObject.optBoolean("is_cold_boot");
        boolean zOptBoolean3 = jSONObject.optBoolean("is_downgrade");
        if (zOptBoolean) {
            boolean zOptBoolean4 = jSONObject.optBoolean("has_light_location_info");
            requestLightLocationUpdateSuccess(jSONObject.optLong("total_duration"), zOptBoolean4, zOptBoolean2, jSONObject.optLong("cold_boot_to_start_request"), jSONObject.optLong("cold_boot_to_end_request"), zOptBoolean3, jSONObject.optLong("cache_data_interval"), str);
            return;
        }
        requestLightLocationUpdateError(jSONObject.optString("err_msg"), zOptBoolean2, zOptBoolean3, str);
    }

    public static void lbsLightLocationTracePutCategoryData(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str, Object obj) {
        if (lBSLightLocationTraceLogger == null) {
            return;
        }
        lBSLightLocationTraceLogger.putCategoryData(str, obj);
    }

    public static void lbsLightLocationTracePutLogExtra(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str, Object obj) {
        if (lBSLightLocationTraceLogger == null) {
            return;
        }
        lBSLightLocationTraceLogger.putLogExtra(str, obj);
    }

    public static void lbsLightLocationTracePutMetricData(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str, long j) {
        if (lBSLightLocationTraceLogger == null) {
            return;
        }
        lBSLightLocationTraceLogger.putReportMetricData(str, j);
    }

    public static void locationExtraDataTracePutCategoryData(LocationExtraDataTraceLogger locationExtraDataTraceLogger, String str, Object obj) {
        if (locationExtraDataTraceLogger == null) {
            return;
        }
        locationExtraDataTraceLogger.putCategoryData(str, obj);
    }

    public static void locationExtraDataTracePutExtraData(LocationExtraDataTraceLogger locationExtraDataTraceLogger, String str, Object obj) {
        if (locationExtraDataTraceLogger == null) {
            return;
        }
        locationExtraDataTraceLogger.putLogExtra(str, obj);
    }

    public static void locationExtraDataTracePutMetricData(LocationExtraDataTraceLogger locationExtraDataTraceLogger, String str, long j) {
        if (locationExtraDataTraceLogger == null) {
            return;
        }
        locationExtraDataTraceLogger.putReportMetricData(str, j);
    }

    public static void locationTracePutCategoryData(LocationTraceLogger locationTraceLogger, String str, Object obj) {
        if (locationTraceLogger == null) {
            return;
        }
        locationTraceLogger.putCategoryData(str, obj);
    }

    public static void locationTracePutLogExtra(LocationTraceLogger locationTraceLogger, String str, Object obj) {
        if (locationTraceLogger == null) {
            return;
        }
        locationTraceLogger.putLogExtra(str, obj);
    }

    public static void locationTracePutMetricData(LocationTraceLogger locationTraceLogger, String str, long j) {
        if (locationTraceLogger == null) {
            return;
        }
        locationTraceLogger.putReportMetricData(str, j);
    }

    public static void lbsLightLocationTraceMetricBegin(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str, boolean z) {
        if (!z && lBSLightLocationTraceLogger != null) {
            lBSLightLocationTraceLogger.begin(str);
        }
    }

    public static void lbsLightLocationTraceMetricEnd(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, String str, boolean z) {
        if (!z && lBSLightLocationTraceLogger != null) {
            lBSLightLocationTraceLogger.end(str);
        }
    }

    public static void doBpeaCertIsNull(String str, long j, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "method_name", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "stacktrace_duration", j);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtil.safePutString(jSONObject3, "stack_trace", str2);
        LocationMonitorUtil.monitorEvent("bd_location_bpea_cert_null", jSONObject, jSONObject2, jSONObject3);
    }

    public static void doGeocode(long j, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_geocode", jSONObject, jSONObject2);
    }

    public static void doScanRefresh(long j, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_scan_refresh", jSONObject, jSONObject2);
    }

    public static void doScanUpload(long j, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_scan_upload", jSONObject, jSONObject2);
    }

    public static void fetchTracerouteConfig(long j, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_traceroute_fetch_config", jSONObject, jSONObject2);
    }

    public static void monitorReflectScanResultFailed(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutInt(jSONObject, "type", i2);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "err_msg", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorReflectScanResultFailed, categories: ");
        sb.append(jSONObject);
        sb.append(", logExtras: ");
        sb.append(jSONObject2);
        Logger.i(StringBuilderCache.release(sb));
        LocationMonitorUtil.monitorEvent("reflect_scan_result_failed", jSONObject, null, jSONObject2);
    }

    public static void uploadInitInfo(long j, long j2, long j3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutLong(jSONObject, "total_duration", j3);
        if (j > 0) {
            JsonUtil.safePutLong(jSONObject, "end_init_duration", j);
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "app_boot_time", j2);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_init", null, jSONObject, jSONObject2);
    }

    public static void uploadRestrictedInfo(long j, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_restricted_info", jSONObject, jSONObject2);
    }

    public static void lightLocationInfoUpdateWholeMonitor(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        boolean z6 = true;
        if (jSONObject != null) {
            z = true;
        } else {
            z = false;
        }
        JsonUtil.safePutBoolean(jSONObject4, "has_request_cell_monitor", z);
        if (jSONObject2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        JsonUtil.safePutBoolean(jSONObject4, "has_request_wifi_monitor", z2);
        if (jSONObject3 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        JsonUtil.safePutBoolean(jSONObject4, "has_get_light_monitor", z3);
        int iOptInt = PermissionManager.LOCATION_PERMISSION_UNKNOWN;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("has_location_permission");
        }
        if (jSONObject2 != null) {
            iOptInt = jSONObject2.optInt("has_location_permission");
        }
        JsonUtil.safePutInt(jSONObject4, "has_location_permission", iOptInt);
        if (jSONObject != null && jSONObject.optBoolean("has_light_location_info")) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (jSONObject2 != null && jSONObject2.optBoolean("has_light_location_info")) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z4 && !z5) {
            z6 = false;
        }
        JsonUtil.safePutBoolean(jSONObject4, "request_has_light_location_info", z6);
        addCellMonitorData(jSONObject, z4, jSONObject4, jSONObject5, jSONObject6);
        addWifiMonitorData(jSONObject2, z5, jSONObject4, jSONObject5, jSONObject6);
        addGetMonitorData(jSONObject3, jSONObject4, jSONObject5, jSONObject6);
        LocationMonitorUtil.monitorEvent("bd_location_request_light_location_whole_info", jSONObject4, jSONObject5, jSONObject6);
    }

    public static void doDesiredLocationFail(long j, BDLocationException bDLocationException, LocationOption locationOption) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bDLocationException != null) {
            JsonUtil.safePutString(jSONObject, "location_name", bDLocationException.getSdkName());
            JsonUtil.safePutBoolean(jSONObject, "is_timeout", bDLocationException.getCode().equals("0"));
            JsonUtil.safePutString(jSONObject, "err_code", bDLocationException.getCode());
            JsonUtil.safePutString(jSONObject, "err_msg", bDLocationException.getMessage());
        } else {
            JsonUtil.safePutString(jSONObject, "location_name", "");
            JsonUtil.safePutBoolean(jSONObject, "is_timeout", false);
            JsonUtil.safePutString(jSONObject, "err_code", "-2");
            JsonUtil.safePutString(jSONObject, "err_msg", "exception is null");
        }
        JsonUtil.safePutBoolean(jSONObject, "is_success", false);
        JsonUtil.safePutBoolean(jSONObject, "is_cache", false);
        JsonUtil.safePutBoolean(jSONObject, "is_cn", locationOption.isChineseRegion());
        JsonUtil.safePutBoolean(jSONObject, "is_background", locationOption.isBackground());
        try {
            JsonUtil.safePutString(jSONObject, "bpea_cert_token", BDLocationExtrasService.getBPEAManager().getBpeaToken(locationOption.getBpeaCert()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.mon.LocationMonitor", "doDesiredLocationFail", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("doDesiredLocationSuccess monitor put bpea_cert_token error");
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtil.safePutDouble(jSONObject3, "accuracy", 0.0d);
        JsonUtil.safePutLong(jSONObject3, "cache_time", locationOption.getMaxCacheTime());
        JsonUtil.safePutLong(jSONObject3, "timeout", locationOption.getLocationTimeOutMs());
        JsonUtil.safePutString(jSONObject3, "upload_source", locationOption.getUploadSource());
        JsonUtil.safePutLong(jSONObject3, "intel_upload_interval", locationOption.getUploadInterval());
        JsonUtil.safePutLong(jSONObject3, "cache_timestamp", 0L);
        JsonUtil.safePutLong(jSONObject3, "cache_duration", 0L);
        JsonUtil.safePutLong(jSONObject3, "timestamp", System.currentTimeMillis());
        LocationMonitorUtil.monitorEvent("bd_location_sdk_desired_location", jSONObject, jSONObject2, jSONObject3);
    }

    public static void doDesiredLocationSuccess(long j, BDLocation bDLocation, LocationOption locationOption) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "location_name", bDLocation.getLocationSDKName());
        JsonUtil.safePutString(jSONObject, "err_code", "200");
        JsonUtil.safePutString(jSONObject, "err_msg", "success");
        JsonUtil.safePutBoolean(jSONObject, "is_success", true);
        JsonUtil.safePutBoolean(jSONObject, "is_timeout", false);
        JsonUtil.safePutBoolean(jSONObject, "is_cache", bDLocation.isCache());
        JsonUtil.safePutBoolean(jSONObject, "is_cn", locationOption.isChineseRegion());
        JsonUtil.safePutBoolean(jSONObject, "is_background", locationOption.isBackground());
        JsonUtil.safePutInt(jSONObject, "locate_type", bDLocation.getLocationType());
        JsonUtil.safePutString(jSONObject, "server_locate_method", bDLocation.getServerLocateMethod());
        JsonUtil.safePutBoolean(jSONObject, "has_server_latlng", bDLocation.hasServerLatLng());
        JsonUtil.safePutBoolean(jSONObject, "is_server_locate_success", bDLocation.isServerLocateSuccess());
        try {
            JsonUtil.safePutString(jSONObject, "bpea_cert_token", BDLocationExtrasService.getBPEAManager().getBpeaToken(locationOption.getBpeaCert()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.mon.LocationMonitor", "doDesiredLocationSuccess", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("doDesiredLocationSuccess monitor put bpea_cert_token error");
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        JsonUtil.safePutDouble(jSONObject2, "accuracy", bDLocation.getAccuracy());
        JSONObject jSONObject3 = new JSONObject();
        JsonUtil.safePutLong(jSONObject3, "cache_time", locationOption.getMaxCacheTime());
        JsonUtil.safePutLong(jSONObject3, "timeout", locationOption.getLocationTimeOutMs());
        JsonUtil.safePutString(jSONObject3, "upload_source", locationOption.getUploadSource());
        JsonUtil.safePutLong(jSONObject3, "intel_upload_interval", locationOption.getUploadInterval());
        if (bDLocation.isCache()) {
            JsonUtil.safePutLong(jSONObject3, "cache_timestamp", bDLocation.getLocationMs());
            JsonUtil.safePutLong(jSONObject3, "cache_duration", System.currentTimeMillis() - bDLocation.getLocationMs());
        } else {
            JsonUtil.safePutLong(jSONObject3, "cache_timestamp", 0L);
            JsonUtil.safePutLong(jSONObject3, "cache_duration", 0L);
        }
        JsonUtil.safePutLong(jSONObject3, "timestamp", System.currentTimeMillis());
        LocationMonitorUtil.monitorEvent("bd_location_sdk_desired_location", jSONObject, jSONObject2, jSONObject3);
    }

    public static void doLightLocationError(String str, String str2, boolean z, boolean z2) throws JSONException {
        doLightLocation(0L, 0L, 0L, 0L, false, str, str2, z, z2);
    }

    public static void dimLocationCheckMonitor(String str, int i, long j, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "device_brand", str);
        JsonUtil.safePutInt(jSONObject, "check_result", i);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "dim_location_check_duration", j);
        JSONObject jSONObject3 = new JSONObject();
        if (th != null) {
            JsonUtil.safePutString(jSONObject3, "detail_err_msg", th.getMessage());
        }
        LocationMonitorUtil.monitorEvent("bd_dim_location_check", jSONObject, jSONObject2, jSONObject3);
    }

    public static void doBpeaCertCheck(String str, boolean z, String str2, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bpea check ");
        sb.append(z);
        sb.append(",token is:");
        sb.append(str2);
        Logger.i(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "method_name", str);
        JsonUtil.safePutBoolean(jSONObject, "is_valid", z);
        JsonUtil.safePutString(jSONObject, "cert_token", str2);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "elapsed_time", j);
        LocationMonitorUtil.monitorEvent("bd_location_bpea_check", jSONObject, jSONObject2, null);
    }

    public static void doGis(long j, int i, String str, int i2) throws JSONException {
        int i3;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i3);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutInt(jSONObject, "api_version", i2);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_gis", jSONObject, jSONObject2);
    }

    public static void doSubmit(long j, int i, String str, boolean z) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutBoolean(jSONObject, "is_background", z);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_submit_v2", jSONObject, jSONObject2);
    }

    public static void requestCellInfoUpdateMonitor(long j, boolean z, int i, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "request_cell_info_update_success", z);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "request_cell_info_update_duration", j);
        JSONObject jSONObject3 = new JSONObject();
        if (th != null) {
            JsonUtil.safePutString(jSONObject3, "detail_err_msg", th.getMessage());
        }
        LocationMonitorUtil.monitorEvent("bd_location_sdk_request_cell_info_update", jSONObject, jSONObject2, jSONObject3);
    }

    public static void requestLightLocationUpdateError(String str, boolean z, boolean z2, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_cold_boot", z);
        JsonUtil.safePutBoolean(jSONObject, "is_downgrade", z2);
        JsonUtil.safePutBoolean(jSONObject, "is_success", false);
        JsonUtil.safePutString(jSONObject, "light_location_type", str2);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "err_msg", str);
        LocationMonitorUtil.monitorEvent("bd_location_cold_boot_request_light_location_info", jSONObject, null, jSONObject2);
    }

    public static void uploadTraceroute(long j, int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutInt(jSONObject, "status", i);
        JsonUtil.safePutInt(jSONObject, "err_code", i2);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_traceroute_upload", jSONObject, jSONObject2);
    }

    public static void addGetMonitorData(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("has_cell_location_info");
            boolean zOptBoolean2 = jSONObject.optBoolean("has_wifi_location_info");
            long jOptLong = jSONObject.optLong("cold_boot_to_get_light_location_info_duration");
            boolean zOptBoolean3 = jSONObject.optBoolean("has_light_location_info");
            boolean zOptBoolean4 = jSONObject.optBoolean("is_start_cell_light_request");
            boolean zOptBoolean5 = jSONObject.optBoolean("is_end_cell_light_request");
            boolean zOptBoolean6 = jSONObject.optBoolean("is_start_wifi_light_request");
            boolean zOptBoolean7 = jSONObject.optBoolean("is_end_wifi_light_request");
            boolean zOptBoolean8 = jSONObject.optBoolean("is_activity_component_type");
            int iOptInt = jSONObject.optInt("feed_has_available_data");
            int iOptInt2 = jSONObject.optInt("feed_call_type");
            JsonUtil.safePutBoolean(jSONObject2, "get_has_cell_location_info", zOptBoolean);
            JsonUtil.safePutBoolean(jSONObject2, "get_has_wifi_location_info", zOptBoolean2);
            JsonUtil.safePutBoolean(jSONObject2, "get_has_light_location_info", zOptBoolean3);
            JsonUtil.safePutBoolean(jSONObject2, "is_start_cell_light_request", zOptBoolean4);
            JsonUtil.safePutBoolean(jSONObject2, "is_end_cell_light_request", zOptBoolean5);
            JsonUtil.safePutBoolean(jSONObject2, "is_start_wifi_light_request", zOptBoolean6);
            JsonUtil.safePutBoolean(jSONObject2, "is_end_wifi_light_request", zOptBoolean7);
            JsonUtil.safePutBoolean(jSONObject2, "get_is_activity_component_type", zOptBoolean8);
            JsonUtil.safePutInt(jSONObject2, "feed_has_available_data", iOptInt);
            JsonUtil.safePutInt(jSONObject2, "feed_call_type", iOptInt2);
            if (jOptLong != 0) {
                JsonUtil.safePutLong(jSONObject3, "cold_boot_to_get_light_location_info_duration", jOptLong);
            }
            long jOptLong2 = jSONObject.optLong("app_boot_time");
            if (jOptLong2 > 0) {
                JsonUtil.safePutLong(jSONObject4, "app_boot_time", jOptLong2);
            }
        }
    }

    public static void doSubmitSource(long j, int i, String str, boolean z, String str2) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutString(jSONObject, "err_msg", str);
        JsonUtil.safePutBoolean(jSONObject, "is_background", z);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JsonUtil.safePutString(jSONObject, "submit_source", str2);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_submit_source", jSONObject, jSONObject2);
    }

    public static void monitorLocationApiStatistics(int i, String str, String str2, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("method_id", i);
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
            jSONObject.put("member_name", str2);
            jSONObject.put(Scene.SCENE_SERVICE, z);
            jSONObject.put("intercept", z2);
            jSONObject2.put("count", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.mon.LocationMonitor", "monitorLocationApiStatistics", "org/json/JSONException", ProfileManager.VERSION);
        }
        LocationMonitorUtil.monitorEvent("bd_location_api_action", jSONObject, jSONObject2);
    }

    public static void uploadBaseInfo(String str, long j, int i, String str2, boolean z) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "upload_source", str);
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        JsonUtil.safePutInt(jSONObject, "status", i2);
        JsonUtil.safePutInt(jSONObject, "err_code", i);
        JsonUtil.safePutString(jSONObject, "err_msg", str2);
        JsonUtil.safePutBoolean(jSONObject, "is_background", z);
        JsonUtil.safePutString(jSONObject, "network_signature_mode", BDLocationConfig.getNetworkSignatureMode());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_base_info", jSONObject, jSONObject2);
    }

    public static void addCellMonitorData(JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("is_success");
            boolean zOptBoolean2 = jSONObject.optBoolean("is_cold_boot");
            boolean zOptBoolean3 = jSONObject.optBoolean("is_downgrade");
            JsonUtil.safePutLong(jSONObject3, "cell_execute_callback_duration", jSONObject.optLong("execute_callback_duration"));
            JsonUtil.safePutBoolean(jSONObject2, "is_cell_cold_boot", zOptBoolean2);
            JsonUtil.safePutBoolean(jSONObject2, "is_cell_downgrade", zOptBoolean3);
            JsonUtil.safePutBoolean(jSONObject2, "is_cell_success", zOptBoolean);
            if (zOptBoolean) {
                long jOptLong = jSONObject.optLong("cache_data_interval");
                long jOptLong2 = jSONObject.optLong("cold_boot_to_start_request");
                long jOptLong3 = jSONObject.optLong("cold_boot_to_end_request");
                long jOptLong4 = jSONObject.optLong("total_duration");
                JsonUtil.safePutBoolean(jSONObject2, "request_has_cell_light_location_info", z);
                JsonUtil.safePutLong(jSONObject3, "cache_cell_data_interval", jOptLong);
                JsonUtil.safePutLong(jSONObject3, "cell_total_duration", jOptLong4);
                JsonUtil.safePutLong(jSONObject3, "cell_cold_boot_to_start_request", jOptLong2);
                JsonUtil.safePutLong(jSONObject3, "cell_cold_boot_to_end_request", jOptLong3);
            } else {
                JsonUtil.safePutString(jSONObject4, "request_cell_err_msg", jSONObject.optString("err_msg"));
            }
            JsonUtil.safePutString(jSONObject2, "request_cell_err_code", jSONObject.optString("err_code", GeckoXAdapter.INVALID_BUCKET_ID));
        }
    }

    public static void addWifiMonitorData(JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("is_success");
            boolean zOptBoolean2 = jSONObject.optBoolean("is_cold_boot");
            boolean zOptBoolean3 = jSONObject.optBoolean("is_downgrade");
            JsonUtil.safePutLong(jSONObject3, "wifi_execute_callback_duration", jSONObject.optLong("execute_callback_duration"));
            JsonUtil.safePutBoolean(jSONObject2, "is_wifi_cold_boot", zOptBoolean2);
            JsonUtil.safePutBoolean(jSONObject2, "is_wifi_downgrade", zOptBoolean3);
            JsonUtil.safePutBoolean(jSONObject2, "is_wifi_success", zOptBoolean);
            if (zOptBoolean) {
                long jOptLong = jSONObject.optLong("cache_data_interval");
                long jOptLong2 = jSONObject.optLong("cold_boot_to_start_request");
                long jOptLong3 = jSONObject.optLong("cold_boot_to_end_request");
                long jOptLong4 = jSONObject.optLong("total_duration");
                JsonUtil.safePutBoolean(jSONObject2, "request_has_wifi_light_location_info", z);
                JsonUtil.safePutLong(jSONObject3, "cache_wifi_data_interval", jOptLong);
                JsonUtil.safePutLong(jSONObject3, "wifi_total_duration", jOptLong4);
                JsonUtil.safePutLong(jSONObject3, "wifi_cold_boot_to_start_request", jOptLong2);
                JsonUtil.safePutLong(jSONObject3, "wifi_cold_boot_to_end_request", jOptLong3);
            } else {
                JsonUtil.safePutString(jSONObject4, "request_wifi_err_msg", jSONObject.optString("err_msg"));
            }
            JsonUtil.safePutString(jSONObject2, "request_wifi_err_code", jSONObject.optString("err_code", GeckoXAdapter.INVALID_BUCKET_ID));
        }
    }

    public static void doColdBootLocateDuration(boolean z, boolean z2, String str, long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationMonitor doColdBootLocateDuration isSuccess: ");
        sb.append(z);
        sb.append(", isMainProcess: ");
        sb.append(z2);
        sb.append(", coldBootLocateTag: ");
        sb.append(str);
        sb.append(", startColdBootLocateDuration: ");
        sb.append(j);
        sb.append(", totalDuration: ");
        sb.append(j2);
        Logger.i(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_success", z);
        JsonUtil.safePutBoolean(jSONObject, "is_main_process", z2);
        JsonUtil.safePutString(jSONObject, "cold_boot_locate_tag", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "start_cold_boot_locate_duration", j);
        JsonUtil.safePutLong(jSONObject2, "total_duration", j2);
        LocationMonitorUtil.monitorEvent("bd_location_cold_boot_locate_duration", jSONObject, jSONObject2);
    }

    public static void nonLocationSceneException(int i, String str, String str2, long j, boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append(" LocationException");
        Throwable th = new Throwable(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i);
            jSONObject.put("method_id", StringBuilderCache.release(sb2));
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
            jSONObject.put("member_name", str2);
            jSONObject.put("biz_class_member", z);
            jSONObject.put("is_background", LocationUtil.isBackground());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(System.currentTimeMillis() - j);
            jSONObject2.put("stop_locate_interval", StringBuilderCache.release(sb3));
            jSONObject2.put("count", 1);
            LocationMonitorUtil.monitorEventWithException("bd_location_api_action_exception", jSONObject, jSONObject2, null, th);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.mon.LocationMonitor", "nonLocationSceneException", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void locationFrequencyMonitor(LocationOption locationOption, int i, long j, long j2, int i2, long j3) throws JSONException {
        if (locationOption == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject, "bpea_cert_token", locationOption.getUploadSource());
        JsonUtil.safePutInt(jSONObject, "location_reason_code", i);
        JsonUtil.safePutLong(jSONObject2, "cache_available_time", locationOption.getMaxCacheTime());
        if (j2 != -1) {
            JsonUtil.safePutLong(jSONObject2, "location_interval", j2);
        }
        if (j3 != -1) {
            JsonUtil.safePutLong(jSONObject2, "last_location_cache_time", j3);
            JsonUtil.safePutInt(jSONObject, "last_location_cache_condition", i2);
            JsonUtil.safePutLong(jSONObject2, "real_cache_interval", j - j3);
        }
        JsonUtil.safePutBoolean(jSONObject, "is_down_grade_location", locationOption.isDownGradeLocation());
        LocationMonitorUtil.monitorEvent("bd_location_frequency", jSONObject, jSONObject2, null);
    }

    public static void uploadAuthStatus(String str, int i, int i2, int i3, int i4, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "tag", str);
        JsonUtil.safePutInt(jSONObject, "auth_status", i);
        JsonUtil.safePutInt(jSONObject, "location_mode", i2);
        JsonUtil.safePutInt(jSONObject, "bluetooth_auth_status", i3);
        JsonUtil.safePutInt(jSONObject, "bluetooth_switch_status", i4);
        JsonUtil.safePutInt(jSONObject, "target_sdk_version", LocationUtil.getTargetSdkVersion());
        JsonUtil.safePutBoolean(jSONObject, "is_skip", z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationMonitor.uploadAuthStatus, categories: ");
        sb.append(jSONObject);
        Logger.i(StringBuilderCache.release(sb));
        LocationMonitorUtil.monitorEvent("bd_location_sdk_auth_status", jSONObject, null);
    }

    public static void doDesiredLocationDuration(String str, long j, String str2, String str3, String str4, boolean z, int i) throws JSONException {
        doDesiredLocationDuration(str, j, str2, str3, str4, z, i, "");
    }

    public static void monitorPassiveInit(final boolean z, final long j, final boolean z2, final boolean z3, final boolean z4, final String str, final Throwable th) {
        final RuntimeException runtimeException = new RuntimeException();
        AppExecutors.getInstance().diskIO().execute(new Runnable() { // from class: com.bytedance.bdlocation.monitor.LocationMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JsonUtil.safePutBoolean(jSONObject, "is_main_thread", z);
                JsonUtil.safePutBoolean(jSONObject, "has_reflect_method", z2);
                JsonUtil.safePutBoolean(jSONObject, "has_companion_obj", z3);
                JsonUtil.safePutBoolean(jSONObject, "reflect_aweme_success", z4);
                JsonUtil.safePutString(jSONObject, "result", str);
                JSONObject jSONObject2 = new JSONObject();
                JsonUtil.safePutLong(jSONObject2, "duration", j);
                JSONObject jSONObject3 = new JSONObject();
                JsonUtil.safePutString(jSONObject3, "passive_init_stack_trace", Log.getStackTraceString(runtimeException));
                Throwable th2 = th;
                if (th2 != null) {
                    JsonUtil.safePutString(jSONObject3, "err_stack_trace", Log.getStackTraceString(th2));
                }
                LocationMonitorUtil.monitorEvent("event_passive_init", jSONObject, jSONObject2, jSONObject3);
            }
        });
    }

    public static void doContinueLocation(String str, String str2, String str3, boolean z, int i, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_cn", z);
        JsonUtil.safePutInt(jSONObject, "locate_type", i);
        JsonUtil.safePutString(jSONObject, "sdk_version", str4);
        JsonUtil.safePutString(jSONObject, "location_name", str);
        JsonUtil.safePutString(jSONObject, "err_code", str2);
        JsonUtil.safePutString(jSONObject, "err_msg", str3);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutString(jSONObject2, "detail_err_msg", str5);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_continue", jSONObject, null, jSONObject2);
    }

    public static void requestLightLocationUpdateSuccess(long j, boolean z, boolean z2, long j2, long j3, boolean z3, long j4, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_cold_boot", z2);
        JsonUtil.safePutBoolean(jSONObject, "is_downgrade", z3);
        JsonUtil.safePutBoolean(jSONObject, "is_success", true);
        JsonUtil.safePutBoolean(jSONObject, "has_light_location_info", z);
        JsonUtil.safePutString(jSONObject, "light_location_type", str);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "cache_data_interval", j4);
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        JsonUtil.safePutLong(jSONObject2, "cold_boot_to_start_request", j2);
        JsonUtil.safePutLong(jSONObject2, "cold_boot_to_end_request", j3);
        LocationMonitorUtil.monitorEvent("bd_location_cold_boot_request_light_location_info", jSONObject, jSONObject2, null);
    }

    public static void doDesiredLocationDuration(String str, long j, String str2, String str3, String str4, boolean z, int i, String str5) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("locationmonitor location only duration is: ");
        sb.append(j);
        sb.append("ms");
        Logger.i(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "location_name", str);
        JsonUtil.safePutString(jSONObject, "err_code", str2);
        JsonUtil.safePutString(jSONObject, "err_msg", str3);
        JsonUtil.safePutBoolean(jSONObject, "is_cn", z);
        JsonUtil.safePutInt(jSONObject, "locate_type", i);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "total_duration", j);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtil.safePutString(jSONObject3, "detail_err_msg", str4);
        JsonUtil.safePutString(jSONObject3, "sdk_version", str5);
        LocationMonitorUtil.monitorEvent("bd_location_sdk_desired_location_duration", jSONObject, jSONObject2, jSONObject3);
    }

    public static void gpsCollectMonitor(long j, String str, boolean z, String str2, long j2, long j3, List<Double> list, List<Long> list2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "gps_provider", str);
        JsonUtil.safePutBoolean(jSONObject, "is_continuous_locate", z);
        if (z) {
            JsonUtil.safePutString(jSONObject, "gps_continuous_conf", str2);
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "gps_collect_duration", j);
        JsonUtil.safePutLong(jSONObject2, "gps_collect_duration_full", j2);
        JsonUtil.safePutLong(jSONObject2, "gps_collect_cnt", j3);
        if (list != null) {
            long j4 = 0;
            for (Double d : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gps_accuracy_step_");
                sb.append(j4);
                JsonUtil.safePutDouble(jSONObject2, StringBuilderCache.release(sb), d.doubleValue());
                j4++;
            }
        }
        if (list2 != null) {
            long j5 = 0;
            long jLongValue = 0;
            for (Long l : list2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("gps_collect_duration_step_");
                sb2.append(j5);
                JsonUtil.safePutLong(jSONObject2, StringBuilderCache.release(sb2), l.longValue());
                if (j5 == 0) {
                    jLongValue = l.longValue();
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("gps_collect_duration_append_");
                    sb3.append(j5);
                    JsonUtil.safePutLong(jSONObject2, StringBuilderCache.release(sb3), l.longValue() - jLongValue);
                }
                j5++;
            }
        }
        LocationMonitorUtil.monitorEvent("bd_gps_info_collect", jSONObject, jSONObject2, null);
    }

    public static void doLightLocation(long j, long j2, long j3, long j4, boolean z, String str, String str2, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutBoolean(jSONObject, "is_success", z);
        JsonUtil.safePutBoolean(jSONObject, "is_cold_boot", z2);
        JsonUtil.safePutString(jSONObject, "err_code", str);
        JsonUtil.safePutString(jSONObject, "err_msg", str2);
        JsonUtil.safePutBoolean(jSONObject, "execute_submit_notification", z3);
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            if (BDLocationConfig.getAppBootTime() != 0) {
                JsonUtil.safePutLong(jSONObject2, "start_location_duration", j);
            }
            JsonUtil.safePutLong(jSONObject2, "total_duration", j2);
            JsonUtil.safePutLong(jSONObject2, "get_cell_duration", j3);
            JsonUtil.safePutLong(jSONObject2, "submit_duration", j4);
        }
        JSONObject jSONObject3 = new JSONObject();
        JsonUtil.safePutLong(jSONObject3, "app_boot_time", BDLocationConfig.getAppBootTime());
        LocationMonitorUtil.monitorEvent("bd_location_light_location", jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorByteLocationStealGpsInfoAndSysLocation(int i, int i2, int i3, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, String str, long j5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutInt(jSONObject, "before_wait_count", i);
        JsonUtil.safePutInt(jSONObject, "after_wait_count", i2);
        JsonUtil.safePutInt(jSONObject, "downgrade_location", i3);
        JsonUtil.safePutLong(jSONObject, "max_wait_time", j2);
        JsonUtil.safePutBoolean(jSONObject, "steal_gps_success", z);
        JsonUtil.safePutBoolean(jSONObject, "steal_sys_loc_success", z2);
        JsonUtil.safePutBoolean(jSONObject, "has_option", z3);
        JsonUtil.safePutBoolean(jSONObject, "use_continuous_gps", z4);
        if (z4) {
            JsonUtil.safePutString(jSONObject, "gps_continuous_conf", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtil.safePutLong(jSONObject2, "real_wait_time", j4);
        JsonUtil.safePutLong(jSONObject2, "time_to_locate_start", j);
        JsonUtil.safePutLong(jSONObject2, "real_max_wait_time", j3);
        JsonUtil.safePutLong(jSONObject2, "gps_collect_cnt", j5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("location-trace-core monitorByteLocationStealGpsInfoAndSysLocation, category: ");
        sb.append(jSONObject);
        sb.append(", metric: ");
        sb.append(jSONObject2);
        Logger.i(StringBuilderCache.release(sb));
        LocationMonitorUtil.monitorEvent("steal_gps_info_and_sys_location", jSONObject, jSONObject2);
    }
}
