package com.gyf.barlibrary;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;

/* loaded from: classes41.dex */
public class OSUtils {
    public static String getEMUIVersion() {
        if (!isEMUI()) {
            return "";
        }
        return getSystemProperty("ro.build.version.emui", "");
    }

    public static String getFlymeOSFlag() {
        return getSystemProperty("ro.build.display.id", "");
    }

    public static String getFlymeOSVersion() {
        if (!isFlymeOS()) {
            return "";
        }
        return getSystemProperty("ro.build.display.id", "");
    }

    public static String getMIUIVersion() {
        if (!isMIUI()) {
            return "";
        }
        return getSystemProperty("ro.miui.ui.version.name", "");
    }

    public static boolean isEMUI() {
        return !TextUtils.isEmpty(getSystemProperty("ro.build.version.emui", ""));
    }

    public static boolean isEMUI3_0() {
        if (getEMUIVersion().contains("EmotionUI_3.0")) {
            return true;
        }
        return false;
    }

    public static boolean isEMUI3_x() {
        if (!isEMUI3_0() && !isEMUI3_1()) {
            return false;
        }
        return true;
    }

    public static boolean isFlymeOS() {
        return getFlymeOSFlag().toLowerCase().contains("flyme");
    }

    public static boolean isMIUI() {
        return !TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name", ""));
    }

    public static boolean isEMUI3_1() {
        String eMUIVersion = getEMUIVersion();
        if (!"EmotionUI 3".equals(eMUIVersion) && !eMUIVersion.contains("EmotionUI_3.1")) {
            return false;
        }
        return true;
    }

    public static boolean isMIUI6Later() {
        String mIUIVersion = getMIUIVersion();
        if (mIUIVersion.isEmpty()) {
            return false;
        }
        try {
            if (Integer.valueOf(mIUIVersion.substring(1)).intValue() < 6) {
                return false;
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean isFlymeOS4Later() {
        int iIntValue;
        String flymeOSVersion = getFlymeOSVersion();
        if (flymeOSVersion.isEmpty()) {
            return false;
        }
        try {
            if (flymeOSVersion.toLowerCase().contains("os")) {
                iIntValue = Integer.valueOf(flymeOSVersion.substring(9, 10)).intValue();
            } else {
                iIntValue = Integer.valueOf(flymeOSVersion.substring(6, 7)).intValue();
            }
            if (iIntValue < 4) {
                return false;
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean isFlymeOS5() {
        int iIntValue;
        String flymeOSVersion = getFlymeOSVersion();
        if (flymeOSVersion.isEmpty()) {
            return false;
        }
        try {
            if (flymeOSVersion.toLowerCase().contains("os")) {
                iIntValue = Integer.valueOf(flymeOSVersion.substring(9, 10)).intValue();
            } else {
                iIntValue = Integer.valueOf(flymeOSVersion.substring(6, 7)).intValue();
            }
            if (iIntValue != 5) {
                return false;
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, str2});
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str2;
        }
    }
}
