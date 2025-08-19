package com.tt.miniapp.msg.wifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.service.protocol.device.manager.INetworkManagerCn;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class AppbrandWifiManager {
    public boolean mRegistered;
    public List<INetworkManagerCn.WifiListScanListener> mWifiListScanListenerList;
    public WifiManager mWifiManager;
    public WifiScanReceiver mWifiScanReceiver;

    public static class Holder {
        public static AppbrandWifiManager instance = new AppbrandWifiManager();
    }

    public static AppbrandWifiManager getInstance() {
        return Holder.instance;
    }

    public AppbrandWifiManager() {
        this.mWifiListScanListenerList = new CopyOnWriteArrayList();
    }

    public boolean isWifiEnable() {
        return getWifiManager().isWifiEnabled();
    }

    public boolean startWifiScan() {
        return ((BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class)).startScanWifi(getWifiManager(), "bpea-miniapp_wifi_manager_startWifiScan");
    }

    public WifiManager getWifiManager() {
        if (this.mWifiManager == null) {
            this.mWifiManager = (WifiManager) ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getApplicationContext().getSystemService("wifi");
        }
        return this.mWifiManager;
    }

    public class WifiScanReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public static String com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_900020714_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
            if (HeliosOptimize.shouldSkip(101103, scanResult)) {
                return scanResult.BSSID;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
                return scanResult.BSSID;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
            extraInfo.setHashTokenValue(900020714);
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

        public static String com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_900020714_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
            if (HeliosOptimize.shouldSkip(101005, scanResult)) {
                return scanResult.SSID;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
                return scanResult.SSID;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
            extraInfo.setHashTokenValue(900020714);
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

        public void com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public WifiScanReceiver() {
        }

        public void com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver__onReceive$___twin___(Context context, Intent intent) {
            ArrayList arrayList = new ArrayList();
            for (ScanResult scanResult : ((BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class)).getWifiScanResult(AppbrandWifiManager.this.getWifiManager(), "bpea-miniapp_wifiManager_getScanResults")) {
                INetworkManagerCn.WifiInfo wifiInfo = new INetworkManagerCn.WifiInfo(com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_900020714_android_net_wifi_ScanResult_SSID(scanResult), com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_900020714_android_net_wifi_ScanResult_BSSID(scanResult), AppbrandWifiManager.this.checkSecure(scanResult), Math.abs(scanResult.level));
                if (wifiInfo.isValid()) {
                    arrayList.add(wifiInfo);
                }
            }
            Iterator<INetworkManagerCn.WifiListScanListener> it = AppbrandWifiManager.this.mWifiListScanListenerList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveWifiList(arrayList);
            }
        }

        public static void com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(WifiScanReceiver wifiScanReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(wifiScanReceiver, context, intent);
        }

        public static void com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(WifiScanReceiver wifiScanReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            wifiScanReceiver.com_tt_miniapp_msg_wifi_AppbrandWifiManager$WifiScanReceiver__onReceive$___twin___(context, intent);
        }
    }

    public boolean checkSecure(ScanResult scanResult) {
        String str = scanResult.capabilities;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"WEP", "WPA", "WPA2", "WPA-EAP", "IEEE8021X", "-EAP-"};
        int i = 0;
        while (!str.contains(strArr[i])) {
            i++;
            if (i >= 6) {
                return false;
            }
        }
        return true;
    }

    public void registerWifiScan(INetworkManagerCn.WifiListScanListener wifiListScanListener) throws Exception {
        if (wifiListScanListener == null) {
            return;
        }
        if (this.mWifiScanReceiver == null) {
            this.mWifiScanReceiver = new WifiScanReceiver();
        }
        if (!this.mRegistered) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), this.mWifiScanReceiver, intentFilter);
            this.mRegistered = true;
        }
        this.mWifiListScanListenerList.add(wifiListScanListener);
    }

    public void unregisterWifiScan(INetworkManagerCn.WifiListScanListener wifiListScanListener) {
        if (wifiListScanListener == null) {
            return;
        }
        this.mWifiListScanListenerList.remove(wifiListScanListener);
        if (this.mWifiListScanListenerList.size() == 0 && this.mWifiScanReceiver != null && this.mRegistered) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), this.mWifiScanReceiver);
            this.mRegistered = false;
        }
    }
}
