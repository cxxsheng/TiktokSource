package com.huawei.updatesdk.service.e;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class c {
    public static Integer a;
    public static boolean b;
    public static boolean c;
    public static Field d;

    public enum a {
        NOT_INSTALLED,
        INSTALLED,
        INSTALLED_LOWCODE
    }

    public static PackageInfo a(String str, Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found: ");
            sb.append(str);
            com.huawei.updatesdk.a.a.b.a.a.a.d("PackageUtils", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static a a(Context context) {
        a aVar = a.NOT_INSTALLED;
        if (context == null) {
            return aVar;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.huawei.appmarket", 0);
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null ? packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode < 70203000 ? a.INSTALLED_LOWCODE : a.INSTALLED : aVar;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInstallByPackage Exception:");
            sb.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.b("PackageUtils", StringBuilderCache.release(sb));
            return aVar;
        }
    }

    public static Integer a() {
        String string;
        StringBuilder sb;
        String string2;
        if (b) {
            return a;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.pm.PackageParser");
            a = Integer.valueOf(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("PARSE_IS_REMOVABLE_PREINSTALLED_APK").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName));
        } catch (ClassNotFoundException e) {
            sb = new StringBuilder("isDelApp error ClassNotFoundException:");
            string2 = e.toString();
            sb.append(string2);
            string = sb.toString();
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", string);
            b = true;
            return a;
        } catch (IllegalAccessException e2) {
            sb = new StringBuilder("isDelApp error IllegalAccessException:");
            string2 = e2.toString();
            sb.append(string2);
            string = sb.toString();
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", string);
            b = true;
            return a;
        } catch (IllegalArgumentException e3) {
            sb = new StringBuilder("isDelApp error IllegalArgumentException:");
            string2 = e3.toString();
            sb.append(string2);
            string = sb.toString();
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", string);
            b = true;
            return a;
        } catch (NoSuchFieldException e4) {
            sb = new StringBuilder("isDelApp error NoSuchFieldException:");
            string2 = e4.toString();
            sb.append(string2);
            string = sb.toString();
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", string);
            b = true;
            return a;
        } catch (Exception e5) {
            string = e5.toString();
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", string);
            b = true;
            return a;
        }
        b = true;
        return a;
    }

    public static boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) != null;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isAppInstalled NameNotFoundException:");
                sb.append(e.toString());
                com.huawei.updatesdk.a.a.b.a.a.a.b("PackageUtils", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\.)+[\\\\/]+").matcher(str).find()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
        }
        com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", "remov APK fail. the apk path is not valid");
        return false;
    }

    public static int b(String str) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(com.huawei.updatesdk.a.b.a.a.a().b().getPackageManager(), str, 128);
            return (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || (applicationInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.huawei.maple.flag")) ? 0 : 1;
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMapleStatus not found: ");
            sb.append(str);
            com.huawei.updatesdk.a.a.b.a.a.a.d("PackageUtils", StringBuilderCache.release(sb));
            return 0;
        }
    }

    public static Field b() {
        if (c) {
            return d;
        }
        try {
            d = ApplicationInfo.class.getField("hwFlags");
        } catch (NoSuchFieldException unused) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("PackageUtils", "can not find hwFlags");
        }
        c = true;
        return d;
    }

    public static boolean b(Context context) {
        return d(context) > 90000000;
    }

    public static boolean c() {
        return com_huawei_updatesdk_service_e_c_179398691_android_content_ContextWrapper_checkSelfPermission(new ContextWrapper(com.huawei.updatesdk.a.b.a.a.a().b()), "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static boolean c(Context context) {
        return d(context) > 100200000;
    }

    public static int com_huawei_updatesdk_service_e_c_179398691_android_content_ContextWrapper_checkSelfPermission(ContextWrapper contextWrapper, String str) {
        if (HeliosOptimize.shouldSkip(102608, contextWrapper)) {
            return contextWrapper.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, contextWrapper, objArr)) {
            return contextWrapper.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(179398691));
        extraInfo.setHashTokenValue(179398691);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/ContextWrapper", "checkSelfPermission", contextWrapper, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contextWrapper.checkSelfPermission(str);
    }

    public static int d(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.huawei.appmarket", 0).versionCode;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInstallByPackage Exception:");
            sb.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.b("PackageUtils", StringBuilderCache.release(sb));
            return 0;
        }
    }
}
