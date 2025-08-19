package com.bytedance.mira.log;

import X.C457700HqP;
import com.ss.alog.middleware.ALogService;

/* loaded from: classes3.dex */
public final class MiraLogger {
    public static boolean LIZ = true;
    public static int LIZIZ = 4;

    public static void LIZ(String str, String str2) {
        if (LIZIZ < 4) {
            return;
        }
        LIZJ(str, str2);
    }

    public static void LIZJ(String str, String str2) {
        if (LIZIZ >= 3 && !LIZ) {
            ALogService.LIZLLL(str, str2);
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (LIZIZ >= 5 && !LIZ) {
            ALogService.LJFF(str, str2);
        }
    }

    public static void LJ(String str, String str2) {
        if (LIZIZ >= 2 && !LIZ) {
            ALogService.LJI(str, str2);
        }
    }

    public static void LJFF(String str, String str2, Throwable th) {
        if (!LIZ) {
            ALogService.LJII(str, str2, th);
        }
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        if (LIZIZ < 1) {
            return;
        }
        if (!LIZ) {
            ALogService.LIZIZ(str, str2, th);
        }
        C457700HqP.LIZ().getClass();
    }
}
