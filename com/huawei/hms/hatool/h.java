package com.huawei.hms.hatool;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class h {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r0, java.lang.String r1) {
        /*
            switch(r0) {
                case 1: goto L21;
                case 2: goto L21;
                case 3: goto L1b;
                case 4: goto L21;
                case 5: goto L1b;
                case 6: goto L1b;
                case 7: goto L21;
                case 8: goto L1b;
                case 9: goto L1b;
                case 10: goto L1b;
                case 11: goto L21;
                case 12: goto L1b;
                case 13: goto L1e;
                case 14: goto L1b;
                case 15: goto L1b;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "TD-SCDMA"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "WCDMA"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "CDMA2000"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L1d
        L1b:
            java.lang.String r1 = "3G"
        L1d:
            return r1
        L1e:
            java.lang.String r1 = "4G"
            return r1
        L21:
            java.lang.String r1 = "2G"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.hatool.h.a(int, java.lang.String):java.lang.String");
    }

    public static String a(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            y.f("hmsSdk", "not have network state phone permission!");
            return "";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
            return "";
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
            return "WIFI";
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 0) {
            String subtypeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtypeName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Network getSubtypeName : ");
            sb.append(subtypeName);
            y.c("hmsSdk", StringBuilderCache.release(sb));
            return a(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype(), subtypeName);
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 16) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type name = ");
            sb2.append("COMPANION_PROXY");
            y.f("hmsSdk", StringBuilderCache.release(sb2));
            return "COMPANION_PROXY";
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 9) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("type name = ");
            sb3.append("ETHERNET");
            y.c("hmsSdk", StringBuilderCache.release(sb3));
            return "ETHERNET";
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("type name = ");
        sb4.append(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType());
        y.c("hmsSdk", StringBuilderCache.release(sb4));
        return "OTHER_NETWORK_TYPE";
    }
}
