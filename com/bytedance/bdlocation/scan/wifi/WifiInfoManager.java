package com.bytedance.bdlocation.scan.wifi;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class WifiInfoManager {
    public static SparseIntArray sChannelFrequency;
    public volatile boolean mEnableCallbackOnMainThread;
    public Handler mHandler;
    public volatile boolean mIsNotified;
    public LocationTraceLogger mTraceLogger;
    public WifiInfoCallback mWifiInfoCallback;
    public BroadcastReceiver mWifiScanReceiver;
    public AppExecutors mAppExecutors = AppExecutors.getInstance();
    public volatile boolean mIsRegisterReceiver = false;
    public Object mBpeaCert = null;

    public static String com_bytedance_bdlocation_scan_wifi_WifiInfoManager_131007465_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(131007465);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.BSSID;
        heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_bytedance_bdlocation_scan_wifi_WifiInfoManager_131007465_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            return scanResult.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            return scanResult.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(131007465);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.SSID;
        heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_bytedance_bdlocation_scan_wifi_WifiInfoManager_61312064_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(61312064);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.BSSID;
        heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_bytedance_bdlocation_scan_wifi_WifiInfoManager_61312064_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            return scanResult.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            return scanResult.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(61312064);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.SSID;
        heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static String getCacheConnectWifiBSSID() {
        return LocationCache.getInstance().getStringValue("cache_connect_wifi_bssid");
    }

    public WifiInfoManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WifiInfoManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mWifiScanReceiver = new AnonymousClass1();
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sChannelFrequency = sparseIntArray;
        sparseIntArray.put(1, 2412);
        sChannelFrequency.put(2, 2417);
        sChannelFrequency.put(3, 2422);
        sChannelFrequency.put(4, 2427);
        sChannelFrequency.put(5, 2432);
        sChannelFrequency.put(6, 2437);
        sChannelFrequency.put(7, 2442);
        sChannelFrequency.put(8, 2447);
        sChannelFrequency.put(9, 2452);
        sChannelFrequency.put(10, 2457);
        sChannelFrequency.put(11, 2462);
        sChannelFrequency.put(12, 2467);
        sChannelFrequency.put(13, 2472);
        sChannelFrequency.put(14, 2484);
        sChannelFrequency.put(36, 5180);
        sChannelFrequency.put(40, 5200);
        sChannelFrequency.put(44, 5220);
        sChannelFrequency.put(48, 5240);
        sChannelFrequency.put(52, 5260);
        sChannelFrequency.put(56, 5280);
        sChannelFrequency.put(60, 5300);
        sChannelFrequency.put(64, 5320);
        sChannelFrequency.put(100, 5500);
        sChannelFrequency.put(104, 5520);
        sChannelFrequency.put(108, 5540);
        sChannelFrequency.put(112, 5560);
        sChannelFrequency.put(116, 5580);
        sChannelFrequency.put(120, 5600);
        sChannelFrequency.put(124, 5620);
        sChannelFrequency.put(128, 5640);
        sChannelFrequency.put(132, 5660);
        sChannelFrequency.put(136, 5680);
        sChannelFrequency.put(140, 5700);
        sChannelFrequency.put(149, 5745);
        sChannelFrequency.put(153, 5765);
        sChannelFrequency.put(157, 5785);
        sChannelFrequency.put(161, 5805);
    }

    /* renamed from: com.bytedance.bdlocation.scan.wifi.WifiInfoManager$1, reason: invalid class name */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public AnonymousClass1() {
        }

        public void com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1__onReceive$___twin___(final Context context, final Intent intent) {
            Logger.i("WifiInfoManager wifi scan receive broadcast result");
            WifiInfoManager.this.mAppExecutors.diskIO().execute(new Runnable() { // from class: X.19sd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onReceive$0(intent, context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0(Intent intent, Context context) {
            boolean z;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", false);
            if (booleanExtra) {
                Logger.i("WifiInfoManager scan wifi from broadcast result is success.");
            } else {
                Logger.i("WifiInfoManager scan wifi from broadcast result is failed.");
            }
            synchronized (WifiInfoManager.this) {
                if (!WifiInfoManager.this.mIsNotified) {
                    Logger.i("WifiInfoManager scan wifi from broadcast");
                    WifiInfoManager wifiInfoManager = WifiInfoManager.this;
                    Object obj = wifiInfoManager.mBpeaCert;
                    boolean z2 = true;
                    if (!booleanExtra) {
                        z = true;
                    } else {
                        z = false;
                    }
                    WifiInfoModule wifiModule = WifiInfoManager.getWifiModule(context, obj, z, false, wifiInfoManager.mTraceLogger);
                    WifiInfoManager wifiInfoManager2 = WifiInfoManager.this;
                    if (booleanExtra) {
                        z2 = false;
                    }
                    wifiInfoManager2.notifyWifi(wifiModule, z2, false);
                }
            }
            WifiInfoManager.this.unRegisterReceiver(context);
            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WifiInfoManager Receiver excutTime:");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append("--success ");
            sb.append(booleanExtra);
            Logger.i(StringBuilderCache.release(sb));
        }

        public static void com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
        }

        public static void com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass1.com_bytedance_bdlocation_scan_wifi_WifiInfoManager$1__onReceive$___twin___(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getWifiScanInfos$1(final Context context) {
        this.mAppExecutors.diskIO().execute(new Runnable() { // from class: X.19yQ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$null$0(context);
            }
        });
    }

    public static void setCacheConnectWifiBSSID(String str) {
        LocationCache.getInstance().setStringValue("cache_connect_wifi_bssid", str);
    }

    public static boolean isValidWifiInfo(String str) {
        if (TextUtils.isEmpty(str) || !str.matches("^[0-9|A-Z|a-z]{2}(:[0-9|A-Z|a-z]{2}){5}$") || TextUtils.equals(str, "02:00:00:00:00:00")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$0(Context context) {
        synchronized (this) {
            if (!this.mIsNotified) {
                Logger.i("WifiInfoManager start scan timeout.");
                notifyWifi(getWifiModule(context, this.mBpeaCert, false, false, this.mTraceLogger), false, true);
            }
        }
    }

    public int getChannel(int i) {
        int iIndexOfValue = sChannelFrequency.indexOfValue(i);
        if (iIndexOfValue >= 0) {
            return sChannelFrequency.keyAt(iIndexOfValue);
        }
        return -1;
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.wif.wif1", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    private void registerReceiver(Context context) {
        if (context != null && this.mWifiScanReceiver != null && !this.mIsRegisterReceiver) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.mWifiScanReceiver, intentFilter);
                this.mIsRegisterReceiver = true;
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif1", "regrec4", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.i(O.C("registerReceiver error:", th.toString()));
                return;
            }
        }
        Logger.i("WifiInfoManager has register receiver.");
    }

    public void unRegisterReceiver(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (this.mIsRegisterReceiver && context != null && (broadcastReceiver = this.mWifiScanReceiver) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif1", "unregrec4", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.i(O.C("unRegisterReceiver error:", th.toString()));
            }
            this.mIsRegisterReceiver = false;
        }
    }

    private void notifyFailed(final int i, final String str) {
        final WifiInfoCallback wifiInfoCallback = this.mWifiInfoCallback;
        if (wifiInfoCallback == null) {
            return;
        }
        this.mWifiInfoCallback = null;
        if (this.mEnableCallbackOnMainThread) {
            this.mAppExecutors.mainThread().execute(new Runnable() { // from class: X.19yL
                @Override // java.lang.Runnable
                public final void run() {
                    wifiInfoCallback.onFailed(i, str);
                }
            });
        } else if (this.mAppExecutors.isMainThread()) {
            this.mAppExecutors.diskIO().execute(new Runnable() { // from class: X.19yM
                @Override // java.lang.Runnable
                public final void run() {
                    wifiInfoCallback.onFailed(i, str);
                }
            });
        } else {
            wifiInfoCallback.onFailed(i, str);
        }
        this.mEnableCallbackOnMainThread = false;
    }

    public static List<WifiInfo> getWifiInfos(Context context, Object obj, boolean z) {
        WifiInfoModule wifiModule = getWifiModule(context, obj, z, false, null);
        if (wifiModule == null) {
            return null;
        }
        return wifiModule.wifiInfoList;
    }

    public interface WifiInfoCallback {
        void onFailed(int i, String str);

        void onWifiInfo(List<WifiInfo> list, boolean z, boolean z2);

        /* renamed from: com.bytedance.bdlocation.scan.wifi.WifiInfoManager$WifiInfoCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onFailed(WifiInfoCallback wifiInfoCallback, int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get wifiInfos failed, code:");
                sb.append(i);
                sb.append("--message:");
                sb.append(str);
                Logger.i("WifiInfoManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static void addScanWifiInfoMonitor(boolean z, String str, boolean z2) throws JSONException {
        if (!z2 && BDLocationConfig.isOpenWifiListMonitor()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCache:");
            sb.append(z);
            sb.append("--connectWifi:");
            sb.append(str);
            Logger.i("bd_location_connect_wifi_info", StringBuilderCache.release(sb));
            LocationMonitor.doConnectWifiInfo(z, str);
        }
    }

    private void notifyWifiInfos(final List<WifiInfo> list, final boolean z, final boolean z2) {
        final WifiInfoCallback wifiInfoCallback = this.mWifiInfoCallback;
        if (wifiInfoCallback == null) {
            return;
        }
        this.mWifiInfoCallback = null;
        if (this.mEnableCallbackOnMainThread) {
            this.mAppExecutors.mainThread().execute(new Runnable() { // from class: X.19yN
                @Override // java.lang.Runnable
                public final void run() {
                    wifiInfoCallback.onWifiInfo(list, z, z2);
                }
            });
        } else if (this.mAppExecutors.isMainThread()) {
            this.mAppExecutors.diskIO().execute(new Runnable() { // from class: X.19yO
                @Override // java.lang.Runnable
                public final void run() {
                    wifiInfoCallback.onWifiInfo(list, z, z2);
                }
            });
        } else {
            wifiInfoCallback.onWifiInfo(list, z, z2);
        }
        this.mEnableCallbackOnMainThread = false;
    }

    public void notifyWifi(WifiInfoModule wifiInfoModule, boolean z, boolean z2) {
        List<WifiInfo> list;
        boolean z3;
        String str;
        if (wifiInfoModule != null) {
            list = wifiInfoModule.wifiInfoList;
            LocationMonitor.locationTracePutCategoryData(this.mTraceLogger, "scan_wifi_timeout", Boolean.valueOf(z2));
            LocationMonitor.locationTraceLogEnd(this.mTraceLogger, "wifi_core_scan_duration");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = wifiInfoModule.cacheWifiTime;
            long j2 = jCurrentTimeMillis - j;
            if (j != 0 && j2 > BDLocationConfig.getTailWifiTimeThreshold()) {
                z3 = false;
            } else {
                z3 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyWifi isRecommendLocation cacheWifiInterval");
            sb.append(j2);
            Logger.i(StringBuilderCache.release(sb));
        } else {
            list = null;
            z3 = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wifiInfoModule is ");
        if (wifiInfoModule == null) {
            str = "null";
        } else {
            str = "not null";
        }
        sb2.append(str);
        sb2.append(", notifyWifi isRecommendWifiResults：");
        sb2.append(z3);
        Logger.i(StringBuilderCache.release(sb2));
        notifyWifiInfos(list, z, z3);
        this.mIsNotified = true;
    }

    public static void addScanWifiListMonitor(boolean z, List<ScanResult> list, boolean z2) throws JSONException {
        if (!z2 && BDLocationConfig.isOpenWifiListMonitor()) {
            ArrayList arrayList = new ArrayList(list);
            Logger.i("bd_location_scan_wifi_list", "addScanWifiListMonitor start");
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < arrayList.size(); i++) {
                    ScanResult scanResult = (ScanResult) arrayList.get(i);
                    if (scanResult != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("w_ssid", com_bytedance_bdlocation_scan_wifi_WifiInfoManager_131007465_android_net_wifi_ScanResult_SSID(scanResult));
                            jSONObject.put("w_bssid", com_bytedance_bdlocation_scan_wifi_WifiInfoManager_131007465_android_net_wifi_ScanResult_BSSID(scanResult));
                            jSONObject.put("w_rssi", scanResult.level);
                            jSONArray.put(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.wif.wif1", "ascawiflimo", "org/json/JSONException", ProfileManager.VERSION);
                            Logger.i("bd_location_scan_wifi_list", O.C("addScanWifiListMonitor JSONException:", e.toString(), "--scanResult", scanResult.toString()));
                        }
                    }
                }
                String string = jSONArray.toString();
                Logger.i("bd_location_scan_wifi_list", O.C("isCache:", Boolean.valueOf(z), "--scanResults:", string, "--end"));
                LocationMonitor.doScanWiFiList(z, string);
                return;
            }
            LocationMonitor.doScanWiFiList(z, "");
        }
    }

    public static android.net.wifi.WifiInfo getConnectionInfo(Context context, WifiManager wifiManager, Object obj, boolean z) {
        if (wifiManager == null) {
            return null;
        }
        if (!z && !PermissionManager.hasAnyPermission(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return null;
        }
        return BDLocationExtrasService.getBPEAManagerWithTag(z).getConnectionInfo(wifiManager, obj);
    }

    public static boolean checkWifiPolicy(Context context, WifiInfoModule wifiInfoModule, Object obj, LocationTraceLogger locationTraceLogger) {
        if (!BDLocationConfig.enableScanWifi()) {
            Logger.i("checkWifiPolicy unable scan WiFi");
            return true;
        }
        if (wifiInfoModule == null) {
            return false;
        }
        if (BDLocationConfig.enableCheckConnectWifi()) {
            WifiInfo wifiInfo = wifiInfoModule.connectWifi;
            if (wifiInfo != null) {
                if (wifiInfo.wifiMac.equals(getCacheConnectWifiBSSID()) && wifiInfo.rssi > BDLocationConfig.checkConnectWifiRssi()) {
                    Logger.i("checkWifiPolicy same_connect_wifi");
                    LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "same_connect_wifi", Boolean.TRUE);
                    return true;
                }
                setCacheConnectWifiBSSID(wifiInfo.wifiMac);
            } else {
                setCacheConnectWifiBSSID("");
            }
        }
        if (BDLocationConfig.enableCheckRefreshWifiTime()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - wifiInfoModule.cacheWifiTime;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkWifiPolicy wifi_cache_valid cacheWifiInterval:");
            sb.append(jCurrentTimeMillis);
            Logger.i(StringBuilderCache.release(sb));
            if (jCurrentTimeMillis < BDLocationConfig.checkRefreshWifiTimeInterval()) {
                Logger.i("checkWifiPolicy wifi_cache_valid");
                LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "wifi_cache_valid", Boolean.TRUE);
                return true;
            }
        }
        return false;
    }

    public static android.net.wifi.WifiInfo getConnectWifiInfo(Context context, WifiManager wifiManager, Object obj, boolean z) {
        if (context != null && wifiManager != null && isWifi(context)) {
            try {
                android.net.wifi.WifiInfo connectionInfo = getConnectionInfo(context, wifiManager, obj, z);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity"), 1).getState() == NetworkInfo.State.CONNECTED && connectionInfo != null) {
                    if (BDLocationExtrasService.getBPEAManagerWithTag(z).getSSID(connectionInfo, obj) != null) {
                        return connectionInfo;
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sca.wif.wif1", "gcon9wifi", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.e("", th);
                return null;
            }
        }
        return null;
    }

    public void getWifiScanInfos(final Context context, WifiInfoCallback wifiInfoCallback, Object obj, LocationTraceLogger locationTraceLogger) {
        if (context == null) {
            Logger.d("The method getAllWifiInfos of WifiInfoManager is executed and context is null");
            notifyFailed(-1, "context is null.");
            return;
        }
        this.mBpeaCert = obj;
        this.mTraceLogger = locationTraceLogger;
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        registerReceiver(context);
        this.mWifiInfoCallback = wifiInfoCallback;
        this.mIsNotified = false;
        WifiInfoModule wifiModule = getWifiModule(context, this.mBpeaCert, true, false, this.mTraceLogger);
        boolean zCheckWifiPolicy = checkWifiPolicy(context, wifiModule, obj, locationTraceLogger);
        if (BDLocationConfig.getWifiScanInterval() > 0) {
            this.mHandler.postDelayed(new Runnable() { // from class: X.19yP
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$getWifiScanInfos$1(context);
                }
            }, BDLocationConfig.getWifiScanInterval());
        }
        LocationMonitor.locationTracePutCategoryData(this.mTraceLogger, "libra_param_wifi_scan_interval", Long.valueOf(BDLocationConfig.getWifiScanInterval()));
        LocationMonitor.locationTraceLogBegin(this.mTraceLogger, "wifi_core_scan_duration");
        if (zCheckWifiPolicy || !BDLocationExtrasService.getBPEAManager().wifiStartScan(wifiManager, obj)) {
            Logger.i("WifiInfoManager start scan failed.");
            synchronized (this) {
                if (!this.mIsNotified) {
                    notifyWifi(wifiModule, true, false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdlocation.scan.wifi.WifiInfoModule getWifiModule(android.content.Context r23, java.lang.Object r24, boolean r25, boolean r26, com.bytedance.bdlocation.monitor.LocationTraceLogger r27) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.scan.wifi.WifiInfoManager.getWifiModule(android.content.Context, java.lang.Object, boolean, boolean, com.bytedance.bdlocation.monitor.LocationTraceLogger):com.bytedance.bdlocation.scan.wifi.WifiInfoModule");
    }
}
