package com.bytedance.common.utility.android;

import android.app.Activity;
import android.content.ContentResolver;
import android.net.Uri;
import android.provider.Settings;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public final class BrightnessUtil {
    public static void startAutoBrightness(Activity activity) {
        if (activity == null) {
            return;
        }
        Settings.System.putInt(activity.getContentResolver(), "screen_brightness_mode", 1);
    }

    public static void stopAutoBrightness(Activity activity) {
        Settings.System.putInt(activity.getContentResolver(), "screen_brightness_mode", 0);
    }

    public static int getBrightness(Activity activity) throws Settings.SettingNotFoundException {
        int i = 0;
        if (activity == null) {
            return 0;
        }
        try {
            i = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.bri1", "gbri", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static float getScreenBrightness(Activity activity) {
        float f = 0.0f;
        if (activity == null) {
            return 0.0f;
        }
        try {
            f = activity.getWindow().getAttributes().screenBrightness;
            return f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.bri1", "gscrbri", "java/lang/Exception", ProfileManager.VERSION);
            return f;
        }
    }

    public static boolean isAutoBrightness(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            if (Settings.System.getInt(activity.getContentResolver(), "screen_brightness_mode") != 1) {
                return false;
            }
            return true;
        } catch (Settings.SettingNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.bri1", "isAutoBrightness", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void saveBrightness(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        Uri uriFor = Settings.System.getUriFor("screen_brightness");
        ContentResolver contentResolver = activity.getContentResolver();
        Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(uriFor, null);
    }

    public static void setScreenBrightness(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.screenBrightness = Float.valueOf(i).floatValue() * 0.003921569f;
            activity.getWindow().setAttributes(attributes);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.bri1", "setScreenBrightness", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
