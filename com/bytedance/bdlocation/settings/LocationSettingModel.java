package com.bytedance.bdlocation.settings;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LocationSettingModel {
    public boolean asyncScanWifi;
    public int baseStationInfoType;
    public JSONObject beaconConfig;
    public String byteLocationLibraParam;
    public String byteLocationWhiteList;
    public boolean checkLocationBpea;
    public boolean coldBootABTest;
    public boolean collectLightInfo;
    public boolean enableBackgroundLocation;
    public boolean enableCheckConnectWifi;
    public boolean enableCheckWifiCache;
    public boolean enableCollectAMapLocationInBatterySavingMode;
    public boolean enableCollectBleInBatterySavingMode;
    public boolean enableCollectGPSLocationInBatterySavingMode;
    public boolean enableCollectNetworkLocationInBatterySavingMode;
    public boolean enableDestroyAMapContinuousClient;
    public boolean enableDestroyAMapSingleClient;
    public boolean enableGpsScan;
    public boolean enableInfoRequestOpt;
    public boolean enableLightLocation;
    public boolean enableLightLocationNewPolicy;
    public boolean enableLocationOptEncrypt;
    public boolean enableMonitor;
    public boolean enableNoLocReqCgi;
    public boolean enableTraceroute;
    public boolean enableUseCoarseLocation;
    public boolean independentThreadGetScanResults;
    public int monitorStrategy;
    public boolean needDowngradeLocationInOverseas;
    public boolean openWifiListMonitor;
    public long overseasGetLocationFailedCacheValidityTime;
    public boolean pollingUpload;
    public String redGeoNameIds;
    public boolean reportHar;
    public boolean reportLocationAtStart;
    public boolean scanBle;
    public long searchLocationCacheTime;
    public JSONObject shakeConfig;
    public boolean useGpsCheckRegion;
    public boolean useNewCacheStrategy;
    public boolean useNewReverseGeoLocationApi;
    public long wifiScanInterval;
    public boolean collectConfig = true;
    public boolean reportAtStart = true;
    public boolean amapGPSCollectAlwaysUseNewAMapClient = true;
    public String enableLocationOptBpeaList = "";
    public int locateType = 3;
    public int reportIntervalSeconds = 300;
    public int reportWifiMax = 30;
    public int reportBssMax = 10;
    public boolean reportGps = true;
    public boolean reportWifi = true;
    public boolean reportBss = true;
    public int reportHarRange = 64;
    public int uploadBleNum = 30;
    public long scanBleInterval = 1000;
    public int locationMode = 2;
    public int lightInfoInterval = 3;
    public int maxLightCount = 30;
    public long maxLightDuration = 5000;
    public int checkConnectWifiRssi = -60;
    public long checkWifiCacheDuration = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public boolean enableScanWifi = true;
    public boolean enableSysNetworkLoc = true;
    public long monitorStrategyInterval = PageSessionHandleDelay.DEFAULT;
    public List<String> monitorStrategyClassMember = new ArrayList();
    public List<String> monitorBusinessStartLocationClassMember = new ArrayList();
    public List<String> monitorBusinessStopLocationClassMember = new ArrayList();
    public long infoRequestKeyParamsMaxCacheTime = 86400000;
    public long maxWaitGPSTimeMillis = 0;
    public boolean preLocationCallback = false;
    public int collectGpsType = 0;
    public boolean sEnableRescanWifi = false;
    public int sRescanWifiCount = 60;
    public boolean useCacheCondition = false;
    public String disableCollectAMapLocationSource = "unknown_source";
    public String hotBootLocToken = "";
    public int hotBootCacheTime = -1;
    public int coldBootCollectGpsStrategy = 0;
    public boolean coldBootCollectGps = false;
    public boolean enableUploadLastLogId = true;
    public String networkSignatureMode = "";
    public long defaultGpsScanInterval = 0;
    public boolean enableCheckUploadCompliance = true;
    public boolean enableBackgroundUploadLocation = false;
    public boolean enableCheckLastLogId = true;
    public boolean enableDimLocationCheck = false;
    public boolean enableTailLocateOptimize = false;
    public float tailAccuracyThreshold = 100.0f;
    public long tailWifiTimeThreshold = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public String disableTailLocateOptimizeSource = "unknown_source";
    public boolean isUploadFreshBaseStation = false;
    public long freshBaseStationTimeout = 0;
    public boolean enableUploadLastLocationInfo = false;
    public boolean enableCollectContinuousGps = false;
    public long collectContinuousGpsInterval = 1000;
    public long collectContinuousGpsDuration = 5000;
    public String collectContinuousGpsLocTokenBlacklist = "";
    public boolean collectContinuousGpsDisableGnssUpload = false;
    public boolean collectContinuousGpsOnlyLast = true;

    public static LocationSettingModel toModel(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LocationSettingModel locationSettingModel = new LocationSettingModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("locationsdk_config_android");
            if (jSONObjectOptJSONObject != null) {
                locationSettingModel.collectConfig = jSONObjectOptJSONObject.optBoolean("collect_config", true);
                locationSettingModel.pollingUpload = jSONObjectOptJSONObject.optBoolean("polling_upload", false);
                locationSettingModel.independentThreadGetScanResults = jSONObjectOptJSONObject.optBoolean("independent_thread_get_scan_results", false);
                locationSettingModel.amapGPSCollectAlwaysUseNewAMapClient = jSONObjectOptJSONObject.optBoolean("amap_gps_collect_always_use_new_amap_client", true);
                locationSettingModel.enableLocationOptBpeaList = jSONObjectOptJSONObject.optString("enable_location_opt_bpea_list", "");
                locationSettingModel.enableLocationOptEncrypt = jSONObjectOptJSONObject.optBoolean("enable_location_opt_encrypt", false);
                locationSettingModel.locateType = jSONObjectOptJSONObject.optInt("locate_type", 3);
                locationSettingModel.reportIntervalSeconds = jSONObjectOptJSONObject.optInt("report_interval_seconds", 300);
                locationSettingModel.reportAtStart = jSONObjectOptJSONObject.optBoolean("report_at_start", true);
                locationSettingModel.reportLocationAtStart = jSONObjectOptJSONObject.optBoolean("report_location_at_start", false);
                locationSettingModel.reportGps = jSONObjectOptJSONObject.optBoolean("report_gps", true);
                locationSettingModel.reportWifi = jSONObjectOptJSONObject.optBoolean("report_wifi", true);
                locationSettingModel.reportBss = jSONObjectOptJSONObject.optBoolean("report_bss", true);
                locationSettingModel.reportHar = jSONObjectOptJSONObject.optBoolean("report_har", false);
                locationSettingModel.reportHarRange = jSONObjectOptJSONObject.optInt("report_har_range", 64);
                locationSettingModel.enableTraceroute = jSONObjectOptJSONObject.optBoolean("enable_traceroute", false);
                locationSettingModel.reportBssMax = jSONObjectOptJSONObject.optInt("report_bss_max", 10);
                locationSettingModel.reportWifiMax = jSONObjectOptJSONObject.optInt("report_wifi_max", 30);
                locationSettingModel.coldBootABTest = jSONObjectOptJSONObject.optBoolean("cold_boot_ab_test", false);
                locationSettingModel.uploadBleNum = jSONObjectOptJSONObject.optInt("upload_ble_num", 30);
                locationSettingModel.scanBleInterval = jSONObjectOptJSONObject.optLong("scan_ble_interval", 1000L);
                locationSettingModel.scanBle = jSONObjectOptJSONObject.optBoolean("scan_ble", false);
                locationSettingModel.checkLocationBpea = jSONObjectOptJSONObject.optBoolean("check_location_bpea", false);
                locationSettingModel.locationMode = jSONObjectOptJSONObject.optInt("location_mode", 2);
                locationSettingModel.openWifiListMonitor = jSONObjectOptJSONObject.optBoolean("open_wifi_list_monitor", false);
                locationSettingModel.useGpsCheckRegion = jSONObjectOptJSONObject.optBoolean("use_gps_check_region", false);
                locationSettingModel.overseasGetLocationFailedCacheValidityTime = jSONObjectOptJSONObject.optLong("overseas_get_location_failed_cache_validity_time", 28800000L);
                locationSettingModel.redGeoNameIds = jSONObjectOptJSONObject.optString("red_geo_name_ids", "1814991,1819730,1821275");
                locationSettingModel.needDowngradeLocationInOverseas = jSONObjectOptJSONObject.optBoolean("need_downgrade_location_in_overseas", false);
                locationSettingModel.useNewCacheStrategy = jSONObjectOptJSONObject.optBoolean("use_new_cache_strategy", false);
                locationSettingModel.enableLightLocation = jSONObjectOptJSONObject.optBoolean("allow_light_Location", false);
                locationSettingModel.collectLightInfo = jSONObjectOptJSONObject.optBoolean("collect_light_info", false);
                locationSettingModel.lightInfoInterval = jSONObjectOptJSONObject.optInt("light_info_interval", 3);
                locationSettingModel.maxLightCount = jSONObjectOptJSONObject.optInt("max_light_count", 30);
                locationSettingModel.maxLightDuration = jSONObjectOptJSONObject.optLong("max_light_duration", 5000L);
                locationSettingModel.enableGpsScan = jSONObjectOptJSONObject.optBoolean("enable_gps_scan", false);
                locationSettingModel.asyncScanWifi = jSONObjectOptJSONObject.optBoolean("async_scan_wifi", false);
                locationSettingModel.enableCheckConnectWifi = jSONObjectOptJSONObject.optBoolean("enable_check_connect_wifi", false);
                locationSettingModel.checkConnectWifiRssi = jSONObjectOptJSONObject.optInt("check_connect_wifi_rssi", -60);
                locationSettingModel.enableCheckWifiCache = jSONObjectOptJSONObject.optBoolean("enable_check_wifi_cache", false);
                locationSettingModel.checkWifiCacheDuration = jSONObjectOptJSONObject.optLong("check_wifi_cache_duration", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                locationSettingModel.enableScanWifi = jSONObjectOptJSONObject.optBoolean("enable_scan_wifi", true);
                locationSettingModel.useNewReverseGeoLocationApi = jSONObjectOptJSONObject.optBoolean("use_new_reverse_geolocation_api", false);
                locationSettingModel.enableNoLocReqCgi = jSONObjectOptJSONObject.optBoolean("enable_no_loc_reqcgi", false);
                locationSettingModel.enableSysNetworkLoc = jSONObjectOptJSONObject.optBoolean("enable_sys_network_loc", true);
                locationSettingModel.enableLightLocationNewPolicy = jSONObjectOptJSONObject.optBoolean("enable_light_location_new_policy", false);
                locationSettingModel.enableBackgroundLocation = jSONObjectOptJSONObject.optBoolean("enable_background_location", false);
                locationSettingModel.enableInfoRequestOpt = jSONObjectOptJSONObject.optBoolean("enable_info_request_opt", false);
                locationSettingModel.maxWaitGPSTimeMillis = jSONObjectOptJSONObject.optLong("max_wait_gps_time_millis", 0L);
                locationSettingModel.preLocationCallback = jSONObjectOptJSONObject.optBoolean("pre_location_callback", false);
                locationSettingModel.infoRequestKeyParamsMaxCacheTime = jSONObjectOptJSONObject.optLong("info_request_key_params_max_cache_time", 86400000L);
                locationSettingModel.byteLocationLibraParam = jSONObjectOptJSONObject.optString("byte_location_libra_param", "");
                locationSettingModel.searchLocationCacheTime = jSONObjectOptJSONObject.optLong("search_location_cache_time", -1L);
                locationSettingModel.byteLocationWhiteList = jSONObjectOptJSONObject.optString("byte_location_white_list", "");
                locationSettingModel.collectGpsType = jSONObjectOptJSONObject.optInt("collect_gps_type", 0);
                locationSettingModel.disableCollectAMapLocationSource = jSONObjectOptJSONObject.optString("disable_collect_amap_location_source", "unknown_source");
                locationSettingModel.wifiScanInterval = jSONObjectOptJSONObject.optLong("scan_wifi_interval", 0L);
                locationSettingModel.enableCollectGPSLocationInBatterySavingMode = jSONObjectOptJSONObject.optBoolean("enable_collect_gps_location_in_battery_saving_mode", false);
                locationSettingModel.enableCollectNetworkLocationInBatterySavingMode = jSONObjectOptJSONObject.optBoolean("enable_collect_network_location_in_battery_saving_mode", false);
                locationSettingModel.enableCollectAMapLocationInBatterySavingMode = jSONObjectOptJSONObject.optBoolean("enable_collect_amap_location_in_battery_saving_mode", false);
                locationSettingModel.enableCollectBleInBatterySavingMode = jSONObjectOptJSONObject.optBoolean("enable_collect_ble_in_battery_saving_mode", false);
                locationSettingModel.enableUploadLastLogId = jSONObjectOptJSONObject.optBoolean("enable_upload_last_log_id", true);
                locationSettingModel.enableDestroyAMapSingleClient = jSONObjectOptJSONObject.optBoolean("enable_destroy_amap_single_client", false);
                locationSettingModel.enableDestroyAMapContinuousClient = jSONObjectOptJSONObject.optBoolean("enable_destroy_amap_continuous_client", false);
                locationSettingModel.enableMonitor = jSONObjectOptJSONObject.optBoolean("enable_monitor", false);
                locationSettingModel.monitorStrategy = jSONObjectOptJSONObject.optInt("monitor_strategy", 0);
                locationSettingModel.monitorStrategyInterval = jSONObjectOptJSONObject.optLong("monitor_strategy_interval", PageSessionHandleDelay.DEFAULT);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("monitor_strategy_class_member");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            locationSettingModel.monitorStrategyClassMember.add(strOptString);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("monitor_business_start_location_class_member");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                        if (!TextUtils.isEmpty(strOptString2)) {
                            locationSettingModel.monitorBusinessStartLocationClassMember.add(strOptString2);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("monitor_business_stop_location_class_member");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        String strOptString3 = jSONArrayOptJSONArray3.optString(i3);
                        if (!TextUtils.isEmpty(strOptString3)) {
                            locationSettingModel.monitorBusinessStopLocationClassMember.add(strOptString3);
                        }
                    }
                }
                locationSettingModel.sEnableRescanWifi = jSONObjectOptJSONObject.optBoolean("enable_rescan_wifi", false);
                locationSettingModel.sRescanWifiCount = jSONObjectOptJSONObject.optInt("rescan_wifi_count", 60);
                locationSettingModel.useCacheCondition = jSONObjectOptJSONObject.optBoolean("use_cache_condition", false);
                locationSettingModel.hotBootLocToken = jSONObjectOptJSONObject.optString("hot_boot_loc_token", "");
                locationSettingModel.hotBootCacheTime = jSONObjectOptJSONObject.optInt("hot_boot_cache_time", -1);
                locationSettingModel.coldBootCollectGpsStrategy = jSONObjectOptJSONObject.optInt("cold_boot_collect_gps_strategy", 0);
                locationSettingModel.coldBootCollectGps = jSONObjectOptJSONObject.optBoolean("cold_boot_collect_gps", false);
                locationSettingModel.networkSignatureMode = jSONObjectOptJSONObject.optString("network_signature_mode", "");
                locationSettingModel.defaultGpsScanInterval = jSONObjectOptJSONObject.optLong("default_gps_scan_interval", 0L);
                locationSettingModel.enableCheckUploadCompliance = jSONObjectOptJSONObject.optBoolean("enable_check_upload_compliance", true);
                locationSettingModel.enableBackgroundUploadLocation = jSONObjectOptJSONObject.optBoolean("enable_background_upload_location", false);
                locationSettingModel.enableCheckLastLogId = jSONObjectOptJSONObject.optBoolean("enable_check_last_log_id", true);
                locationSettingModel.enableUseCoarseLocation = jSONObjectOptJSONObject.optBoolean("enable_use_coarse_location", false);
                locationSettingModel.enableCollectContinuousGps = jSONObjectOptJSONObject.optBoolean("collect_continuous_gps_enable", false);
                locationSettingModel.collectContinuousGpsInterval = jSONObjectOptJSONObject.optLong("collect_continuous_gps_interval", 1000L);
                locationSettingModel.collectContinuousGpsDuration = jSONObjectOptJSONObject.optLong("collect_continuous_gps_duration", 5000L);
                locationSettingModel.collectContinuousGpsDisableGnssUpload = jSONObjectOptJSONObject.optBoolean("collect_continuous_gps_disable_gnss_upload", false);
                locationSettingModel.collectContinuousGpsOnlyLast = jSONObjectOptJSONObject.optBoolean("collect_continuous_gps_only_last", true);
                locationSettingModel.collectContinuousGpsLocTokenBlacklist = jSONObjectOptJSONObject.optString("collect_continuous_gps_loc_token_blacklist");
                locationSettingModel.enableDimLocationCheck = jSONObjectOptJSONObject.optBoolean("enable_dim_location_check", false);
                locationSettingModel.enableTailLocateOptimize = jSONObjectOptJSONObject.optBoolean("enable_tail_locate_optimize", false);
                locationSettingModel.tailAccuracyThreshold = (float) jSONObjectOptJSONObject.optDouble("tail_accuracy_threshold", 100.0d);
                locationSettingModel.tailWifiTimeThreshold = jSONObjectOptJSONObject.optLong("tail_wifi_time_threshold", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                locationSettingModel.disableTailLocateOptimizeSource = jSONObjectOptJSONObject.optString("disable_tail_locate_optimize_source", "unknown_source");
                locationSettingModel.isUploadFreshBaseStation = jSONObjectOptJSONObject.optBoolean("upload_fresh_base_station", false);
                locationSettingModel.freshBaseStationTimeout = jSONObjectOptJSONObject.optLong("fresh_base_station_timeout", 0L);
                locationSettingModel.baseStationInfoType = jSONObjectOptJSONObject.optInt("base_station_info_type", 0);
                locationSettingModel.enableUploadLastLocationInfo = jSONObjectOptJSONObject.optBoolean("enable_upload_last_location_info", false);
            }
            locationSettingModel.shakeConfig = jSONObject.optJSONObject("locationsdk_shake_config_android");
            locationSettingModel.beaconConfig = jSONObject.optJSONObject("locationsdk_beacon_config_android");
            return locationSettingModel;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.set1.LocationSettingModel", "tmod", "org/json/JSONException", ProfileManager.VERSION);
            return locationSettingModel;
        }
    }
}
