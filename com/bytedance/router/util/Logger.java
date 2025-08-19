package com.bytedance.router.util;

import com.bytedance.router.ILogAbility;
import com.bytedance.router.RouteManagerDefaultConfigProvider;
import java.util.Map;

/* loaded from: classes44.dex */
public final class Logger {
    public static ILogAbility logAbility = RouteManagerDefaultConfigProvider.getLogAbility();
    public static boolean sDebug;

    public static boolean isDebug() {
        return sDebug;
    }

    public static void setDebug(boolean z) {
        sDebug = z;
    }

    public static void setLogAbility(ILogAbility iLogAbility) {
        logAbility = iLogAbility;
    }

    public static void printException(Exception exc) {
        ILogAbility iLogAbility = logAbility;
        if (iLogAbility != null && exc != null) {
            iLogAbility.printException(exc);
        }
    }

    public static void d(String str) {
        d("SmartRouter", str);
    }

    public static void e(String str) {
        e("SmartRouter", str);
    }

    public static void i(String str) {
        i("SmartRouter", str);
    }

    public static void w(String str) {
        w("SmartRouter", str);
    }

    public static void d(String str, String str2) {
        d(str, str2, null);
    }

    public static void e(String str, String str2) {
        e(str, str2, null);
    }

    public static void i(String str, String str2) {
        i(str, str2, null);
    }

    public static void w(String str, String str2) {
        w(str, str2, null);
    }

    public static void d(String str, Map<String, Object> map) {
        d("SmartRouter", str, map);
    }

    public static void e(String str, Map<String, Object> map) {
        e("SmartRouter", str, map);
    }

    public static void i(String str, Map<String, Object> map) {
        i("SmartRouter", str, map);
    }

    public static void w(String str, Map<String, Object> map) {
        w("SmartRouter", str, map);
    }

    public static void d(String str, String str2, Map<String, Object> map) {
        ILogAbility iLogAbility = logAbility;
        if (iLogAbility != null) {
            iLogAbility.d(str, str2, map);
        }
    }

    public static void e(String str, String str2, Map<String, Object> map) {
        ILogAbility iLogAbility = logAbility;
        if (iLogAbility != null) {
            iLogAbility.e(str, str2, map);
        }
    }

    public static void i(String str, String str2, Map<String, Object> map) {
        ILogAbility iLogAbility = logAbility;
        if (iLogAbility != null) {
            iLogAbility.i(str, str2, map);
        }
    }

    public static void w(String str, String str2, Map<String, Object> map) {
        ILogAbility iLogAbility = logAbility;
        if (iLogAbility != null) {
            iLogAbility.w(str, str2, map);
        }
    }
}
