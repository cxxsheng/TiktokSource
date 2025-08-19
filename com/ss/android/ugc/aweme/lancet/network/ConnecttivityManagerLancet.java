package com.ss.android.ugc.aweme.lancet.network;

import X.C709802j7;
import android.net.Network;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.NetInfoOptAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptPlusAB;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ConnecttivityManagerLancet {
    public static Network network;
    public static NetworkInfo networkInfo;
    public static NetworkInfo networkInfoFallback;

    public static NetworkInfo get() {
        NetworkInfo networkInfo2;
        if (networkInfoFallback != null && NetInfoOptAB.INSTANCE.optNetworkErrorFallback()) {
            return networkInfoFallback;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.net.NetworkInfo");
            Class<?> cls = Integer.TYPE;
            networkInfo2 = (NetworkInfo) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(cls, cls, String.class, String.class).newInstance(1, 0, "CONNECTED", "CONNECTED");
        } catch (Exception e) {
            e = e;
            networkInfo2 = null;
        }
        try {
            if (NetInfoOptAB.INSTANCE.optNetworkErrorFallback()) {
                networkInfoFallback = networkInfo2;
                return networkInfo2;
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.con13", "g", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return networkInfo2;
        }
        return networkInfo2;
    }

    public Network getActiveNetwork() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.con13", "gact2net", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        if (IPCOpt.optNetwork() && IPCLiveOptAB.INSTANCE.optGetActiveNetwork()) {
            if (!C709802j7.LIZIZ() && !NetInfoOptAB.INSTANCE.supportSubProcess()) {
                return (Network) Origin.call();
            }
            if (!IPCOpt.isNetworkCacheAvailable()) {
                network = null;
                return (Network) Origin.call();
            }
            if (network == null) {
                Network network2 = (Network) Origin.call();
                network = network2;
                return network2;
            }
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("cm_network", ((Network) Origin.call()).toString(), network.toString());
            }
            return network;
        }
        return (Network) Origin.call();
    }

    public NetworkInfo getActiveNetworkInfo() {
        try {
            if (!IPCOpt.optNetwork()) {
                return (NetworkInfo) Origin.call();
            }
            if (!C709802j7.LIZIZ() && !NetInfoOptAB.INSTANCE.supportSubProcess()) {
                return (NetworkInfo) Origin.call();
            }
            if (!IPCOpt.isNetworkCacheAvailable()) {
                networkInfo = null;
                return (NetworkInfo) Origin.call();
            }
            NetworkInfo networkInfo2 = networkInfo;
            if (networkInfo2 != null && networkInfo2.isConnected()) {
                NetInfoOptPlusAB netInfoOptPlusAB = NetInfoOptPlusAB.INSTANCE;
                if (!netInfoOptPlusAB.enhanceNoNetJudge() || networkInfo.isAvailable()) {
                    if (IPCOpt.needCheck()) {
                        IPCOpt.compareOpt("cm_net_info", ((NetworkInfo) Origin.call()).toString(), networkInfo.toString());
                    }
                    if (netInfoOptPlusAB.enableLog()) {
                        ALog.i("ConnectivityLancet", "hit cache: isAvailable  " + networkInfo.isAvailable() + " , isConnected " + networkInfo.isConnected());
                    }
                    return networkInfo;
                }
            }
            NetworkInfo networkInfo3 = (NetworkInfo) Origin.call();
            networkInfo = networkInfo3;
            return networkInfo3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.con13", "gact2neti", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return get();
        }
    }

    public NetworkInfo getNetworkInfo(int i) {
        try {
            return (NetworkInfo) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.con13", "gneti", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return get();
        }
    }

    public NetworkInfo getNetworkInfo(Network network2) {
        try {
            return (NetworkInfo) Origin.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.con13", "gneti", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return get();
        }
    }
}
