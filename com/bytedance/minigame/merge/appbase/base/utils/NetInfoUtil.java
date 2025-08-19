package com.bytedance.minigame.merge.appbase.base.utils;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes3.dex */
public class NetInfoUtil {
    public static int getWifiSignal(Context context) {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager != null && (connectionInfo = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate().getConnectionInfo(wifiManager, PrivacyTokenUtil.INSTANCE.getDevInfoToken("de.wifi.sdk"))) != null) {
                int rssi = connectionInfo.getRssi();
                if (rssi <= 0) {
                    if (rssi < -50) {
                        if (rssi < -50) {
                            if (rssi >= -70) {
                                return 3;
                            }
                            if (rssi < -70) {
                                if (rssi >= -80) {
                                    return 2;
                                }
                                if (rssi >= -100) {
                                    return 1;
                                }
                                return 0;
                            }
                            return 0;
                        }
                        return 0;
                    }
                    return 4;
                }
                return 0;
            }
            return 4;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.net57", "gwifsig1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("NetInfoUtil", e);
            return 4;
        }
    }
}
