package com.bytedance.bdlocation.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.entity.NetworkAbilityEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes41.dex */
public class NetworkUtil {
    public final int[] netCapabilities = {11, 15, 29, 32};
    public final int[] netTransports = {5, 1, 4, 6, 3, 0, 2, 8, 9};

    public static boolean checkVPN(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
            if (networkCapabilities != null) {
                return networkCapabilities.hasTransport(4);
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.net20", "checkVPN", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean isWifiProxy(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            int i = Integer.parseInt(property2);
            if (TextUtils.isEmpty(property) || i == -1) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.net20", "isWifiProxy", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public NetworkAbilityEntity getNetworkAbility(Context context) {
        if (context == null) {
            return null;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
            if (networkCapabilities != null) {
                NetworkAbilityEntity networkAbilityEntity = new NetworkAbilityEntity();
                int iMax = Math.max(this.netCapabilities.length, this.netTransports.length);
                for (int i = 0; i < iMax; i++) {
                    int[] iArr = this.netCapabilities;
                    if (iArr.length > i && networkCapabilities.hasCapability(iArr[i])) {
                        networkAbilityEntity.addNetCapability(this.netCapabilities[i]);
                    }
                    int[] iArr2 = this.netTransports;
                    if (iArr2.length > i && networkCapabilities.hasTransport(iArr2[i])) {
                        networkAbilityEntity.addNetTransport(this.netTransports[i]);
                    }
                }
                return networkAbilityEntity;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.net20", "getNetworkAbility", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }
}
