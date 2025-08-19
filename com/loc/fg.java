package com.loc;

import android.net.wifi.WifiInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;

/* loaded from: classes41.dex */
public final class fg {
    public static String a(WifiInfo wifiInfo) {
        if (wifiInfo == null) {
            return null;
        }
        return DeviceInfoProxy.getBSSID(wifiInfo, TokenCert.with("bpea-auto_create_com_loc_fg_a_android_net_wifi_WifiInfo_getBSSID"));
    }

    public static String b(WifiInfo wifiInfo) {
        if (wifiInfo == null) {
            return null;
        }
        return DeviceInfoProxy.getSSID(wifiInfo, TokenCert.with("bpea-auto_create_com_loc_fg_b_android_net_wifi_WifiInfo_getSSID"));
    }

    public static int c(WifiInfo wifiInfo) {
        if (wifiInfo == null) {
            return -1;
        }
        return wifiInfo.getRssi();
    }
}
