package com.lynx.animax.util;

/* loaded from: classes13.dex */
public class AnimaXLog {

    public enum LogLevel {
        VERBOSE,
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    public static native void nativeLog(int i, String str, String str2);

    public static void LIZ(String str, String str2) {
        LogLevel logLevel = LogLevel.ERROR;
        if (AnimaX.LIZJ().LIZ) {
            nativeLog(logLevel.ordinal(), str, str2);
        }
    }

    public static void LIZIZ(String str, String str2) {
        LogLevel logLevel = LogLevel.INFO;
        if (AnimaX.LIZJ().LIZ) {
            nativeLog(logLevel.ordinal(), str, str2);
        }
    }

    public static void LIZJ(String str, String str2) {
        LogLevel logLevel = LogLevel.WARN;
        if (AnimaX.LIZJ().LIZ) {
            nativeLog(logLevel.ordinal(), str, str2);
        }
    }
}
