package com.bytedance.bdp.appbase.base.utils;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class NetInfoUtil {
    public static int getWifiSignalLevel(int i) {
        if (i > 0) {
            return 0;
        }
        if (i >= -50) {
            return 4;
        }
        if (i >= -50) {
            return 0;
        }
        if (i >= -70) {
            return 3;
        }
        if (i >= -70) {
            return 0;
        }
        if (i >= -80) {
            return 2;
        }
        return i >= -100 ? 1 : 0;
    }

    public static int getWifiSignal(Context context) {
        int rssi = 0;
        try {
            WifiInfo connectionInfo = ((BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class)).getConnectionInfo((WifiManager) context.getApplicationContext().getSystemService("wifi"), "bpea-bdp_NetInfoUtil_getWifiSignal_getConnectionInfo");
            if (connectionInfo != null) {
                rssi = connectionInfo.getRssi();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ut.net57", "gwifsig1", "java/lang/Throwable", ProfileManager.VERSION);
            Object[] objArr = new Object[1];
            objArr[rssi] = th;
            BdpLogger.e("NetInfoUtil", objArr);
        }
        return getWifiSignalLevel(rssi);
    }
}
