package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class NetworkUtils {

    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static int getNetworkState(Context context) {
        boolean zIsNetworkAvailable = isNetworkAvailable(context);
        NetworkType networkType = getNetworkType(context);
        if (!zIsNetworkAvailable) {
            return 2;
        }
        if (NetworkType.WIFI == networkType) {
            return 3;
        }
        if (NetworkType.NONE != networkType) {
            return 4;
        }
        return 1;
    }

    public static boolean isNetworkAvailable(Context context) {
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
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static NetworkType getNetworkType(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager == null) {
                        return NetworkType.MOBILE;
                    }
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 3 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 5 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 6 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 8 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 9 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 10 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 12 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 14 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) != 15) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager) == 13) {
                            return NetworkType.MOBILE_4G;
                        }
                        return NetworkType.MOBILE;
                    }
                    return NetworkType.MOBILE_3G;
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }
}
