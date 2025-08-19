package com.ss.android.ugc.aweme.shortvideo.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public final class NetUtils {
    public static String LIZ(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2009324056);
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

    public static boolean LIZIZ(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo;
        if (context == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"), 0)) == null) {
            return false;
        }
        return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isAvailable();
    }

    public static boolean LIZLLL(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo;
        if (context != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"), 1)) != null) {
            return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isAvailable();
        }
        return false;
    }

    public static boolean LIZJ(Context context) {
        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
        if (allNetworkInfo != null) {
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
        }
        return false;
    }
}
