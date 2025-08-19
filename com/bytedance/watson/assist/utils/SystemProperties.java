package com.bytedance.watson.assist.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SystemProperties {
    public static final Method LIZ;
    public static final Method LIZIZ;

    static {
        try {
            for (Method method : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals(FetchV3Method.METHOD_GET)) {
                    LIZ = method;
                } else if (!name.equals("set") && !name.equals("getLong") && name.equals("getInt")) {
                    LIZIZ = method;
                }
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.sys5", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String get(String str, String str2) {
        Method method = LIZ;
        if (method == null) {
            return str2;
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, str2});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.sys5", "g", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str2;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.watson.ass36.ut.sys5", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return str2;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.watson.ass36.ut.sys5", "g", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return str2;
        }
    }
}
