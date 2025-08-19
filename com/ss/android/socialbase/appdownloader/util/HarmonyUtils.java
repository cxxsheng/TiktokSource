package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Pattern;

/* loaded from: classes35.dex */
public class HarmonyUtils {
    public static String sHarmonyApiVersion;
    public static String sHarmonyBuildVersion;
    public static String sHarmonyReleaseType;
    public static String sHarmonyVersion;
    public static Boolean sPureModeEnabled;

    public static String getHarmonyApiVersion() {
        if (sHarmonyApiVersion == null) {
            sHarmonyApiVersion = getHarmonySystemVersion("getApiVersion");
        }
        return sHarmonyApiVersion;
    }

    public static String getHarmonyBuildVersion() {
        if (sHarmonyBuildVersion == null) {
            sHarmonyBuildVersion = getHarmonySystemVersion("getBuildVersion");
        }
        return sHarmonyBuildVersion;
    }

    public static String getHarmonyReleaseType() {
        if (sHarmonyReleaseType == null) {
            sHarmonyReleaseType = getHarmonySystemVersion("getReleaseType");
        }
        return sHarmonyReleaseType;
    }

    public static boolean checkPureEnhancedModeEnabled() {
        if (checkPureModeEnabled() && isHarmonyOs3(getHarmonyVersion(), getHarmonyApiVersion()) && userHandleExGet(Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static String getHarmonyDisplayVersion() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(" ")) {
                if (Pattern.matches("[0-9].*", str2)) {
                    char[] charArray = str2.toCharArray();
                    for (int i = 0; i < charArray.length; i++) {
                        if (charArray[i] == '(') {
                            return str2.substring(0, i);
                        }
                    }
                }
            }
        }
        return str;
    }

    public static String getHarmonyVersion() {
        try {
            if (sHarmonyVersion == null) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                sHarmonyVersion = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"hw_sc.build.platform.version"}).toString();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.har1", "getHarmonyVersion", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return sHarmonyVersion;
    }

    public static String getOsBrand() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.har1", "gosbra", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean checkPureModeEnabled() {
        boolean z;
        if (sPureModeEnabled == null) {
            sPureModeEnabled = Boolean.FALSE;
            try {
                if ("156".equals(systemPropertiesExGet("ro.config.hw_optb", "0")) && "true".equals(systemPropertiesExGet("hw_mc.pure_mode.enable", "false"))) {
                    z = true;
                } else {
                    z = false;
                }
                sPureModeEnabled = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.har1", "chpurmod1ena2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return sPureModeEnabled.booleanValue();
    }

    public static boolean isPureEnhancedModeOpened(Context context) {
        if (context != null && readPureEnhancedModeState(context) == 0 && checkPureEnhancedModeEnabled()) {
            return true;
        }
        return false;
    }

    public static boolean isPureModeOpened(Context context) {
        if (context != null && readPureModeState(context) == 0 && checkPureModeEnabled()) {
            return true;
        }
        return false;
    }

    public static int readPureEnhancedModeState(Context context) {
        if (context == null || Settings.Secure.getInt(context.getContentResolver(), "pure_enhanced_mode_state", 1) != 0) {
            return 1;
        }
        return 0;
    }

    public static String getHarmonySystemVersion(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("ohos.system.version.SystemVersion");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(str, new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]).toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.har1", "getHarmonySystemVersion", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static int readPureModeState(Context context) {
        if (context == null) {
            return 1;
        }
        if (isHarmonyOs3(getHarmonyVersion(), getHarmonyApiVersion())) {
            if (Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 1) != 0) {
                return 1;
            }
            return 0;
        }
        return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
    }

    public static int userHandleExGet(int i) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.android.os.UserHandleEx");
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getUserId", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{Integer.valueOf(i)})).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.har1", "ushexg", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 1;
        }
    }

    public static boolean isHarmonyOs3(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                if (Integer.parseInt(str.split("\\.")[0]) >= 3) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.har1", "isHarmonyOs3", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    public static String systemPropertiesExGet(String str, String str2) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, "unknown"});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.har1", "syspro10exg", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }
}
