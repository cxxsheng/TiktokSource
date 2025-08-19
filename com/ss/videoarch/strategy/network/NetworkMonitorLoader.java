package com.ss.videoarch.strategy.network;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes3.dex */
public class NetworkMonitorLoader {
    public static String TAG = "NetworkMonitorLoader";
    public static HashMap<String, ArrayList<String>> mFlavorReflection = new HashMap<>();

    public static class NetworkMonitorInstance {
        public static final NetworkMonitorLoader instance = new NetworkMonitorLoader();
        public static final INetworkMonitor monitor = (INetworkMonitor) NetworkMonitorLoader.LoadClass("full", "NetworkMonitor");
    }

    public static NetworkMonitorLoader inst() {
        return NetworkMonitorInstance.instance;
    }

    public static INetworkMonitor monitorInst() {
        return NetworkMonitorInstance.monitor;
    }

    public int getNetworkType() {
        INetworkMonitor iNetworkMonitor = NetworkMonitorInstance.monitor;
        if (iNetworkMonitor != null) {
            return iNetworkMonitor.getNetworkType();
        }
        return -1;
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList.add("com.ss.videoarch.strategy.base.NetworkMonitor");
        arrayList2.add("com.ss.videoarch.strategy.network.NetworkMonitor");
        mFlavorReflection.put("tob", arrayList);
        mFlavorReflection.put("full", arrayList2);
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Class] */
    public static Object LoadClass(String str, String str2) {
        try {
            ArrayList<String> arrayList = mFlavorReflection.get(str);
            Objects.requireNonNull(arrayList);
            ?? it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str3.contains(str2)) {
                    try {
                        it = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str3);
                        ClassLoader classLoader = it.getClassLoader();
                        if (classLoader == null) {
                            return null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, it.getName());
                        return it.newInstance();
                    } catch (ClassNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.NetworkMonitorLoader", "LoadClass", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.n.NetworkMonitorLoader", "LoadClass", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
