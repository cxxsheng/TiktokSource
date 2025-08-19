package com.ss.android.ad.splash.utils;

import X.C18WZ;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes40.dex */
public final class NetworkUtils {
    public static boolean LIZIZ(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static int LIZ(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return 16;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            if (1 == type) {
                return 1;
            }
            if (type != 0) {
                return 16;
            }
            int networkType = C18WZ.LIZJ().getNetworkType((TelephonyManager) context.getSystemService("phone"));
            if (networkType != 3) {
                if (networkType != 20) {
                    if (networkType == 5 || networkType == 6) {
                        return 4;
                    }
                    switch (networkType) {
                        case 8:
                        case 9:
                        case 10:
                            return 4;
                        default:
                            switch (networkType) {
                                case 12:
                                case 14:
                                case 15:
                                    return 4;
                                case 13:
                                    return 2;
                                default:
                                    return 16;
                            }
                    }
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
                    return 16;
                }
                return 32;
            }
            return 4;
        }
        return 0;
    }
}
