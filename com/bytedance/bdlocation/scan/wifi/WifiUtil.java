package com.bytedance.bdlocation.scan.wifi;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.scan.wifi.WifiInfoManager;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class WifiUtil {
    public static final Field SCAN_RESULT_BSSID_FIELD;
    public static final Field SCAN_RESULT_SSID_FIELD;

    public interface WifiInfoJsonCallback {
        void onFailed(BDLocationException bDLocationException);

        void onWifiInfoJson(JsonArray jsonArray, boolean z, boolean z2);
    }

    public static long getCurrentTimeSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    static {
        Field declaredField;
        Field declaredField2;
        try {
            declaredField = ScanResult.class.getDeclaredField("SSID");
            declaredField2 = ScanResult.class.getDeclaredField("BSSID");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif2", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            declaredField = null;
            declaredField2 = null;
        }
        SCAN_RESULT_SSID_FIELD = declaredField;
        SCAN_RESULT_BSSID_FIELD = declaredField2;
    }

    public static JsonArray getMockWifiJson() {
        ArrayList arrayList = new ArrayList();
        WifiInfo wifiInfo = new WifiInfo();
        wifiInfo.wifiMac = "02:04:06:08:0A:0C";
        wifiInfo.rssi = 0L;
        wifiInfo.isCurrent = 1;
        wifiInfo.wifiName = BDLocationConfig.getMockWifiName();
        wifiInfo.timeStamp = getCurrentTimeSeconds();
        arrayList.add(wifiInfo);
        JsonElement jsonTreeSafely = JsonUtil.toJsonTreeSafely(arrayList, new TypeToken<List<WifiInfo>>() { // from class: com.bytedance.bdlocation.scan.wifi.WifiUtil.3
        }.getType());
        if (jsonTreeSafely != null && jsonTreeSafely.isJsonArray()) {
            return jsonTreeSafely.getAsJsonArray();
        }
        return null;
    }

    public static String getScanResultBSSIDByReflect(ScanResult scanResult) throws JSONException {
        boolean z;
        Field field;
        if (scanResult != null && (field = SCAN_RESULT_BSSID_FIELD) != null) {
            try {
                return (String) field.get(scanResult);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif2", "gscaresbssidbref1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.e("getScanResultBSSIDByReflect failed: " + th, th);
                LocationMonitor.monitorReflectScanResultFailed(-2, 1, th.getMessage());
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("getScanResultBSSIDByReflect failed: scanResult == null: ");
        boolean z2 = false;
        if (scanResult == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", SCAN_RESULT_BSSID_FIELD == null: ");
        if (SCAN_RESULT_BSSID_FIELD == null) {
            z2 = true;
        }
        sb.append(z2);
        Logger.e(sb.toString());
        if (scanResult != null) {
            LocationMonitor.monitorReflectScanResultFailed(-1, 1, "SCAN_RESULT_BSSID_FIELD == null");
        }
        return null;
    }

    public static String getScanResultSSIDByReflect(ScanResult scanResult) throws JSONException {
        boolean z;
        Field field;
        if (scanResult != null && (field = SCAN_RESULT_SSID_FIELD) != null) {
            try {
                return (String) field.get(scanResult);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif2", "gscaresssidbref1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.e("getScanResultSSIDByReflect failed: " + th, th);
                LocationMonitor.monitorReflectScanResultFailed(-2, 0, th.getMessage());
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("getScanResultSSIDByReflect failed: scanResult == null: ");
        boolean z2 = true;
        if (scanResult == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", SCAN_RESULT_SSID_FIELD == null: ");
        if (SCAN_RESULT_SSID_FIELD != null) {
            z2 = false;
        }
        sb.append(z2);
        Logger.e(sb.toString());
        if (scanResult != null) {
            LocationMonitor.monitorReflectScanResultFailed(-1, 0, "SCAN_RESULT_SSID_FIELD == null");
        }
        return null;
    }

    public static /* synthetic */ int lambda$getWifiScanResultsForLBSLightLocation$2(ScanResult scanResult, ScanResult scanResult2) {
        if (scanResult == null) {
            if (scanResult2 == null) {
                return 0;
            }
            return 1;
        }
        if (scanResult2 == null) {
            return -1;
        }
        return scanResult2.level - scanResult.level;
    }

    public static List<WifiInfo> getWifiListByNum(List<WifiInfo> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list);
            int size = list.size();
            if (z) {
                if (size > 30) {
                    size = 30;
                }
            } else if (size > BDLocationConfig.getWifiNum()) {
                size = BDLocationConfig.getWifiNum();
            }
            return list.subList(0, size);
        }
        return null;
    }

    public static WifiInfoModule getWifiModule(Context context, boolean z) {
        if (context == null) {
            return null;
        }
        try {
            WifiInfoModule wifiModule = WifiInfoManager.getWifiModule(context, null, true, z, null);
            return new WifiInfoModule(getWifiListByNum(wifiModule.wifiInfoList, z), wifiModule.connectWifi, wifiModule.cacheWifiTime);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.wif.wif2", "gwifmod2", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
            return null;
        }
    }

    public static JsonArray getWifiInfoJson(Context context, Object obj) {
        JsonElement jsonTreeSafely;
        JsonArray asJsonArray = null;
        if (context == null) {
            return null;
        }
        try {
            if (BDLocationConfig.isUploadWIFI()) {
                List<WifiInfo> wifiInfos = WifiInfoManager.getWifiInfos(context, obj, true);
                if (getWifiListByNum(wifiInfos, false) == null || (jsonTreeSafely = JsonUtil.toJsonTreeSafely(wifiInfos, new TypeToken<List<BDWifiInfo>>() { // from class: com.bytedance.bdlocation.scan.wifi.WifiUtil.2
                }.getType())) == null || !jsonTreeSafely.isJsonArray()) {
                    return null;
                }
                asJsonArray = jsonTreeSafely.getAsJsonArray();
                return asJsonArray;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.wif.wif2", "gwifij", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
        return asJsonArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    public static List<ScanResult> getWifiScanResultsForLBSLightLocation(final Object obj, LBSLightLocationTraceLogger lBSLightLocationTraceLogger) throws BDLocationException {
        List<ScanResult> scanResults;
        String str;
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "pre_scan_results");
        Context context = BDLocationConfig.getContext();
        if (context != null) {
            final WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "pre_scan_results");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_bpea_manager");
            final IBPEALocal bPEAManager = BDLocationExtrasService.getBPEAManager();
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_bpea_manager");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_scan_results");
            if (BDLocationConfig.isIndependentThreadGetScanResults()) {
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger, "independent_thread_get_scan_results", Boolean.TRUE);
                try {
                    scanResults = (List) AppExecutors.getInstance().lbsLightLocationExecutor().submit(new Callable() { // from class: X.19yR
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return bPEAManager.getScanResults(wifiManager, obj);
                        }
                    }).get();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif2", "gwifscares14folbsligloc1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    scanResults = null;
                }
            } else {
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger, "independent_thread_get_scan_results", Boolean.FALSE);
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_scan_results_inner");
                scanResults = bPEAManager.getScanResults(wifiManager, obj);
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_scan_results_inner");
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_scan_results");
            if (scanResults != null) {
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "trim_scan_results");
                ArrayList arrayList = new ArrayList(scanResults.size());
                long j = -1;
                for (ScanResult scanResult : scanResults) {
                    if (scanResult != null && !TextUtils.isEmpty(getScanResultSSIDByReflect(scanResult)) && !TextUtils.isEmpty(getScanResultBSSIDByReflect(scanResult)) && ((str = scanResult.capabilities) == null || !str.contains("[IBSS]"))) {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.timestamp / 1000);
                        if (jCurrentTimeMillis > j) {
                            j = jCurrentTimeMillis;
                        }
                        scanResult.timestamp = jCurrentTimeMillis / 1000;
                        arrayList.add(scanResult);
                    }
                }
                if (j > 0) {
                    LocationMonitor.lbsLightLocationTracePutMetricData(lBSLightLocationTraceLogger, "wifi_timeliness", System.currentTimeMillis() - j);
                }
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "trim_scan_results");
                if (!arrayList.isEmpty()) {
                    LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "sort");
                    Collections.sort(arrayList, new Comparator() { // from class: X.19yV
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            return WifiUtil.lambda$getWifiScanResultsForLBSLightLocation$2((ScanResult) obj2, (ScanResult) obj3);
                        }
                    });
                    LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "sort");
                    LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "sub_scan_list");
                    int wifiNum = BDLocationConfig.getWifiNum();
                    if (wifiNum <= 0) {
                        wifiNum = 30;
                    }
                    int size = arrayList.size();
                    ArrayList arrayListSubList = arrayList;
                    if (size > wifiNum) {
                        arrayListSubList = arrayList.subList(0, wifiNum);
                    }
                    LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "sub_scan_list");
                    return arrayListSubList;
                }
                throw new BDLocationException("wifi get scan results is empty(not null)", "2.17.6-rc.46.1-bugfix", "134");
            }
            throw new BDLocationException("getWifiScanResultsForLBSLightLocation failed: scanResults == null", "2.17.6-rc.46.1-bugfix", "134");
        }
        throw new BDLocationException("getWifiScanResultsForLBSLightLocation failed: context == null", "2.17.6-rc.46.1-bugfix", "134");
    }

    public static void getWifiInfoJsonAsync(Context context, final WifiInfoJsonCallback wifiInfoJsonCallback, Object obj, final LocationTraceLogger locationTraceLogger) {
        try {
            if (BDLocationConfig.isUploadWIFI()) {
                LocationMonitor.locationTraceLogBegin(locationTraceLogger, "scan_wifi_duration");
                WifiInfoManager wifiInfoManager = new WifiInfoManager();
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                wifiInfoManager.getWifiScanInfos(context, new WifiInfoManager.WifiInfoCallback() { // from class: X.19yS
                    @Override // com.bytedance.bdlocation.scan.wifi.WifiInfoManager.WifiInfoCallback
                    public final /* synthetic */ void onFailed(int i, String str) {
                        WifiInfoManager.WifiInfoCallback.CC.$default$onFailed(this, i, str);
                    }

                    @Override // com.bytedance.bdlocation.scan.wifi.WifiInfoManager.WifiInfoCallback
                    public final void onWifiInfo(List list, boolean z, boolean z2) throws JSONException {
                        WifiUtil.lambda$getWifiInfoJsonAsync$0(locationTraceLogger, jElapsedRealtime, wifiInfoJsonCallback, list, z, z2);
                    }
                }, obj, locationTraceLogger);
                return;
            }
            LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "wifi_scan_success", Boolean.FALSE);
            wifiInfoJsonCallback.onFailed(new BDLocationException("没有开启wifi上报", (String) null, "72"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.wif.wif2", "gwifijas", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
            LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "wifi_scan_success", Boolean.FALSE);
            wifiInfoJsonCallback.onFailed(new BDLocationException(e.getMessage(), (String) null, "72"));
        }
    }

    public static /* synthetic */ void lambda$getWifiInfoJsonAsync$0(LocationTraceLogger locationTraceLogger, long j, WifiInfoJsonCallback wifiInfoJsonCallback, List list, boolean z, boolean z2) throws JSONException {
        JsonArray asJsonArray;
        JsonElement jsonTreeSafely;
        LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "is_wifi_cache", Boolean.valueOf(z));
        LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "wifi_scan_success", Boolean.TRUE);
        LocationMonitor.locationTraceLogEnd(locationTraceLogger, "scan_wifi_duration");
        LocationMonitor.fetchWifiDuration(SystemClock.elapsedRealtime() - j, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationMonitor fetch wifi duration is: ");
        sb.append(SystemClock.elapsedRealtime() - j);
        sb.append("ms");
        Logger.i(StringBuilderCache.release(sb));
        boolean z3 = false;
        List<WifiInfo> wifiListByNum = getWifiListByNum(list, false);
        if (wifiListByNum != null && wifiListByNum.size() > 0 && (jsonTreeSafely = JsonUtil.toJsonTreeSafely(wifiListByNum, new TypeToken<List<BDWifiInfo>>() { // from class: com.bytedance.bdlocation.scan.wifi.WifiUtil.1
        }.getType())) != null) {
            asJsonArray = jsonTreeSafely.getAsJsonArray();
            if (asJsonArray == null) {
            }
            LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "is_wifi_null", Boolean.valueOf(z3));
            wifiInfoJsonCallback.onWifiInfoJson(asJsonArray, z, z2);
        }
        asJsonArray = null;
        z3 = true;
        LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "is_wifi_null", Boolean.valueOf(z3));
        wifiInfoJsonCallback.onWifiInfoJson(asJsonArray, z, z2);
    }
}
