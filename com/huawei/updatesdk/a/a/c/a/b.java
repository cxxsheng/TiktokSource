package com.huawei.updatesdk.a.a.c.a;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.updatesdk.a.a.c.c;
import com.huawei.updatesdk.a.a.c.e;
import com.huawei.updatesdk.service.otaupdate.h;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class b {
    public static b a = new b();
    public static String d = null;
    public int b;
    public int c;

    public b() {
        int iA = a("ro.maple.enable", 0);
        int iA2 = a("persist.mygote.disable", 0);
        if (iA == 1 && iA2 != 1) {
            this.b = 1;
        }
        this.c = a("ro.build.version.ark", 0);
    }

    public static int a(String str, int i) {
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE), null, new Object[]{str, Integer.valueOf(i)})).intValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception | NoSuchMethodError e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("DeviceUtil", "Exception while getting system property: ", e);
            return i;
        }
    }

    public static String a() {
        try {
            Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx").getField("DISPLAY").get(null);
            return obj == null ? Build.DISPLAY : obj.toString();
        } catch (ClassNotFoundException unused) {
            return Build.DISPLAY;
        } catch (IllegalAccessException unused2) {
            return Build.DISPLAY;
        } catch (NoSuchFieldException unused3) {
            return Build.DISPLAY;
        } catch (Throwable unused4) {
            return Build.DISPLAY;
        }
    }

    public static String a(Context context) {
        DisplayMetrics displayMetricsJ = j(context);
        return displayMetricsJ != null ? String.valueOf(displayMetricsJ.densityDpi) : "";
    }

    public static String a(Context context, String str) {
        String strSynGetGrsUrl;
        String strC = h.a().c();
        if (TextUtils.isEmpty(strC)) {
            return str;
        }
        try {
            GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
            grsBaseInfo.setSerCountry(strC);
            strSynGetGrsUrl = new GrsClient(context, grsBaseInfo).synGetGrsUrl("com.huawei.updatesdk", "ROOT");
        } catch (Throwable unused) {
            strSynGetGrsUrl = null;
        }
        return TextUtils.isEmpty(strSynGetGrsUrl) ? str : strSynGetGrsUrl;
    }

    public static String a(String str, String str2) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, str2});
        } catch (ClassNotFoundException | NoSuchMethodException | Exception | NoSuchMethodError e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("DeviceUtil", "Exception while getting system property: ", e);
            return str2;
        }
    }

    public static List<String> a(List<String> list, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!a(str, strArr)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static boolean a(String str, String[] strArr) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (String str2 : strArr) {
            if (str2.startsWith("config.")) {
                i = 1;
            } else if (!str2.contains(".config.")) {
                i2++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config.");
            sb.append(str);
            if (str2.endsWith(StringBuilderCache.release(sb))) {
                i3++;
            }
        }
        return i + i2 == i3;
    }

    public static String b() {
        String language;
        String script;
        String country;
        Locale locale = Locale.getDefault();
        if (locale != null) {
            language = locale.getLanguage();
            script = locale.getScript();
            country = locale.getCountry();
        } else {
            language = "en";
            script = "";
            country = "US";
        }
        if (TextUtils.isEmpty(script)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(language);
            sb.append("_");
            sb.append(country);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(language);
        sb2.append("_");
        sb2.append(script);
        sb2.append("_");
        sb2.append(country);
        return StringBuilderCache.release(sb2);
    }

    public static String b(Context context) {
        if (d == null) {
            d = e.a(k(context), Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return d;
    }

    public static List<String> c(Context context) {
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        Configuration configuration = context.getResources().getConfiguration();
        if (i >= 24) {
            LocaleList locales = configuration.getLocales();
            for (int i2 = 0; i2 < locales.size(); i2++) {
                String language = locales.get(i2).getLanguage();
                if (!TextUtils.isEmpty(language) && !arrayList.contains(language)) {
                    arrayList.add(language);
                }
            }
        } else {
            arrayList.add(configuration.locale.getLanguage());
        }
        return arrayList;
    }

    public static String[] c() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return strArr == null ? new String[0] : strArr;
    }

    public static int d() {
        StringBuilder sb;
        String string;
        StringBuilder sb2;
        String string2;
        String strRelease;
        int iIntValue = 0;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.UserHandle");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("myUserId", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                return iIntValue;
            }
        } catch (ClassNotFoundException e) {
            sb2 = StringBuilderCache.get();
            sb2.append("get current uid ClassNotFoundException! ");
            string2 = e.toString();
            sb2.append(string2);
            strRelease = StringBuilderCache.release(sb2);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (IllegalAccessException e2) {
            sb = StringBuilderCache.get();
            sb.append("get current uid IllegalAccessException! ");
            string = e2.toString();
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (IllegalArgumentException e3) {
            sb2 = StringBuilderCache.get();
            sb2.append("get current uid IllegalArgumentException! ");
            string2 = e3.toString();
            sb2.append(string2);
            strRelease = StringBuilderCache.release(sb2);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (NoSuchMethodException e4) {
            sb2 = StringBuilderCache.get();
            sb2.append("get current uid NoSuchMethodException! ");
            string2 = e4.toString();
            sb2.append(string2);
            strRelease = StringBuilderCache.release(sb2);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (InvocationTargetException e5) {
            sb2 = StringBuilderCache.get();
            sb2.append("get current uid InvocationTargetException! ");
            string2 = e5.toString();
            sb2.append(string2);
            strRelease = StringBuilderCache.release(sb2);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (Exception e6) {
            sb = StringBuilderCache.get();
            sb.append("get current uid IllegalAccessException! ");
            string = e6.toString();
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        } catch (Throwable th) {
            sb = StringBuilderCache.get();
            sb.append("get current uid IllegalAccessException! ");
            string = th.toString();
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", strRelease);
            return iIntValue;
        }
        return iIntValue;
    }

    public static String d(Context context) {
        DisplayMetrics displayMetricsJ = j(context);
        if (displayMetricsJ == null) {
            return "";
        }
        String strValueOf = String.valueOf(displayMetricsJ.widthPixels);
        String strValueOf2 = String.valueOf(displayMetricsJ.heightPixels);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append("_");
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    public static String e() {
        return Build.VERSION.RELEASE.trim();
    }

    public static boolean e(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.google.android.gsf.login", 16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.google.android.gsf", 16);
            return (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.google.android.gms", 16).applicationInfo.flags & 1) != 0;
        } catch (Exception e) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("DeviceUtil", e.getMessage());
            return false;
        }
    }

    public static int f(Context context) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 16).versionCode);
            sb.append("");
            return Integer.parseInt(StringBuilderCache.release(sb));
        } catch (Exception unused) {
            return 1;
        }
    }

    public static b f() {
        return a;
    }

    public static String g(Context context) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.huawei.appmarket", 16).versionName);
            sb.append("");
            return StringBuilderCache.release(sb);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String h(Context context) {
        String strG = g(context);
        int i = 0;
        int i2 = 0;
        while (i < strG.length() && i2 < 3) {
            if (strG.charAt(i) == '.') {
                i2++;
            }
            i++;
        }
        return 3 == i2 ? strG.substring(0, i - 1) : strG;
    }

    public static String i(Context context) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 16).versionName);
            sb.append("");
            return StringBuilderCache.release(sb);
        } catch (Exception unused) {
            return null;
        }
    }

    public static DisplayMetrics j(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager) || (windowManager = (WindowManager) systemService) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static List<String> k(Context context) {
        ArrayList arrayList = new ArrayList();
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        if (systemAvailableFeatures != null) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                String str = featureInfo.name;
                if (str != null) {
                    arrayList.add(c.a(str));
                }
            }
        }
        return arrayList;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }
}
