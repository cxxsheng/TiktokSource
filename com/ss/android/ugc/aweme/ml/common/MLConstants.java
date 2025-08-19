package com.ss.android.ugc.aweme.ml.common;

import X.C199926134f;

/* loaded from: classes36.dex */
public class MLConstants {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LJ;
    public static long LJFF;
    public static long LJIIIIZZ;
    public static String LJIIIZ;
    public static String LJIIJJI;
    public static long LJIIL;
    public static String LJIILIIL;
    public static final boolean debug = false;
    public static long LIZLLL = -1;
    public static long LJI = -1;
    public static long LJII = -1;
    public static long LJIIJ = -1;

    public static long LIZJ() {
        return LJIIIIZZ;
    }

    public static String LIZLLL() {
        String str = LJIIIZ;
        if (str != null) {
            return str;
        }
        if (LJIIJJI == null) {
            LJIIIZ();
        }
        return LJIIJJI;
    }

    public static long LJ() {
        if (LJI < 0) {
            LJIIIZ();
        }
        return LJI;
    }

    public static long LJFF() {
        if (LJII < 0) {
            LJIIIZ();
        }
        return LJII;
    }

    public static long LJI() {
        if (LIZLLL < 0) {
            LJIIIZ();
        }
        return LIZLLL;
    }

    public static long LIZ() {
        if (LIZ <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - LIZ;
    }

    public static long LIZIZ() {
        if (LIZJ <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - LIZJ;
    }

    public static long LJIIIIZZ() {
        if (LIZIZ > 0) {
            return LJIIJ();
        }
        return LIZ();
    }

    public static long LJIIJ() {
        if (LIZIZ <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - LIZIZ;
    }

    public static long LJII() {
        if (LJIIJ < 0) {
            LJIIIZ();
        }
        long j = LJIIJ;
        if (j <= 0) {
            return 0L;
        }
        long j2 = LIZ;
        if (j2 > 0) {
            return j2 - j;
        }
        return System.currentTimeMillis() - LJIIJ;
    }

    public static void LJIIIZ() {
        if (LJIIJ < 0) {
            LJIIJ = C199926134f.LJ("__app_last_background_time_ms", 0L);
        }
        if (LJIIJJI == null) {
            LJIIJJI = C199926134f.LJI("__app_last_user_exit_type", "unknown");
        }
        if (LJI < 0) {
            LJI = C199926134f.LJ("__app_last_cold_start_stay_duration", 0L);
        }
        if (LJII < 0) {
            LJII = C199926134f.LJ("__app_last_cold_start_stay_duration_with_background", 0L);
        }
        if (LIZLLL < 0) {
            LIZLLL = C199926134f.LJ("__app_last_frontground_duration", 0L);
        }
    }
}
