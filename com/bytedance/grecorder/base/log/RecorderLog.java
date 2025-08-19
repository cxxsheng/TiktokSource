package com.bytedance.grecorder.base.log;

import X.C1784450wQa;
import X.C1799990wpe;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class RecorderLog {
    public static ILogger LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public interface ILogger {
        int d(String str, String str2, Throwable th);

        int e(String str, String str2, Throwable th);

        int i(String str, String str2, Throwable th);

        int v(String str, String str2, Throwable th);

        int w(String str, String str2, Throwable th);
    }

    public static boolean LIZJ() {
        if (!LIZJ && !LIZLLL) {
            return false;
        }
        return true;
    }

    public static void setLogger(ILogger iLogger) {
        LIZ = iLogger;
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteREC[Java][");
        sb.append(str);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String str, String str2) {
        if (LIZJ()) {
            ILogger iLogger = LIZ;
            if (iLogger != null) {
                iLogger.d(LIZLLL(str), str2, null);
            } else {
                LIZLLL(str);
            }
        }
    }

    public static void LIZIZ(String str, String str2) {
        C1784450wQa.LIZ().getClass();
        C1784450wQa.LJ(32000, str2);
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.e(LIZLLL(str), str2, null);
        } else {
            LIZLLL(str);
        }
    }

    public static void LJ(String str, String str2) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.i(LIZLLL(str), str2, null);
        } else {
            LIZLLL(str);
        }
    }

    public static void LJI(String str, String str2) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.w(LIZLLL(str), str2, null);
        } else {
            LIZLLL(str);
        }
    }

    public static void LJFF(String str, Throwable th) {
        if (!C1799990wpe.LIZ()) {
            C1784450wQa.LIZ().getClass();
            C1784450wQa.LJ(32000, "Unhandled exception, log it in release state");
            ILogger iLogger = LIZ;
            if (iLogger != null) {
                iLogger.e(LIZLLL(str), "Unhandled exception, log it in release state", th);
                return;
            } else {
                LIZLLL(str);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Catch unhandled exception, current is debug, remind you to fix it.");
        sb.append(th.getMessage());
        throw new RuntimeException(StringBuilderCache.release(sb), th);
    }
}
