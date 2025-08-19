package com.huawei.hms.hatool;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public abstract class f {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static Object a(Class cls, String str, Class[] clsArr, Object[] objArr) throws a {
        String str2;
        if (cls == null) {
            throw new a("class is null in invokeStaticFun");
        }
        if (clsArr == null) {
            if (objArr != null) {
                throw new a("paramsType is null, but params is not null");
            }
        } else {
            if (objArr == null) {
                throw new a("paramsType or params should be same");
            }
            if (clsArr.length != objArr.length) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("paramsType len:");
                sb.append(clsArr.length);
                sb.append(" should equal params.len:");
                sb.append(objArr.length);
                throw new a(StringBuilderCache.release(sb));
            }
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod(str, clsArr), null, objArr);
            } catch (IllegalAccessException unused) {
                str2 = "invokeStaticFun(): method invoke Exception!";
                y.f("hmsSdk", str2);
                return null;
            } catch (IllegalArgumentException unused2) {
                str2 = "invokeStaticFun(): Illegal Argument!";
                y.f("hmsSdk", str2);
                return null;
            } catch (InvocationTargetException unused3) {
                str2 = "invokeStaticFun(): Invocation Target Exception!";
                y.f("hmsSdk", str2);
                return null;
            }
        } catch (NoSuchMethodException unused4) {
            y.f("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
            return null;
        }
    }

    public static Object a(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        try {
            return a(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2, clsArr, objArr);
        } catch (a unused) {
            str3 = "invokeStaticFun(): Static function call Exception ";
            y.f("hmsSdk", str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun() Not found class!";
            y.f("hmsSdk", str3);
            return null;
        }
    }

    public static String a() {
        return a("ro.build.version.emui", "");
    }

    public static String a(Context context) {
        return context == null ? "" : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "android_id");
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String strA = a("android.os.SystemProperties", str, str2);
        return TextUtils.isEmpty(strA) ? a("com.huawei.android.os.SystemPropertiesEx", str, str2) : strA;
    }

    public static String a(String str, String str2, String str3) {
        Object objA = a(str, FetchV3Method.METHOD_GET, new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return objA != null ? (String) objA : str3;
    }

    public static String b() {
        String strA = a("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemPropertiesEx: get rom_ver: ");
        sb.append(strA);
        y.c("hmsSdk", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String str = Build.DISPLAY;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SystemProperties: get rom_ver: ");
        sb2.append(str);
        y.c("hmsSdk", StringBuilderCache.release(sb2));
        return str;
    }

    public static String b(Context context) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null && (obj = bundle.get("CHANNEL")) != null) {
                String string = obj.toString();
                if (string.length() <= 256) {
                    return string;
                }
            }
            return "Unknown";
        } catch (PackageManager.NameNotFoundException unused) {
            y.f("hmsSdk", "getChannel(): The packageName is not correct!");
            return "Unknown";
        }
    }

    public static String c(Context context) {
        return context == null ? "" : context.getPackageName();
    }

    public static String d(Context context) {
        String str = "";
        if (context == null) {
            return "";
        }
        try {
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), c(context), 16384).versionName;
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            y.f("hmsSdk", "getVersion(): The package name is not correct!");
            return str;
        }
    }
}
