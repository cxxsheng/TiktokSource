package com.ss.videoarch.strategy.network;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;

/* loaded from: classes3.dex */
public class NetworkMonitor implements INetworkMonitor {
    @Override // com.ss.videoarch.strategy.network.INetworkMonitor
    public int getNetworkType() {
        BaseLogInfo.inst();
        return SDKMonitorUtils.getInstance(BaseLogInfo.REAL_SDK_APP_ID).getNetWorkType();
    }

    @Override // com.ss.videoarch.strategy.network.INetworkMonitor
    public String getStringNetworkType() {
        String str;
        int networkType = getNetworkType();
        if (networkType != 1) {
            if (networkType != 2) {
                if (networkType != 3) {
                    if (networkType != 4) {
                        if (networkType != 5) {
                            str = "NONE";
                        } else {
                            str = "4g";
                        }
                    } else {
                        str = "wifi";
                    }
                } else {
                    str = "3g";
                }
            } else {
                str = "2g";
            }
        } else {
            str = "mobile";
        }
        return str.toUpperCase();
    }
}
