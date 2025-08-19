package com.ss.ugc.effectplatform;

import X.C2316361Fex;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* loaded from: classes47.dex */
public final class EpABConfig {
    public static boolean LIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public static final EpABConfig INSTANCE = new EpABConfig();
    public static long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public static boolean LJIIJ = true;
    public static int LJIILLIIL = 30;

    public final void setCheckLite(boolean z) {
        LIZJ = z;
    }

    public final void setCheckLiteRelease(boolean z) {
        LJ = z;
    }

    public final void setCheckMemory(boolean z) {
        LIZ = z;
    }

    public final void setCheckMemoryCacheDuration(long j) {
        LIZIZ = j;
    }

    public final void setDiskLruOptimize(boolean z) {
        C2316361Fex.LIZ = z;
    }

    public final void setMobLostPath(boolean z) {
        LIZLLL = z;
    }

    public final void setReadyBlockEpReadDavCache(boolean z) {
        LJFF = z;
    }

    public final void setReadyLiteSkipLru(boolean z) {
        LJI = z;
    }
}
