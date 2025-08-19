package com.bytedance.sdk.openadsdk.api.plugin.fo;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class b {
    public static int fo(Context context) {
        int iZ = z(context);
        if (iZ != 1) {
            if (iZ == 4) {
                return 1;
            }
            if (iZ == 5) {
                return 4;
            }
            if (iZ == 6) {
                return 6;
            }
            return iZ;
        }
        return 0;
    }

    public static boolean yv(Context context) {
        ConnectivityManager connectivityManager;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.fo.b", "yv", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (connectivityManager == null) {
            return false;
        }
        for (NetworkInfo networkInfo : connectivityManager.getAllNetworkInfo()) {
            if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                return true;
            }
        }
        return false;
    }

    public static int z(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.fo.b", "z", "java/lang/Throwable", ProfileManager.VERSION);
            return 1;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            if (type != 0) {
                if (type != 1) {
                    return 1;
                }
                return 4;
            }
            switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) context.getSystemService("phone"))) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    return 3;
                case 13:
                case 18:
                case 19:
                    return 5;
                case 20:
                    return 6;
                default:
                    String subtypeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtypeName();
                    if (TextUtils.isEmpty(subtypeName)) {
                        return 1;
                    }
                    if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA")) {
                        if (!subtypeName.equalsIgnoreCase("CDMA2000")) {
                            return 1;
                        }
                    }
                    return 3;
            }
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.fo.b", "z", "java/lang/Throwable", ProfileManager.VERSION);
            return 1;
        }
        return 0;
    }
}
