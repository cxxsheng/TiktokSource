package com.ss.alog.middleware;

import X.C1EWI;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.ALogLevelRestrictAB;

/* loaded from: classes46.dex */
public abstract class ALogService {
    public static volatile ALogService LIZ;

    public ALogService() {
        LIZ = this;
    }

    public static void LIZ(String str, String str2) {
        if (LIZ != null) {
            LIZ.getClass();
            if (!C1EWI.LJIIIZ(6, str, str2)) {
                ALog.e(str, str2);
            }
        }
    }

    public static void LIZJ(String str, Throwable th) {
        if (LIZ != null) {
            LIZ.getClass();
            if (!C1EWI.LJIIJ(6, str, null, th)) {
                ALog.e(str, th);
            }
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (LIZ != null) {
            LIZ.getClass();
            if (4 >= ALogLevelRestrictAB.LIZ() && !C1EWI.LJIIIZ(4, str, str2)) {
                ALog.i(str, str2);
            }
        }
    }

    public static void LJFF(String str, String str2) {
        if (LIZ != null) {
            LIZ.getClass();
            if (2 >= ALogLevelRestrictAB.LIZ() && !C1EWI.LJIIIZ(2, str, str2)) {
                ALog.v(str, str2);
            }
        }
    }

    public static void LJI(String str, String str2) {
        if (LIZ != null) {
            LIZ.getClass();
            if (5 >= ALogLevelRestrictAB.LIZ() && !C1EWI.LJIIIZ(5, str, str2)) {
                ALog.w(str, str2);
            }
        }
    }

    public static void LJIIIIZZ(String str, Throwable th) {
        if (LIZ != null) {
            LIZ.getClass();
            if (!C1EWI.LJIIJ(5, str, null, th)) {
                ALog.w(str, th);
            }
        }
    }

    public static void dSafely(String str, String str2) {
        if (LIZ != null) {
            LIZ.getClass();
            if (3 >= ALogLevelRestrictAB.LIZ() && !C1EWI.LJIIIZ(3, str, str2)) {
                ALog.d(str, str2);
            }
        }
    }

    public static void LJ(int i, String str, StackTraceElement[] stackTraceElementArr) {
        if (LIZ != null) {
            LIZ.getClass();
            ALog.stacktrace(i, str, stackTraceElementArr);
        }
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        if (LIZ != null) {
            LIZ.getClass();
            if (!C1EWI.LJIIJ(6, str, str2, th)) {
                ALog.e(str, str2, th);
            }
        }
    }

    public static void LJII(String str, String str2, Throwable th) {
        if (LIZ != null) {
            LIZ.getClass();
            if (!C1EWI.LJIIJ(5, str, str2, th)) {
                ALog.w(str, str2, th);
            }
        }
    }
}
