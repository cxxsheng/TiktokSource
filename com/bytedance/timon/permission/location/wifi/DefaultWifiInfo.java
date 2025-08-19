package com.bytedance.timon.permission.location.wifi;

import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;

/* loaded from: classes41.dex */
public final class DefaultWifiInfo extends WifiInfo {
    @Override // android.net.wifi.WifiInfo
    public final String getBSSID() {
        return "02:00:00:00:00:00";
    }

    @Override // android.net.wifi.WifiInfo
    public final int getRxLinkSpeedMbps() {
        return -1;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getTxLinkSpeedMbps() {
        return -1;
    }

    @Override // android.net.wifi.WifiInfo
    public final SupplicantState getSupplicantState() {
        return SupplicantState.DISCONNECTED;
    }
}
