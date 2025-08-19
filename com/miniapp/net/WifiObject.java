package com.miniapp.net;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes41.dex */
public class WifiObject {
    public final BdpBpeaDeviceInfoService LIZ;
    public final WifiManager LIZIZ;
    public final WifiInfo LIZJ;

    public static String LIZ(WifiConfiguration wifiConfiguration) {
        if (HeliosOptimize.shouldSkip(101004, wifiConfiguration)) {
            return wifiConfiguration.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101004, wifiConfiguration, objArr)) {
            return wifiConfiguration.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1644575048);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101004, "android/net/wifi/WifiConfiguration", "SSID", wifiConfiguration, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101004, "android/net/wifi/WifiConfiguration", "SSID", wifiConfiguration, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = wifiConfiguration.SSID;
        heliosApiHook.postInvoke(101004, "android/net/wifi/WifiConfiguration", "SSID", wifiConfiguration, objArr, str, extraInfo, true);
        return str;
    }

    public String getBSSID() {
        return this.LIZ.getBSSID(this.LIZJ, "bpea-miniapp_wifiObject_getBSSID");
    }

    public String getSSID() {
        return this.LIZ.getSSID(this.LIZJ, "bpea-miniapp_wifiObject_getSSID");
    }

    public int getSignalStrength() {
        WifiInfo wifiInfo = this.LIZJ;
        if (wifiInfo != null) {
            return wifiInfo.getRssi();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        if (r2.allowedKeyManagement.get(1) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r2.allowedKeyManagement.get(2) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r2.allowedKeyManagement.get(3) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r2.wepKeys[0] == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getSecurity() {
        /*
            r11 = this;
            java.lang.String r7 = ""
            java.lang.String r6 = "\""
            r4 = 2
            r3 = 1
            r10 = 0
            com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService r2 = r11.LIZ     // Catch: java.lang.Exception -> L76
            android.net.wifi.WifiManager r1 = r11.LIZIZ     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = "bpea-miniapp_wifiObject_getSecurity_getConfiguredNetworks"
            java.util.List r0 = r2.getConfiguredNetworks(r1, r0)     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L75
            java.util.Iterator r9 = r0.iterator()     // Catch: java.lang.Exception -> L76
        L17:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L75
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Exception -> L76
            android.net.wifi.WifiConfiguration r2 = (android.net.wifi.WifiConfiguration) r2     // Catch: java.lang.Exception -> L76
            java.lang.String r8 = LIZ(r2)     // Catch: java.lang.Exception -> L76
            com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService r5 = r11.LIZ     // Catch: java.lang.Exception -> L76
            android.net.wifi.WifiInfo r1 = r11.LIZJ     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = "bpea-miniapp_wifiObject_getSecurity_getSSID"
            java.lang.String r5 = r5.getSSID(r1, r0)     // Catch: java.lang.Exception -> L76
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L76
            if (r0 != 0) goto L75
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L76
            if (r0 != 0) goto L75
            java.lang.String r1 = r8.replace(r6, r7)     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = r5.replace(r6, r7)     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L17
            android.net.wifi.WifiInfo r0 = r11.LIZJ     // Catch: java.lang.Exception -> L76
            int r1 = r0.getNetworkId()     // Catch: java.lang.Exception -> L76
            int r0 = r2.networkId     // Catch: java.lang.Exception -> L76
            if (r1 != r0) goto L17
            java.util.BitSet r0 = r2.allowedKeyManagement     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.get(r3)     // Catch: java.lang.Exception -> L76
            if (r0 != 0) goto L84
            java.util.BitSet r0 = r2.allowedKeyManagement     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.get(r4)     // Catch: java.lang.Exception -> L76
            r1 = 3
            if (r0 != 0) goto L84
            java.util.BitSet r0 = r2.allowedKeyManagement     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.get(r1)     // Catch: java.lang.Exception -> L76
            if (r0 != 0) goto L84
            java.lang.String[] r0 = r2.wepKeys     // Catch: java.lang.Exception -> L76
            r0 = r0[r10]     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L75
            return r3
        L75:
            return r10
        L76:
            r2 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "getmSecurity"
            r1[r10] = r0
            r1[r3] = r2
            java.lang.String r0 = "WifiObject"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miniapp.net.WifiObject.getSecurity():boolean");
    }

    public WifiObject(Context context) {
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        this.LIZ = bdpBpeaDeviceInfoService;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.LIZIZ = wifiManager;
        this.LIZJ = bdpBpeaDeviceInfoService.getConnectionInfo(wifiManager, "bpea-miniapp_wifiObject_getConnectionInfo");
    }
}
