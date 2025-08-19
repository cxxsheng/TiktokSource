package com.bytedance.common.profilesdk.util;

/* loaded from: classes3.dex */
public class Logger {
    public static boolean sEnabled;
    public static boolean sEnabledLoadClass;

    public static void d(String str) {
    }

    public static void d(String str, String str2) {
    }

    public static void e(String str) {
    }

    public static void e(String str, Throwable th) {
    }

    public static void e(Throwable th) {
    }

    public static void i(String str) {
    }

    public static void i(String str, String str2) {
    }

    public static void w(String str) {
    }

    public static boolean getEnableLoadClass() {
        return sEnabledLoadClass;
    }

    public static boolean isEnabled() {
        return sEnabled;
    }

    public static void enable(boolean z) {
        sEnabled = z;
    }

    public static void setEnableLoadClass(boolean z) {
        sEnabledLoadClass = z;
    }
}
