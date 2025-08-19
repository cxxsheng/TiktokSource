package com.umeng.message.common;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;

/* loaded from: classes3.dex */
public class UPushDeviceConfig {
    public static String a;
    public static String b;

    public static String getModel() {
        if (TextUtils.isEmpty(a)) {
            a = Build.MODEL;
        }
        return a;
    }

    public static String getBrand() {
        if (TextUtils.isEmpty(b)) {
            String str = Build.BRAND;
            b = str;
            if (TextUtils.isEmpty(str)) {
                b = Build.MANUFACTURER;
            }
        }
        return b;
    }

    public static String a(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String isNotificationEnabled(Context context) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return String.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
            } catch (Throwable unused) {
                return "unknown";
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppOpsManager.class.getName());
            Class<?> cls = Integer.TYPE;
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("checkOpNoThrow", cls, cls, String.class), appOpsManager, new Object[]{Integer.valueOf(((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField(NotificationManagerCompat.OP_POST_NOTIFICATION).get(appOpsManager)).intValue()), Integer.valueOf(i), packageName})).intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            return String.valueOf(z);
        } catch (Exception e) {
            UPLog.e("DC", "check notification right error:", e.getMessage());
            return "unknown";
        }
    }

    public static boolean isPropEquals(String str, String str2) {
        String strA = a(str);
        if (strA != null && strA.equalsIgnoreCase(str2)) {
            return true;
        }
        return false;
    }
}
