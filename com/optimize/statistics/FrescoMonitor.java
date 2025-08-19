package com.optimize.statistics;

import X.InterfaceC1489680ol9;
import X.InterfaceC1886820z5h;
import X.InterfaceC1886870z5m;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class FrescoMonitor {
    public static final List<ImageTraceListener> LIZ = new ArrayList();
    public static final List<InterfaceC1886870z5m> LIZIZ = new ArrayList();
    public static final List<InterfaceC1886820z5h> LIZJ = new ArrayList();
    public static final List<InterfaceC1489680ol9> LIZLLL = new ArrayList();
    public static final List<IMonitorHookV2> LJ = new ArrayList();
    public static boolean LJFF = false;
    public static boolean LJI = false;
    public static boolean LJII = true;
    public static Context LJIIIIZZ;

    public static void LIZ(ImageTraceListener imageTraceListener) {
        ((ArrayList) LIZ).add(imageTraceListener);
    }

    public static void addMonitorHookV2(IMonitorHookV2 iMonitorHookV2) {
        List<IMonitorHookV2> list = LJ;
        synchronized (list) {
            ((ArrayList) list).add(iMonitorHookV2);
        }
    }

    public static void removeMonitorHookV2(IMonitorHookV2 iMonitorHookV2) {
        List<IMonitorHookV2> list = LJ;
        synchronized (list) {
            ((ArrayList) list).remove(iMonitorHookV2);
        }
    }

    public static void LIZIZ(boolean z, String str, JSONObject jSONObject) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        if (!z) {
            Context context = LJIIIIZZ;
            if (context != null) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null) {
                        if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            if (MonitorUtils.getLogTypeSwitch("image_monitor_error_v2")) {
                MonitorUtils.monitorCommonLog("image_monitor_error_v2", jSONObject);
            }
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ImageTraceListener imageTraceListener = (ImageTraceListener) it.next();
            if (imageTraceListener != null) {
                imageTraceListener.onImageLoaded(z, str, jSONObject);
            }
        }
    }
}
