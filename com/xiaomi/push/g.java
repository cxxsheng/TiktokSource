package com.xiaomi.push;

import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public class g {
    public static a a;

    public interface a {
        Map<String, String> a(Context context, String str);

        /* renamed from: a, reason: collision with other method in class */
        boolean m1533a(Context context, String str);

        boolean b(Context context, String str);
    }

    /* renamed from: com_xiaomi_push_g_-1726359788_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m1524xd8ab7a83(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1726359788);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_xiaomi_push_g_880734253_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(880734253);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public enum b {
        UNKNOWN(0),
        ALLOWED(1),
        NOT_ALLOWED(2);


        /* renamed from: a, reason: collision with other field name */
        public final int f588a;

        public int a() {
            return this.f588a;
        }

        b(int i) {
            this.f588a = i;
        }
    }

    public static int a(Context context, String str) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 16384);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int a(Context context) {
        Bundle bundle;
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), "com.android.systemui", 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo == null || (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt("SupportForPushVersionCode");
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static ApplicationInfo m1525a(Context context, String str) {
        if (str.equals(context.getPackageName())) {
            return context.getApplicationInfo();
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found app info ");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return null;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Drawable m1526a(Context context, String str) {
        ApplicationInfo applicationInfoM1525a = m1525a(context, str);
        Drawable drawableLoadIcon = null;
        if (applicationInfoM1525a != null) {
            try {
                drawableLoadIcon = applicationInfoM1525a.loadIcon(context.getPackageManager());
                if (drawableLoadIcon == null) {
                    drawableLoadIcon = applicationInfoM1525a.loadLogo(context.getPackageManager());
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get app icon drawable failed, ");
                sb.append(e);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        }
        return drawableLoadIcon == null ? new ColorDrawable(0) : drawableLoadIcon;
    }

    public static String a() {
        String processName;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            processName = (String) av.a("android.app.ActivityThread", "currentProcessName", new Object[0]);
        }
        if (!TextUtils.isEmpty(processName)) {
            return processName;
        }
        return "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1529a(Context context) {
        String strA = a();
        if (!TextUtils.isEmpty(strA) && context != null) {
            return strA.equals(context.getPackageName());
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Map<String, String> m1528a(Context context, String str) {
        a aVar = a;
        if (aVar == null) {
            return null;
        }
        return aVar.a(context, str);
    }

    public static int b(Context context, String str) {
        ApplicationInfo applicationInfoM1525a = m1525a(context, str);
        if (applicationInfoM1525a != null) {
            int i = applicationInfoM1525a.icon;
            if (i == 0) {
                return applicationInfoM1525a.logo;
            }
            return i;
        }
        return 0;
    }

    public static boolean c(Context context, String str) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1532b(Context context, String str) {
        a aVar = a;
        if (aVar != null && aVar.b(context, str)) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static String m1531b(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (applicationInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo) != null) {
                return packageManager.getApplicationLabel(applicationInfo).toString();
            }
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return str;
        }
    }

    public static boolean d(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (Settings.Secure.getInt(context.getContentResolver(), "freeform_window_state", -1) >= 0) {
                    return str.equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "freeform_package_name"));
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    public static b a(Context context, ApplicationInfo applicationInfo) {
        Object systemService;
        Boolean boolValueOf;
        int i = Build.VERSION.SDK_INT;
        if (applicationInfo != null && i >= 24) {
            try {
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("are notifications enabled error ");
                sb.append(e);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
            if (m1524xd8ab7a83(applicationInfo).equals(context.getPackageName())) {
                boolValueOf = Boolean.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
            } else {
                if (i >= 29) {
                    systemService = av.a(context.getSystemService("notification"), "getService", new Object[0]);
                } else {
                    systemService = context.getSystemService("security");
                }
                if (systemService != null) {
                    boolValueOf = (Boolean) av.b(systemService, "areNotificationsEnabledForPackage", m1524xd8ab7a83(applicationInfo), Integer.valueOf(applicationInfo.uid));
                }
                return b.UNKNOWN;
            }
            if (boolValueOf != null) {
                if (boolValueOf.booleanValue()) {
                    return b.ALLOWED;
                }
                return b.NOT_ALLOWED;
            }
            return b.UNKNOWN;
        }
        return b.UNKNOWN;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1530a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (!j.m1702a()) {
            return context.getPackageName().equals(str);
        }
        a aVar = a;
        if (aVar == null || !aVar.m1533a(context, str)) {
            return false;
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1527a(Context context, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 16384);
        } catch (Exception unused) {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
        }
        return "1.0";
    }

    public static void a(Context context, ApplicationInfo applicationInfo, boolean z) {
        Object systemService;
        int i = Build.VERSION.SDK_INT;
        if (b.ALLOWED != a(context, applicationInfo)) {
            try {
                if (i >= 29) {
                    systemService = av.a(context.getSystemService("notification"), "getService", new Object[0]);
                } else {
                    systemService = context.getSystemService("security");
                }
                if (systemService != null) {
                    av.b(systemService, "setNotificationsEnabledForPackage", com_xiaomi_push_g_880734253_android_content_pm_ApplicationInfo_packageName(applicationInfo), Integer.valueOf(applicationInfo.uid), Boolean.valueOf(z));
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set notifications enabled error ");
                sb.append(e);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        }
    }

    public static b a(Context context, String str, boolean z) {
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        b bVarA;
        b bVar;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (str.equals(context.getPackageName())) {
                    applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = context.getApplicationInfo();
                } else {
                    applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 0);
                }
                bVarA = a(context, applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
                bVar = b.UNKNOWN;
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get app op error ");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
            if (bVarA != bVar) {
                return bVarA;
            }
            Integer num = (Integer) av.a((Class<? extends Object>) AppOpsManager.class, NotificationManagerCompat.OP_POST_NOTIFICATION);
            if (num == null) {
                return bVar;
            }
            Integer num2 = (Integer) av.a(context.getSystemService("appops"), "checkOpNoThrow", num, Integer.valueOf(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.uid), str);
            int i = (Integer) av.a((Class<? extends Object>) AppOpsManager.class, "MODE_ALLOWED");
            int i2 = (Integer) av.a((Class<? extends Object>) AppOpsManager.class, "MODE_IGNORED");
            com.xiaomi.channel.commonutils.logger.b.b(String.format("get app mode %s|%s|%s", num2, i, i2));
            if (i == null) {
                i = 0;
            }
            if (i2 == null) {
                i2 = 1;
            }
            if (num2 != null) {
                if (z) {
                    if (!num2.equals(i2)) {
                        return b.ALLOWED;
                    }
                    return b.NOT_ALLOWED;
                }
                if (num2.equals(i)) {
                    return b.ALLOWED;
                }
                return b.NOT_ALLOWED;
            }
            return b.UNKNOWN;
        }
        return b.UNKNOWN;
    }
}
