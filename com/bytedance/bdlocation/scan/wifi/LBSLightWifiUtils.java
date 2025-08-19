package com.bytedance.bdlocation.scan.wifi;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.scan.wifi.LBSLightWifiUtils;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes41.dex */
public class LBSLightWifiUtils {
    public static /* synthetic */ int lambda$getWifiScanResultsForLBSLightLocation$0(ScanResult scanResult, ScanResult scanResult2) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    public static List<ScanResult> getWifiScanResultsForLBSLightLocation(LBSLightLocationTraceLogger lBSLightLocationTraceLogger, LocationOption locationOption) throws BDLocationException {
        List<ScanResult> scanResults;
        String str;
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "pre_scan_results");
        Context context = BDLocationConfig.getContext();
        if (context != null) {
            final WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "pre_scan_results");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_bpea_manager");
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_bpea_manager");
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_scan_results");
            if (BDLocationConfig.isIndependentThreadGetScanResults()) {
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger, "independent_thread_get_scan_results", Boolean.TRUE);
                try {
                    ThreadPoolExecutor threadPoolExecutorLbsLightLocationExecutor = AppExecutors.getInstance().lbsLightLocationExecutor();
                    wifiManager.getClass();
                    scanResults = (List) threadPoolExecutorLbsLightLocationExecutor.submit(new Callable() { // from class: X.19yT
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return wifiManager.getScanResults();
                        }
                    }).get();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.lb", "gwifscares14folbsligloc1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    scanResults = null;
                }
            } else {
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger, "independent_thread_get_scan_results", Boolean.FALSE);
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "get_scan_results_inner");
                scanResults = wifiManager.getScanResults();
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_scan_results_inner");
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "get_scan_results");
            if (scanResults != null) {
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "trim_scan_results");
                ArrayList arrayList = new ArrayList(scanResults.size());
                long j = -1;
                for (ScanResult scanResult : scanResults) {
                    if (scanResult != null && !TextUtils.isEmpty(scanResult.SSID) && !TextUtils.isEmpty(scanResult.BSSID) && ((str = scanResult.capabilities) == null || !str.contains("[IBSS]"))) {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.timestamp / 1000);
                        if (jCurrentTimeMillis > j) {
                            j = jCurrentTimeMillis;
                        }
                        scanResult.timestamp = jCurrentTimeMillis / 1000;
                        arrayList.add(scanResult);
                    }
                }
                if (j > 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    locationOption.setLightLocationWifiGap(jCurrentTimeMillis2);
                    LocationMonitor.lbsLightLocationTracePutMetricData(lBSLightLocationTraceLogger, "wifi_timeliness", jCurrentTimeMillis2);
                }
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger, "trim_scan_results");
                if (!arrayList.isEmpty()) {
                    LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "sort");
                    Collections.sort(arrayList, new Comparator() { // from class: X.19yU
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return LBSLightWifiUtils.lambda$getWifiScanResultsForLBSLightLocation$0((ScanResult) obj, (ScanResult) obj2);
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
}
