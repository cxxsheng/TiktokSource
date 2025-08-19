package com.ss.bduploader.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class NetUtils {
    /* renamed from: com_ss_bduploader_net_NetUtils_-209502136_android_net_NetworkInfo_getExtraInfo, reason: not valid java name */
    public static String m1009x73de2ad6(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-209502136);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    public static String getNetExtraInfo(Context context) {
        try {
            NetworkInfo networkInfo = getNetworkInfo(context);
            if (networkInfo == null || !networkInfo.isAvailable()) {
                return null;
            }
            return m1009x73de2ad6(networkInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.ne.NetUtils", "getNetExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static int getNetType(Context context) {
        try {
            NetworkInfo networkInfo = getNetworkInfo(context);
            if (networkInfo == null || !networkInfo.isAvailable()) {
                return -1;
            }
            return networkInfo.getType();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.ne.NetUtils", "getNetType", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.bdu.ne.NetUtils", "gneti", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
