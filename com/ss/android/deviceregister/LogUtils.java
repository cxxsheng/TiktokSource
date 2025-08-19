package com.ss.android.deviceregister;

import X.InterfaceC453360HjP;

/* loaded from: classes3.dex */
public class LogUtils {
    public static String TAG = "LogDeviceRegister";
    public static int sLevel;
    public static InterfaceC453360HjP sLogWriter;

    public static void d(String str, String str2, Throwable th) {
    }

    public static void e(String str, String str2, Throwable th) {
    }

    public static void i(String str, String str2, Throwable th) {
    }

    public static void setLogWriter(InterfaceC453360HjP interfaceC453360HjP) {
    }

    public static void v(String str, String str2, Throwable th) {
    }

    public static void w(String str, String str2, Throwable th) {
    }

    public static int getLogLevel() {
        return sLevel;
    }

    public static boolean debug() {
        if (sLevel <= 3) {
            return true;
        }
        return false;
    }

    public static void setLogLevel(int i) {
        sLevel = i;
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

    public static void v(String str, String str2) {
        v(str, str2, null);
    }

    public static void w(String str, String str2) {
        w(str, str2, null);
    }
}
