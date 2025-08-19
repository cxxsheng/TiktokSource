package com.ss.videoarch.strategy.log;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLogWrapperTOB {
    public static Class<?> sAppLogClass;
    public static Class<?> sAppLogWrapperClass;

    public static Class<?> getAppLogClass() {
        Class<?> cls;
        synchronized (AppLogWrapperTOB.class) {
            if (sAppLogClass == null) {
                sAppLogClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.applog.AppLog");
            }
            cls = sAppLogClass;
        }
        return cls;
    }

    public static Class<?> getAppLogWrapperClass() {
        Class<?> cls;
        synchronized (AppLogWrapperTOB.class) {
            if (sAppLogWrapperClass == null) {
                sAppLogWrapperClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.pandora.common.applog.AppLogWrapper");
            }
            cls = sAppLogWrapperClass;
        }
        return cls;
    }

    public static boolean isAppLogExist() {
        try {
            if (getAppLogClass() == null) {
                return false;
            }
            if (getAppLogWrapperClass() == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.AppLogWrapperTOB", "isAppLogExist", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String getDeviceID() throws NoSuchMethodException, SecurityException {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod("getDid", new Class[0]);
            declaredMethod.setAccessible(true);
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, appLogWrapperClass, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.AppLogWrapperTOB", "getDeviceID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static void onEventV3(String str, JSONObject jSONObject) throws NoSuchMethodException, SecurityException {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod("onEventV3", String.class, JSONObject.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, appLogWrapperClass, new Object[]{str, jSONObject});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.AppLogWrapperTOB", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
