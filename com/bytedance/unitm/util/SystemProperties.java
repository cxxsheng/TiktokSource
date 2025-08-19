package com.bytedance.unitm.util;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SystemProperties {
    public static Method sysPropGet;
    public static Method sysPropGetInt;
    public static Method sysPropGetLong;
    public static Method sysPropSet;

    static {
        try {
            for (Method method : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals(FetchV3Method.METHOD_GET)) {
                    sysPropGet = method;
                } else if (name.equals("set")) {
                    sysPropSet = method;
                } else if (name.equals("getLong")) {
                    sysPropGetLong = method;
                } else if (name.equals("getInt")) {
                    sysPropGetInt = method;
                }
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.unitm.uti.sys5", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String get(String str, String str2) {
        Method method = sysPropGet;
        if (method == null) {
            return str2;
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, str2});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.unitm.uti.sys5", "g", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str2;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.unitm.uti.sys5", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return str2;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.unitm.uti.sys5", "g", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return str2;
        }
    }

    public static void set(String str, String str2) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sysPropSet, null, new Object[]{str, str2});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.unitm.uti.sys5", "se", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.unitm.uti.sys5", "se", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.unitm.uti.sys5", "se", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    public static int getInt(String str, int i) {
        Method method = sysPropGetInt;
        if (method == null) {
            return i;
        }
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, Integer.valueOf(i)})).intValue();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.unitm.uti.sys5", "gint3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.unitm.uti.sys5", "gint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return i;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.unitm.uti.sys5", "gint3", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return i;
        }
    }

    public static long getLong(String str, long j) {
        Method method = sysPropGetLong;
        if (method == null) {
            return j;
        }
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, Long.valueOf(j)})).longValue();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.unitm.uti.sys5", "glon", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.unitm.uti.sys5", "glon", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return j;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.unitm.uti.sys5", "glon", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return j;
        }
    }
}
