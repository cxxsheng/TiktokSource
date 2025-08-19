package com.bytedance.bdlocation.network;

import O.O;
import android.content.Context;
import android.net.wifi.ScanResult;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.LogIdCacheEntity;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.entity.gis.EncryptedBDGisResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.InfoRequestQPSOptTraceLogger;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.network.model.BaseResp;
import com.bytedance.bdlocation.network.model.DeviceLocation;
import com.bytedance.bdlocation.network.model.DeviceStatus;
import com.bytedance.bdlocation.network.model.InfoRequestExtraLite;
import com.bytedance.bdlocation.network.model.LocationResult;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.model.ShakeUploadInfo;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.gps.BDGnssInfo;
import com.bytedance.bdlocation.scan.gps.BDGpsInfo;
import com.bytedance.bdlocation.scan.gps.BDScanLocationInfo;
import com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.store.ProcessScopedLocationCache;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class ServerApi {
    public static final AtomicInteger WAIT_GPS_INFO_THREAD_COUNT = new AtomicInteger(0);
    public static boolean sIsFirstUpload = true;

    public static boolean isDeviceStatusDiffEnoughToTriggerInfoRequest(int i) {
        return ((i & 512) == 0 && (i & 256) == 0 && (i & 1) == 0 && (i & 128) == 0) ? false : true;
    }

    public static boolean checkoutUploadRule() {
        if (BDLocationConfig.isRestrictedModeOn()) {
            Logger.i("The collection of data is allowed restricted mode off!");
            return false;
        }
        if (LocationUtil.checkBackground()) {
            Logger.i("The collection of data is allowed enter foreground!");
            return false;
        }
        if (!BDLocationConfig.isPrivacyConfirmed()) {
            Logger.i("The collection of data is allowed after user confirmed the privacy!");
            return false;
        }
        return true;
    }

    public static InfoRequestKeyParams readLastInfoRequestKeyParams() {
        String string = ProcessScopedLocationCache.LAST_INFO_REQUEST_KEY_PARAMS_JSON_STR.getString(BDLocationConfig.getContext(), "");
        Logger.i("readLastInfoRequestKeyParams, lastInfoRequestKeyParamsJsonStr: " + string);
        try {
            return (InfoRequestKeyParams) JsonUtil.sGson.fromJson(string, InfoRequestKeyParams.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.n.ServerApi", "readLastInfoRequestKeyParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.e("readLastInfoRequestDeviceStatus failed: " + th, th);
            return null;
        }
    }

    public static String packFingerprint(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        return packFingerprint(jsonObject.toString());
    }

    public static LocationResp analysisLocationResult(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.i("analysisLocationResult networkResponse is null");
            return null;
        }
        try {
            return (LocationResp) JsonUtil.sGson.fromJson(str, LocationResp.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "analysisLocationResult", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("analysisLocationResult exception:", e.toString()));
            return null;
        }
    }

    public static String getLogId(SsResponse<String> ssResponse) {
        if (ssResponse != null && ssResponse.raw() != null) {
            Header firstHeader = ssResponse.raw().getFirstHeader("X-Tt-Logid");
            if (firstHeader == null) {
                Logger.i("getLogId firstHeader error");
                return "";
            }
            return firstHeader.getValue();
        }
        Logger.i("getLogId ssResponse error");
        return "";
    }

    public static String packFingerprint(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes("utf-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes[i] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "packFingerprint", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("packFingerprint exception:", e.toString()));
            return null;
        }
    }

    public static String unpackFingerprint(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                byte[] bArrDecode = Base64.decode(str, 2);
                int length = bArrDecode.length;
                for (int i = 0; i < length; i++) {
                    bArrDecode[i] = (byte) (bArrDecode[i] ^ (-99));
                }
                return new String(bArrDecode);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "unpackFingerprint", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static JSONObject parseLocationJsonFromScanResults(List<ScanResult> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONObject.put("wifi_info_list", jSONArray);
        for (ScanResult scanResult : list) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("frequency", scanResult.frequency);
            jSONObject2.put("is_current", 0);
            jSONObject2.put("rssi", scanResult.level);
            jSONObject2.put("Timestamp", scanResult.timestamp);
            jSONObject2.put("wifi_mac", WifiUtil.getScanResultBSSIDByReflect(scanResult));
            jSONObject2.put("wifi_name", WifiUtil.getScanResultSSIDByReflect(scanResult));
            jSONArray.put(jSONObject2);
        }
        return jSONObject;
    }

    public static String wrapSubmitExtra(String str) {
        JSONObject jSONObject;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.n.ServerApi", "wrapSubmitExtra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.e("wrong JSON format, extra: " + str);
            jSONObject = new JSONObject();
        }
        JSONObject submitExtra = BDLocationConfig.getSubmitExtra();
        try {
            jSONObject.put("bdlocation_submit_extra", submitExtra);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdl.n.ServerApi", "wrapSubmitExtra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            Logger.e("extra put submitExtra failed, submitExtra: " + submitExtra);
            return str;
        }
    }

    public static LocationResult getIPResult(int i) {
        if (!checkoutUploadRule()) {
            Logger.i("The collection of data is allowed checkoutUploadRule!");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dwinfo", packFingerprint(new JsonObject()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            JSONObject jSONObject = new JSONObject(NetworkRequestManager.post("/location/geocode/", linkedHashMap, linkedHashMap2, i));
            int iOptInt = jSONObject.optInt("err_no");
            LocationMonitor.doGeocode(SystemClock.elapsedRealtime() - jElapsedRealtime, iOptInt, jSONObject.optString("err_msg"));
            if (iOptInt == 0) {
                return (LocationResult) JsonUtil.sGson.fromJson(unpackFingerprint(JSONObjectProtectorUtils.getString(jSONObject, "data")), LocationResult.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "getIPResult", "java/lang/Exception", ProfileManager.VERSION);
            LocationMonitor.doGeocode(SystemClock.elapsedRealtime() - jElapsedRealtime, -2, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public static LocationResp uploadGpsAndBleInfos(LocationUploadExtra locationUploadExtra) {
        if (!LocationUtil.enableUseLocation(true)) {
            if (BDLocationConfig.enableCheckUploadCompliance()) {
                Logger.i("uploadGpsAndBleInfos locinfo is not allow");
                return null;
            }
            if (locationUploadExtra != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(locationUploadExtra.getUploadSource());
                sb.append("_background_upload");
                locationUploadExtra.setUploadSource(StringBuilderCache.release(sb));
            }
            Logger.i("uploadGpsAndBleInfos background upload");
        }
        JsonObject gpsAndBleUploadBody = getGpsAndBleUploadBody(locationUploadExtra);
        if (gpsAndBleUploadBody == null) {
            Logger.i("uploadGpsAndBleInfos locinfo is null");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strPackFingerprint = packFingerprint(gpsAndBleUploadBody);
        if (TextUtils.isEmpty(strPackFingerprint)) {
            Logger.i("uploadGpsAndBleInfos body is empty");
            return null;
        }
        linkedHashMap.put("locinfo", strPackFingerprint);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        SsResponse<String> ssResponseSubmitPost = NetworkRequestManager.submitPost("/location/submit-v2/", linkedHashMap, linkedHashMap2, locationUploadExtra.getTriggerType(), "upload_gps_ble");
        if (ssResponseSubmitPost == null) {
            return null;
        }
        LocationResp locationRespAnalysisLocationResult = analysisLocationResult(ssResponseSubmitPost.body());
        Logger.i("uploadGpsAndBleInfos success");
        return locationRespAnalysisLocationResult;
    }

    public static JsonObject getGpsAndBleUploadBody(LocationUploadExtra locationUploadExtra) {
        BDGnssInfo bDGnssInfoFindNearbyGnssInfo;
        BDGpsInfo bDGpsInfo = null;
        if (locationUploadExtra == null) {
            Logger.i("getGpsAndBleUploadBody extra is null");
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("upload_source", locationUploadExtra.getUploadSource());
        jsonObject.addProperty("locate_id", locationUploadExtra.getLocateId());
        if (locationUploadExtra.locationOption != null && locationUploadExtra.locationOption.startLocationTimestampInMillis > 0) {
            jsonObject.addProperty("start_timestamp_ms", Long.valueOf(locationUploadExtra.locationOption.startLocationTimestampInMillis));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("location-trace-core getGpsAndBleUploadBody: add start_timestamp_ms property: ");
            sb.append(locationUploadExtra.locationOption.startLocationTimestampInMillis);
            Logger.i(StringBuilderCache.release(sb));
        }
        String gpsAndBleMark = locationUploadExtra.getGpsAndBleMark();
        jsonObject.addProperty("upload_sensors", gpsAndBleMark);
        LogIdCacheEntity logIdCache = locationUploadExtra.getLogIdCache();
        if (!BDLocationConfig.enableUploadLastLogId() || (logIdCache != null && !TextUtils.isEmpty(logIdCache.logId))) {
            if (BDLocationConfig.enableUploadLastLogId()) {
                jsonObject.addProperty("last_log_id", logIdCache.logId);
            }
            if (BDLocationConfig.enableScanBle() && !TextUtils.isEmpty(gpsAndBleMark) && ("ble".equals(gpsAndBleMark) || "ble_gps".equals(gpsAndBleMark))) {
                jsonObject.add("bluetooth_list", JsonUtil.safeToJsonTree(locationUploadExtra.getBleList()));
            }
            if (BDLocationConfig.isEnableGpsScan() && !TextUtils.isEmpty(gpsAndBleMark) && ("gps".equals(gpsAndBleMark) || "ble_gps".equals(gpsAndBleMark))) {
                jsonObject.add("upload_gps", JsonUtil.safeToJsonTree(locationUploadExtra.getGpsInfo(BDScanLocationInfo.TakeStrategy.firstResult)));
                if (locationUploadExtra.isContinuousGpsInfo()) {
                    if (BDLocationConfig.isCollectContinuousGpsOnlyLast()) {
                        List<BDGpsInfo> gpsInfoList = locationUploadExtra.getGpsInfoList();
                        ArrayList arrayList = new ArrayList();
                        if (!gpsInfoList.isEmpty()) {
                            bDGpsInfo = gpsInfoList.get(gpsInfoList.size() - 1);
                            arrayList.add(bDGpsInfo);
                        }
                        jsonObject.add("upload_gps_list", JsonUtil.safeToJsonTree(arrayList));
                        if (!BDLocationConfig.isCollectContinuousGpsDisableGnssUpload()) {
                            ArrayList arrayList2 = new ArrayList();
                            if (bDGpsInfo != null && (bDGnssInfoFindNearbyGnssInfo = locationUploadExtra.findNearbyGnssInfo(bDGpsInfo)) != null) {
                                arrayList2.add(bDGnssInfoFindNearbyGnssInfo);
                            }
                            jsonObject.add("upload_gnss_list", JsonUtil.safeToJsonTree(arrayList2));
                        }
                    } else {
                        jsonObject.add("upload_gps_list", JsonUtil.safeToJsonTree(locationUploadExtra.getGpsInfoList()));
                        if (!BDLocationConfig.isCollectContinuousGpsDisableGnssUpload()) {
                            jsonObject.add("upload_gnss_list", JsonUtil.safeToJsonTree(locationUploadExtra.getGnssInfoList()));
                        }
                    }
                }
                DeviceLocation deviceLocation = new DeviceLocation();
                deviceLocation.sysLocation = locationUploadExtra.getSysLocation();
                deviceLocation.aMapLocation = locationUploadExtra.getAMapLocation();
                jsonObject.add("location", JsonUtil.safeToJsonTree(deviceLocation));
            }
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("byte_location_group", BDLocationConfig.getByteLocationLibraParam());
        jsonObject.add("ab_config", jsonObject2);
        jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        return jsonObject;
    }

    public static void cacheLogId(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            Logger.i("cacheLogId setUploadLogEntity error");
            return;
        }
        LogIdCacheEntity logIdCacheEntity = BDLocationConfig.getLogIdCacheEntity();
        if (logIdCacheEntity != null) {
            if (j != logIdCacheEntity.timestamp) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cacheLogId check time error startLocationTime:");
                sb.append(j);
                sb.append("--entityTIme:");
                sb.append(logIdCacheEntity.timestamp);
                Logger.i(StringBuilderCache.release(sb));
                return;
            }
        } else {
            logIdCacheEntity = new LogIdCacheEntity();
            logIdCacheEntity.timestamp = j;
        }
        logIdCacheEntity.logId = str;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheLogId logId:");
        sb2.append(str);
        sb2.append("--startLocationTime：");
        sb2.append(j);
        Logger.i(StringBuilderCache.release(sb2));
        BDLocationConfig.setLogIdCacheEntity(logIdCacheEntity);
        Logger.i("cacheLogId setUploadLogEntity success");
    }

    public static final class InfoRequestKeyParams {

        @SerializedName("device_status")
        public final DeviceStatus deviceStatus;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public final InfoRequestExtraLite extra;

        @SerializedName("timestamp")
        public final long timestamp;

        public InfoRequestKeyParams(long j, DeviceStatus deviceStatus, InfoRequestExtraLite infoRequestExtraLite) {
            this.timestamp = j;
            this.deviceStatus = deviceStatus;
            this.extra = infoRequestExtraLite;
        }
    }

    public static LocationResp uploadRescanWifiInfoMustInNetworkIOThreadPool(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) throws JSONException {
        JsonObject submitUploadBody = getSubmitUploadBody(deviceLocation, deviceStatus, locationUploadExtra, true);
        submitUploadBody.addProperty("upload_source", locationUploadExtra.getUploadSource());
        submitUploadBody.addProperty("upload_sensors", "wifi");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locinfo", packFingerprint(submitUploadBody));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        NetworkRequestManager.submitPost("/location/submit-v2/", linkedHashMap, linkedHashMap2, locationUploadExtra.getTriggerType(), "rescan_wifi");
        return null;
    }

    public static JsonObject getLightUploadBody(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) {
        JsonObject jsonObject = new JsonObject();
        if (locationUploadExtra != null) {
            jsonObject.addProperty("upload_source", locationUploadExtra.getUploadSource());
            jsonObject.addProperty("upload_sensors", "light_sensor");
        }
        jsonObject.add("location", JsonUtil.safeToJsonTree(deviceLocation));
        jsonObject.add("status", JsonUtil.safeToJsonTree(deviceStatus));
        jsonObject.addProperty("language", LocationUtil.getLanguage());
        jsonObject.addProperty("world_view", BDLocationConfig.getWorldView());
        jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        return jsonObject;
    }

    public static boolean shouldSendInfoRequestBasedOnExtraDiff(InfoRequestExtraLite infoRequestExtraLite, InfoRequestExtraLite infoRequestExtraLite2, InfoRequestQPSOptTraceLogger infoRequestQPSOptTraceLogger) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldSendInfoRequestBasedOnExtraDiff: lastExtra: ");
        sb.append(infoRequestExtraLite);
        sb.append(", currentExtra: ");
        sb.append(infoRequestExtraLite2);
        Logger.i(StringBuilderCache.release(sb));
        if (infoRequestExtraLite == null) {
            if (infoRequestExtraLite2 == null) {
                infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "no_diff");
                return false;
            }
            if (infoRequestExtraLite == null) {
                infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "no_last_extra");
                return true;
            }
        }
        if (infoRequestExtraLite2 == null) {
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "device_status_no_diff_no_new_extra");
            return false;
        }
        if (infoRequestExtraLite.scenePermissionEnable == infoRequestExtraLite2.scenePermissionEnable && Objects.equals(infoRequestExtraLite.scenes, infoRequestExtraLite2.scenes)) {
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "no_diff");
            return false;
        }
        infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "scene_changed");
        return true;
    }

    public static LocationResp uploadLightLocation(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) {
        JsonObject lightUploadBody = getLightUploadBody(deviceLocation, deviceStatus, locationUploadExtra);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locinfo", packFingerprint(lightUploadBody));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SsResponse<String> ssResponseSubmitPost = NetworkRequestManager.submitPost("/location/submit-v2/", linkedHashMap, linkedHashMap2, locationUploadExtra.getTriggerType(), "light_location");
        locationUploadExtra.setLightSubmitDuration(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end network duration is ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Logger.i("ServerApi", StringBuilderCache.release(sb));
        if (ssResponseSubmitPost != null) {
            return analysisLocationResult(ssResponseSubmitPost.body());
        }
        return null;
    }

    public static LocationResp uploadLocationInfoMustInNetworkIOThreadPool(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) {
        if (!checkoutUploadRule()) {
            if (BDLocationConfig.enableCheckUploadCompliance()) {
                Logger.i("The collection of data is allowed checkoutUploadRule!");
                return null;
            }
            if (!BDLocationConfig.enableBackgroundUploadLocation()) {
                Logger.i("The current app is in the background, and the upload is not allowed!");
                return null;
            }
            if (locationUploadExtra != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(locationUploadExtra.getUploadSource());
                sb.append("_background_upload");
                locationUploadExtra.setUploadSource(StringBuilderCache.release(sb));
            }
            Logger.i("The current app is in the background, and the upload is allowed!");
        }
        return getLocationInfoMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra);
    }

    public static boolean uploadShakeInfo(ShakeUploadInfo shakeUploadInfo, boolean z, int i) {
        String str;
        if (!checkoutUploadRule()) {
            Logger.i("The collection of data is allowed checkoutUploadRule!");
            return false;
        }
        String json = GsonProtectorUtils.toJson(JsonUtil.sGson, shakeUploadInfo);
        Logger.i("start submit uploadShakeInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("userloc", packFingerprint(json));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        Logger.d("ServerApi uploadShakeInfo");
        if (z) {
            str = "/location/refresh-nearby-user-info/";
        } else {
            str = "/location/submit-nearby-user-info/";
        }
        return shakeSubmitResult(NetworkRequestManager.post(str, linkedHashMap, linkedHashMap2, i), "upload location info success", "upload location info failed", SystemClock.elapsedRealtime(), z);
    }

    public static boolean canSkipInfoRequest(DeviceStatus deviceStatus, InfoRequestExtraLite infoRequestExtraLite, InfoRequestQPSOptTraceLogger infoRequestQPSOptTraceLogger) {
        boolean z;
        boolean z2;
        if (!BDLocationConfig.enableInfoRequestOpt()) {
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "settings_not_enable");
            Logger.i("canSkipInfoRequest: false, info request opt not enabled.");
            return false;
        }
        String strAllowUseLocation = LocationUtil.allowUseLocation(true, true, false);
        if (!TextUtils.equals(ProfileManager.VERSION, strAllowUseLocation)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canSkipInfoRequest: Location permission is not granted, continue to send info request. authorizationStatus: ");
            sb.append(strAllowUseLocation);
            Logger.i(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no_location_permission_");
            sb2.append(strAllowUseLocation);
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb2));
            return false;
        }
        InfoRequestKeyParams lastInfoRequestKeyParams = readLastInfoRequestKeyParams();
        if (lastInfoRequestKeyParams == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("canSkipInfoRequest: lastInfoRequestKeyParams == null, currentInfoRequestExtraLite: ");
            sb3.append(infoRequestExtraLite);
            Logger.i(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("lastInfoRequestKeyParams == null: true, currentDeviceStatus == null: ");
            if (deviceStatus == null) {
                z = true;
            } else {
                z = false;
            }
            sb4.append(z);
            sb4.append(", currentInfoRequestExtraLite == null: ");
            if (infoRequestExtraLite == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb4.append(z2);
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb4));
            if (deviceStatus != null || infoRequestExtraLite != null) {
                return false;
            }
            return true;
        }
        if (System.currentTimeMillis() - lastInfoRequestKeyParams.timestamp > BDLocationConfig.getInfoRequestKeyParamsMaxCacheTime()) {
            Logger.i("canSkipInfoRequest: reach info request key params max cache time.");
            infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "timeout");
            return false;
        }
        DeviceStatus deviceStatus2 = lastInfoRequestKeyParams.deviceStatus;
        if (deviceStatus2 == null) {
            if (deviceStatus != null) {
                Logger.i("canSkipInfoRequest: lastInfoRequestDeviceStatus == null && currentDeviceStatus != null");
                infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, "lastInfoRequestDeviceStatus == null && currentDeviceStatus != null");
                return false;
            }
        } else {
            int iDiffWith = deviceStatus2.diffWith(deviceStatus);
            if (isDeviceStatusDiffEnoughToTriggerInfoRequest(iDiffWith)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("canSkipInfoRequest: diffResult: ");
                sb5.append(iDiffWith);
                sb5.append(" enough to trigger info request.");
                Logger.i(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("device status diff result: ");
                sb6.append(iDiffWith);
                infoRequestQPSOptTraceLogger.putCategoryData(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb6));
                return false;
            }
        }
        Logger.i("canSkipInfoRequest: no device status diff, continue to compare scenes permissions");
        return !shouldSendInfoRequestBasedOnExtraDiff(lastInfoRequestKeyParams.extra, infoRequestExtraLite, infoRequestQPSOptTraceLogger);
    }

    public static LocationResp getLocationInfoMustInNetworkIOThreadPool(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) throws JSONException {
        String strRelease;
        LocationTraceLogger locationTraceLogger = locationUploadExtra.getLocationTraceLogger();
        LocationMonitor.locationTraceLogBegin(locationTraceLogger, "submit_v2_duration");
        JsonObject submitUploadBody = getSubmitUploadBody(deviceLocation, deviceStatus, locationUploadExtra, true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locinfo", packFingerprint(submitUploadBody));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (sIsFirstUpload) {
            LocationMonitor.doFirstSubmitDuration(jElapsedRealtime - BDLocationConfig.getInitStartTime());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locationmonitor first submit duration is: ");
            sb.append(jElapsedRealtime - BDLocationConfig.getInitStartTime());
            sb.append("ms");
            Logger.i(StringBuilderCache.release(sb));
            sIsFirstUpload = false;
        }
        boolean zIsBackground = LocationUtil.isBackground();
        SsResponse<String> ssResponseSubmitPost = NetworkRequestManager.submitPost("/location/submit-v2/", linkedHashMap, linkedHashMap2, locationUploadExtra.getTriggerType(), "full_location");
        LocationMonitor.uploadAuthStatus("submit", PermissionManager.checkLocationPermissions(BDLocationConfig.getContext(), true), LocationUtil.getLocationMode(BDLocationConfig.getContext()), PermissionManager.checkBluetoothScanPermission(BDLocationConfig.getContext()), LocationUtil.getbluetoothSwitch() ? 1 : 0, false);
        if (ssResponseSubmitPost != null) {
            String logId = getLogId(ssResponseSubmitPost);
            cacheLogId(logId, locationUploadExtra.getStartLocationTime());
            if (!BDLocationConfig.enableCheckLastLogId()) {
                LogIdCacheEntity logIdCache = locationUploadExtra.getLogIdCache();
                if (logIdCache != null) {
                    logIdCache.logId = logId;
                    logIdCache.timestamp = locationUploadExtra.getStartLocationTime();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getLocationInfo ");
                if (logIdCache == null) {
                    strRelease = "logIdCacheEntity = null";
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("logIdCacheEntity.logId: ");
                    sb3.append(logIdCache.logId);
                    sb3.append(", logIdCacheEntity.timestamp: ");
                    sb3.append(logIdCache.timestamp);
                    strRelease = StringBuilderCache.release(sb3);
                }
                sb2.append(strRelease);
                Logger.i(StringBuilderCache.release(sb2));
            }
            LocationResp locationRespAnalysisLocationResult = analysisLocationResult(ssResponseSubmitPost.body());
            if (locationRespAnalysisLocationResult != null) {
                locationRespAnalysisLocationResult.submitLogId = logId;
                LocationMonitor.doSubmit(SystemClock.elapsedRealtime() - jElapsedRealtime, locationRespAnalysisLocationResult.resultCode, locationRespAnalysisLocationResult.resultMsg, zIsBackground);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("locationmonitor submit total duration is: ");
                sb4.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb4.append("ms");
                Logger.i(StringBuilderCache.release(sb4));
            } else {
                LocationMonitor.doSubmit(SystemClock.elapsedRealtime() - jElapsedRealtime, -2, "result is null", zIsBackground);
            }
            LocationMonitor.locationTraceLogEnd(locationTraceLogger, "submit_v2_duration");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("end network duration is ");
            sb5.append(System.currentTimeMillis() - jElapsedRealtime);
            Logger.i("ServerApi", StringBuilderCache.release(sb5));
            ScanWifiStrategy.INSTANCE.checkScanWifiStrategy(locationRespAnalysisLocationResult, deviceLocation, deviceStatus, locationUploadExtra);
            return locationRespAnalysisLocationResult;
        }
        LocationMonitor.locationTraceLogEnd(locationTraceLogger, "submit_v2_duration");
        return null;
    }

    public static LocationResp uploadMccAndSystemRegionInfo(Context context, String str, int i) throws JSONException {
        InfoRequestExtraLite infoRequestExtraLite;
        if (!checkoutUploadRule()) {
            Logger.i("The collection of data is allowed checkoutUploadRule!");
            return null;
        }
        String deviceInfoExtra = BDLocationConfig.getDeviceInfoExtra();
        try {
            infoRequestExtraLite = (InfoRequestExtraLite) JsonUtil.sGson.fromJson(deviceInfoExtra, InfoRequestExtraLite.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.n.ServerApi", "uploadMccAndSystemRegionInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse InfoRequestExtraStr to InfoRequestExtra.class failed, ");
            sb.append(th);
            Logger.e(StringBuilderCache.release(sb), th);
            infoRequestExtraLite = null;
        }
        DeviceStatus deviceStatus = LocationUtil.getDeviceStatus(context, null);
        JsonElement jsonElementSafeToJsonTree = JsonUtil.safeToJsonTree(deviceStatus);
        InfoRequestQPSOptTraceLogger infoRequestQPSOptTraceLogger = new InfoRequestQPSOptTraceLogger();
        infoRequestQPSOptTraceLogger.begin("skip_check_duration");
        boolean zCanSkipInfoRequest = canSkipInfoRequest(deviceStatus, infoRequestExtraLite, infoRequestQPSOptTraceLogger);
        infoRequestQPSOptTraceLogger.end("skip_check_duration");
        if (zCanSkipInfoRequest) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skip info request, currentDeviceStatus: ");
            sb2.append(jsonElementSafeToJsonTree);
            sb2.append(", currentDeviceInfoExtra: ");
            sb2.append(deviceInfoExtra);
            Logger.i(StringBuilderCache.release(sb2));
            infoRequestQPSOptTraceLogger.putCategoryData("is_skip", Boolean.TRUE);
            infoRequestQPSOptTraceLogger.monitorInfoRequestQPSOptEvent();
            LocationMonitor.uploadAuthStatus("info", PermissionManager.checkLocationPermissions(context, true), LocationUtil.getLocationMode(context), PermissionManager.checkBluetoothScanPermission(context), LocationUtil.getbluetoothSwitch() ? 1 : 0, true);
            return null;
        }
        infoRequestQPSOptTraceLogger.putCategoryData("is_skip", Boolean.FALSE);
        Logger.i("cannot skip info request, continue to send request.");
        JsonObject jsonObject = new JsonObject();
        if (str != null) {
            jsonObject.addProperty("upload_source", str);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("uploadMccAndSystemRegionInfo upload_source:");
            sb3.append(str);
            Logger.i(StringBuilderCache.release(sb3));
        }
        jsonObject.add("region_info", JsonUtil.safeToJsonTree(LocationUtil.getRegionInfo(context)));
        jsonObject.add("status", jsonElementSafeToJsonTree);
        jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        jsonObject.addProperty("is_vpn", Boolean.valueOf(LocationUtil.checkVPN()));
        jsonObject.addProperty("is_proxy", Boolean.valueOf(LocationUtil.isProxy()));
        jsonObject.addProperty(MiPushMessage.KEY_EXTRA, deviceInfoExtra);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("submit device:");
        sb4.append(GsonProtectorUtils.toJson(JsonUtil.sGson, (JsonElement) jsonObject));
        Logger.i(StringBuilderCache.release(sb4));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locinfo", packFingerprint(jsonObject));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
        boolean zIsBackground = LocationUtil.isBackground();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strPost = NetworkRequestManager.post("/location/info/", linkedHashMap, linkedHashMap2, i);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("info result:");
        sb5.append(strPost);
        Logger.i(StringBuilderCache.release(sb5));
        LocationMonitor.uploadAuthStatus("info", PermissionManager.checkLocationPermissions(context, true), LocationUtil.getLocationMode(context), PermissionManager.checkBluetoothScanPermission(context), LocationUtil.getbluetoothSwitch() ? 1 : 0, false);
        LocationResp locationRespAnalysisLocationResult = analysisLocationResult(strPost);
        if (locationRespAnalysisLocationResult != null) {
            LocationMonitor.uploadBaseInfo(str, SystemClock.elapsedRealtime() - jElapsedRealtime, locationRespAnalysisLocationResult.resultCode, locationRespAnalysisLocationResult.resultMsg, zIsBackground);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("locationmonitor info total duration is: ");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb6.append("ms");
            Logger.i(StringBuilderCache.release(sb6));
            if (BDLocationConfig.isRestrictedModeOn()) {
                LocationMonitor.uploadRestrictedInfo(SystemClock.elapsedRealtime() - jElapsedRealtime, locationRespAnalysisLocationResult.resultCode, locationRespAnalysisLocationResult.resultMsg);
            }
        } else {
            LocationMonitor.uploadBaseInfo(str, SystemClock.elapsedRealtime() - jElapsedRealtime, -2, "result is null", zIsBackground);
        }
        infoRequestQPSOptTraceLogger.begin("cache_duration");
        recordLastSuccessInfoRequestParamsIfNeed(locationRespAnalysisLocationResult, deviceStatus, infoRequestExtraLite, infoRequestQPSOptTraceLogger);
        infoRequestQPSOptTraceLogger.end("cache_duration");
        infoRequestQPSOptTraceLogger.monitorInfoRequestQPSOptEvent();
        return locationRespAnalysisLocationResult;
    }

    public static BdGisResult getGisResultOld(double d, double d2, int i, int i2) {
        if (!checkoutUploadRule()) {
            Logger.i("The collection of data is allowed checkoutUploadRule!");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("longitude", String.valueOf(d2));
        linkedHashMap.put("latitude", String.valueOf(d));
        Locale locale = BDLocationConfig.getLocale();
        if (locale == null) {
            locale = Locale.getDefault();
        }
        linkedHashMap.put("language", LocationUtil.languageTag(locale));
        String worldView = BDLocationConfig.getWorldView();
        if (!TextUtils.isEmpty(worldView)) {
            linkedHashMap.put("worldview", worldView);
        }
        linkedHashMap.put("extension", String.valueOf(i2));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            BdGisResult bdGisResult = (BdGisResult) JsonUtil.sGson.fromJson(NetworkRequestManager.get("/location/gis/reverse_geolocation", linkedHashMap, i), BdGisResult.class);
            if (bdGisResult != null && bdGisResult.baseResp != null) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                BaseResp baseResp = bdGisResult.baseResp;
                LocationMonitor.doGis(jElapsedRealtime2, baseResp.statusCode, baseResp.statusMessage, 0);
            }
            return bdGisResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "getGisResultOld", "java/lang/Exception", ProfileManager.VERSION);
            LocationMonitor.doGis(SystemClock.elapsedRealtime() - jElapsedRealtime, -1, e.getMessage(), 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGisResult Exception:");
            sb.append(e.toString());
            Logger.i(StringBuilderCache.release(sb));
            return null;
        }
    }

    public static void recordLastSuccessInfoRequestParamsIfNeed(LocationResp locationResp, DeviceStatus deviceStatus, InfoRequestExtraLite infoRequestExtraLite, InfoRequestQPSOptTraceLogger infoRequestQPSOptTraceLogger) {
        if (!BDLocationConfig.enableInfoRequestOpt()) {
            Logger.i("recordLastSuccessInfoRequestParamsIfNeed: info request opt not enabled.");
            infoRequestQPSOptTraceLogger.putCategoryData("cache_failed_reason", "settings_not_enable");
            infoRequestQPSOptTraceLogger.putCategoryData("is_cache_success", Boolean.FALSE);
            return;
        }
        if (locationResp.resultCode != 0) {
            Logger.i("recordLastSuccessInfoRequestParamsIfNeed: info request failed, skip record.");
            infoRequestQPSOptTraceLogger.putCategoryData("cache_failed_reason", "resultCode != 0");
            infoRequestQPSOptTraceLogger.putCategoryData("is_cache_success", Boolean.FALSE);
            return;
        }
        try {
            String json = JsonUtil.sGson.toJson(new InfoRequestKeyParams(System.currentTimeMillis(), deviceStatus, infoRequestExtraLite));
            ProcessScopedLocationCache.LAST_INFO_REQUEST_KEY_PARAMS_JSON_STR.applyString(BDLocationConfig.getContext(), json);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordLastSuccessInfoRequestParamsIfNeed: ");
            sb.append(json);
            Logger.i(StringBuilderCache.release(sb));
            infoRequestQPSOptTraceLogger.putCategoryData("is_cache_success", Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.n.ServerApi", "recordLastSuccessInfoRequestParamsIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recordLastSuccessInfoRequestParamsIfNeed failed, ");
            sb2.append(th);
            Logger.e(StringBuilderCache.release(sb2), th);
            infoRequestQPSOptTraceLogger.putLogExtra(PushMessageHelper.ERROR_MESSAGE, th.getMessage());
            infoRequestQPSOptTraceLogger.putCategoryData("is_cache_success", Boolean.FALSE);
        }
    }

    public static BdGisResult getGisResult(double d, double d2, int i, int i2) {
        if (!checkoutUploadRule()) {
            Logger.i("The collection of data is allowed checkoutUploadRule!");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("longitude", Double.valueOf(d2));
        linkedHashMap.put("latitude", Double.valueOf(d));
        Locale locale = BDLocationConfig.getLocale();
        if (locale == null) {
            locale = Locale.getDefault();
        }
        linkedHashMap.put("language", LocationUtil.languageTag(locale));
        String worldView = BDLocationConfig.getWorldView();
        if (!TextUtils.isEmpty(worldView)) {
            linkedHashMap.put("worldview", worldView);
        }
        linkedHashMap.put("extension", Integer.valueOf(i2));
        String strPackFingerprint = packFingerprint(GsonProtectorUtils.toJson(JsonUtil.sGson, linkedHashMap));
        HashMap map = new HashMap();
        map.put("resolve_gps", strPackFingerprint);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            EncryptedBDGisResult encryptedBDGisResult = (EncryptedBDGisResult) JsonUtil.sGson.fromJson(NetworkRequestManager.post("/location/reverse_geolocation/", map, null, i), EncryptedBDGisResult.class);
            if (encryptedBDGisResult == null) {
                Logger.e("getGisResult failed: result == null");
                return null;
            }
            if (encryptedBDGisResult.errorCode != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGisResult failed, errorCode: ");
                sb.append(encryptedBDGisResult.errorCode);
                sb.append(", errorMessage: ");
                sb.append(encryptedBDGisResult.errorMessage);
                sb.append(", errorTips: ");
                sb.append(encryptedBDGisResult.errorTips);
                Logger.i(StringBuilderCache.release(sb));
                return null;
            }
            BdGisResult bdGisResult = (BdGisResult) JsonUtil.sGson.fromJson(unpackFingerprint(encryptedBDGisResult.data), BdGisResult.class);
            if (bdGisResult != null && bdGisResult.baseResp != null) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                BaseResp baseResp = bdGisResult.baseResp;
                LocationMonitor.doGis(jElapsedRealtime2, baseResp.statusCode, baseResp.statusMessage, 1);
            }
            return bdGisResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "getGisResult", "java/lang/Exception", ProfileManager.VERSION);
            LocationMonitor.doGis(SystemClock.elapsedRealtime() - jElapsedRealtime, -1, e.getMessage(), 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGisResult Exception:");
            sb2.append(e.toString());
            Logger.i(StringBuilderCache.release(sb2));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.gson.JsonObject getSubmitUploadBody(com.bytedance.bdlocation.network.model.DeviceLocation r33, com.bytedance.bdlocation.network.model.DeviceStatus r34, com.bytedance.bdlocation.network.model.LocationUploadExtra r35, boolean r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.network.ServerApi.getSubmitUploadBody(com.bytedance.bdlocation.network.model.DeviceLocation, com.bytedance.bdlocation.network.model.DeviceStatus, com.bytedance.bdlocation.network.model.LocationUploadExtra, boolean):com.google.gson.JsonObject");
    }

    public static boolean shakeSubmitResult(String str, String str2, String str3, long j, boolean z) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            LocationResp locationResp = (LocationResp) JsonUtil.sGson.fromJson(str, LocationResp.class);
            if (locationResp == null) {
                return true;
            }
            if (!z) {
                LocationMonitor.doScanUpload(SystemClock.elapsedRealtime() - j, locationResp.resultCode, locationResp.resultMsg);
            } else {
                LocationMonitor.doScanRefresh(SystemClock.elapsedRealtime() - j, locationResp.resultCode, locationResp.resultMsg);
            }
            if (locationResp.resultCode == 0) {
                String str4 = locationResp.data;
                new StringBuilder();
                Logger.d("BDLocationUPTest UploadSchedule: result", O.C(unpackFingerprint(str4), "---end"));
                Logger.i(str2);
                return true;
            }
            Logger.i(str3);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.n.ServerApi", "shakeSubmitResult", "java/lang/Exception", ProfileManager.VERSION);
            if (z) {
                LocationMonitor.doScanRefresh(SystemClock.elapsedRealtime() - j, -1, e.getMessage());
            } else {
                LocationMonitor.doScanUpload(SystemClock.elapsedRealtime() - j, -1, e.getMessage());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.e("The exception was occurred when the response data was convert to LocInfoRspData ");
            return false;
        }
    }

    public static LocInfoRspData doLightLocationSubmitV2(long j, String str, int i, boolean z, LBSLightLocationTraceLogger lBSLightLocationTraceLogger, List<ScanResult> list, String str2) throws JSONException, BDLocationException, UnsupportedEncodingException {
        boolean z2;
        boolean z3;
        String monitorString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLightLocationSubmitV2 executed. uploadSource: ");
        sb.append(str);
        sb.append(", triggerType: ");
        sb.append(i);
        sb.append(", encryptLocInfo: ");
        sb.append(z);
        sb.append(", traceLogger is null: ");
        boolean z4 = true;
        if (lBSLightLocationTraceLogger == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", scanResults is empty: ");
        if (list != null && !list.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        sb.append(z3);
        Logger.i(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            Logger.i("doLightLocationSubmitV2: start prepare lbs light submit-v2 params.");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "network_request_params_prepare");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "network_request_params_parse");
            Logger.i("doLightLocationSubmitV2: before parseLocationJsonFromScanResults");
            JSONObject locationJsonFromScanResults = parseLocationJsonFromScanResults(list);
            Logger.i("doLightLocationSubmitV2: after parseLocationJsonFromScanResults");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "network_request_params_parse");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "network_request_loc_info");
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_lbslight");
            jSONObject.put("upload_source", StringBuilderCache.release(sb2));
            jSONObject.put("locate_id", str2);
            if (j > 0) {
                jSONObject.put("start_timestamp_ms", j);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("location-trace-core doLightLocationSubmitV2: add start_timestamp_ms field: ");
                sb3.append(j);
                Logger.i(StringBuilderCache.release(sb3));
            }
            jSONObject.put("upload_sensors", "light_sensor_lbslight");
            jSONObject.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject.put("location", locationJsonFromScanResults);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("byte_location_group", BDLocationConfig.getByteLocationLibraParam());
            jSONObject.put("ab_config", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "network_request_loc_info");
            Logger.i("doLightLocationSubmitV2: prepare lbs light submit-v2 params finished.");
            LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger, "encrypt_submit_v2_body", Boolean.valueOf(z));
            if (z) {
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "encrypt");
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = packFingerprint(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "encrypt");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("locinfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sdk_version", "2.17.6-rc.46.1-bugfix");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "network_request_params_prepare");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "submit_v2_request");
            SsResponse<String> ssResponseSubmitPost = NetworkRequestManager.submitPost("/location/submit-v2/", linkedHashMap, linkedHashMap2, i, "light_location_submit_v2");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "submit_v2_request");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "network_total");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "total");
            if (ssResponseSubmitPost != null) {
                String logId = getLogId(ssResponseSubmitPost);
                LocationMonitor.lbsLightLocationTracePutLogExtra(lBSLightLocationTraceLogger, "submit_v2_log_id", logId);
                LocationResp locationRespAnalysisLocationResult = analysisLocationResult(ssResponseSubmitPost.body());
                if (locationRespAnalysisLocationResult != null) {
                    locationRespAnalysisLocationResult.submitLogId = logId;
                    if (locationRespAnalysisLocationResult.resultCode == 0) {
                        Logger.i("doLightLocationSubmitV2 success.");
                        LocInfoRspData locInfoRsp = LocationUtil.parseLocInfoRsp(locationRespAnalysisLocationResult);
                        if (lBSLightLocationTraceLogger != null) {
                            lBSLightLocationTraceLogger.reportLBSLightLocationSuccess(locInfoRsp);
                        }
                        return locInfoRsp;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("doLightLocationSubmitV2 failed: locationResp == null || locationResp.resultCode != 0, submitLogId: ");
                sb4.append(logId);
                Logger.i(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("lbs light submit-v2 failed: locationResp invalid: ");
                if (locationRespAnalysisLocationResult == null) {
                    monitorString = "null";
                } else {
                    monitorString = locationRespAnalysisLocationResult.toMonitorString();
                }
                sb5.append(monitorString);
                throw new BDLocationException(StringBuilderCache.release(sb5), "bdlocation", "136");
            }
            throw new BDLocationException("doLightLocationSubmitV2 failed: ssResponse == null", "bdlocation", "136");
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("doLightLocationSubmitV2 failed: invalid params, uploadSource: ");
        sb6.append(str);
        sb6.append(", scanResults is empty: ");
        if (list != null && !list.isEmpty()) {
            z4 = false;
        }
        sb6.append(z4);
        String strRelease = StringBuilderCache.release(sb6);
        Logger.i(strRelease);
        throw new BDLocationException(strRelease, "2.17.6-rc.46.1-bugfix", "136");
    }
}
