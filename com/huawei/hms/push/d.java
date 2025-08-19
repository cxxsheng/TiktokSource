package com.huawei.hms.push;

import O.O;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.support.log.HMSLog;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public class d {
    public static boolean c() {
        return true;
    }

    /* renamed from: com_huawei_hms_push_d_-2053709566_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m707xb8842a9a(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2053709566);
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

    /* renamed from: com_huawei_hms_push_d_-2053709566_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m708xff5922cf(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-2053709566);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static boolean f() {
        return true;
    }

    public static int b() {
        if (c()) {
            return 67108864;
        }
        return 134217728;
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return false;
    }

    public static int a() {
        if (d()) {
            return 603979776;
        }
        return 536870912;
    }

    public static boolean a(Context context) {
        return HuaweiApiAvailability.SERVICES_PACKAGE.equals(context.getPackageName());
    }

    public static long a(String str) {
        if (str == null) {
            str = "";
        }
        try {
            Date date = new Date();
            int hours = (date.getHours() * 2) + (date.getMinutes() / 30);
            String strConcat = str.concat(str);
            HMSLog.i("PushSelfShowLog", "startIndex is " + hours + ",ap is:" + strConcat + ",length is:" + strConcat.length());
            int length = strConcat.length();
            for (int i = hours; i < length; i++) {
                if (strConcat.charAt(i) != '0') {
                    long minutes = (((i - hours) * 30) - (date.getMinutes() % 30)) * 60000;
                    HMSLog.d("PushSelfShowLog", "startIndex is:" + hours + " i is:" + i + " delay:" + minutes);
                    if (minutes < 0) {
                        return 0L;
                    }
                    return minutes;
                }
            }
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", "error ", e);
        }
        return 0L;
    }

    public static Intent b(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
        } catch (Exception unused) {
            new StringBuilder();
            HMSLog.w("PushSelfShowLog", O.C(str, " not have launch activity"));
            return null;
        }
    }

    public static void a(Context context, int i) {
        if (context == null) {
            HMSLog.e("PushSelfShowLog", "context is null");
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(i);
            }
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", O.C("removeNotifiCationById err:", e.toString()));
        }
    }

    public static boolean c(Context context, String str) {
        if (context != null && str != null && !"".equals(str)) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 8192) == null) {
                    return false;
                }
                HMSLog.d("PushSelfShowLog", str.concat(" is installed"));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void a(Context context, Intent intent) {
        try {
            int intExtra = intent.getIntExtra("selfshow_auto_clear_id", 0);
            HMSLog.d("PushSelfShowLog", "setDelayAlarm(cancel) alarmNotityId " + intExtra);
            if (intExtra == 0) {
                return;
            }
            Intent intent2 = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
            intent2.setPackage(context.getPackageName()).setFlags(32);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, intExtra, intent2, a());
            if (broadcast != null && alarmManager != null) {
                HMSLog.d("PushSelfShowLog", "alarm cancel");
                alarmManager.cancel(broadcast);
            } else {
                HMSLog.d("PushSelfShowLog", "alarm not exist");
            }
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", "cancelAlarm err:" + e.toString());
        }
    }

    public static String a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get the app name of package:");
            sb.append(str);
            sb.append(" failed.");
            HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static Boolean a(Context context, String str, Intent intent) {
        try {
            PackageManager packageManager = context.getPackageManager();
            List listM708xff5922cf = m708xff5922cf(packageManager, intent, 0);
            if (listM708xff5922cf != null && listM708xff5922cf.size() > 0) {
                int size = listM708xff5922cf.size();
                for (int i = 0; i < size; i++) {
                    if (((ResolveInfo) listM708xff5922cf.get(i)).activityInfo != null && str.equals(m707xb8842a9a(((ResolveInfo) listM708xff5922cf.get(i)).activityInfo.applicationInfo))) {
                        return Boolean.TRUE;
                    }
                }
            }
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", e.toString(), e);
        }
        return Boolean.FALSE;
    }

    public static void a(Context context, Intent intent, long j) {
        try {
            HMSLog.d("PushSelfShowLog", "enter setAPDelayAlarm(interval:" + j + "ms.");
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, (int) (System.currentTimeMillis() / 1000), intent, b()));
            }
        } catch (Exception e) {
            HMSLog.w("PushSelfShowLog", "set DelayAlarm error" + e.toString());
        }
    }
}
