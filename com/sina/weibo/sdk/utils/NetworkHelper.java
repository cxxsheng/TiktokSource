package com.sina.weibo.sdk.utils;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class NetworkHelper {
    public static boolean hasInternetPermission(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    public static String generateUA(Context context) {
        StringBuilder sb = new StringBuilder("Android__weibo__sdk__");
        try {
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 16).versionName.replaceAll("\\s+", "_"));
        } catch (Exception unused) {
            sb.append("unknown");
        }
        return sb.toString();
    }
}
