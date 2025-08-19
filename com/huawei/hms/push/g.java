package com.huawei.hms.push;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.huawei.hms.aaid.utils.PushPreferences;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class g {
    public static boolean a(Context context) {
        if (new PushPreferences(context, "push_notify_flag").getBoolean("notify_msg_enable")) {
            return false;
        }
        if (d.e()) {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return b(context);
        }
        return b(context);
    }

    public static boolean b(Context context) {
        Object systemService = context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppOpsManager.class.getName());
            Class<?> cls = Integer.TYPE;
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("checkOpNoThrow", cls, cls, String.class), systemService, new Object[]{Integer.valueOf(((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField(NotificationManagerCompat.OP_POST_NOTIFICATION).get(Integer.class)).intValue()), Integer.valueOf(i), packageName})).intValue() == 0) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
