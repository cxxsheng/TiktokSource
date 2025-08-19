package com.heytap.mcssdk.utils;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.PushService;

/* loaded from: classes43.dex */
public class Utils {
    public static String getString(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i : iArr) {
            sb.append((char) i);
        }
        return sb.toString();
    }

    public static int getVersionCode(Context context) {
        int i = 0;
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionCode;
            return i;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersionCode--Exception:");
            sb.append(e.getMessage());
            d.b(StringBuilderCache.release(sb));
            return i;
        }
    }

    public static int getVersionCode(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0).versionCode;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersionCode--Exception:");
            sb.append(e.getMessage());
            d.b(StringBuilderCache.release(sb));
            return 0;
        }
    }

    public static String getVersionName(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersionName--Exception:");
            sb.append(e.getMessage());
            d.b(StringBuilderCache.release(sb));
            return "0";
        }
    }

    public static String getVersionName(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0).versionName;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersionName--Exception:");
            sb.append(e.getMessage());
            d.b(StringBuilderCache.release(sb));
            return null;
        }
    }

    public static boolean isExistPackage(Context context, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isExistPackage NameNotFoundException:");
            sb.append(e.getMessage());
            d.e(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean isSupportPush(Context context, String str, String str2) {
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        try {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128);
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSupportPush NameNotFoundException:");
            sb.append(e.getMessage());
            d.e(StringBuilderCache.release(sb));
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        }
        return applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getBoolean(str2, false);
    }

    public static boolean isSupportPushByClient(Context context) {
        return PushService.getInstance().isSupportPushByClient(context);
    }

    public static int parseInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            d.e(O.C("parseInt--NumberFormatException", e.getMessage()));
            return -1;
        }
    }
}
