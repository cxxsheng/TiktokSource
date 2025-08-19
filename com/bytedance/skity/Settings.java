package com.bytedance.skity;

import X.C848520XAh;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class Settings {
    public static final Settings LIZ = new Settings();
    public static long LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    @JvmStatic
    public static final native long nativeCreate();

    private final native void nativeSetEnableLargeAtlasCache(long j, boolean z);

    private final native void nativeSetEnableThemeFont(long j, boolean z);

    static {
        int i = C848520XAh.LIZ;
    }

    public final void LIZ(boolean z) {
        synchronized (this) {
            if (LIZLLL != z) {
                LIZLLL = z;
                if (LIZIZ == 0) {
                    LIZIZ = nativeCreate();
                }
                LIZ.nativeSetEnableLargeAtlasCache(LIZIZ, z);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        synchronized (this) {
            if (LIZJ != z) {
                LIZJ = z;
                if (LIZIZ == 0) {
                    LIZIZ = nativeCreate();
                }
                LIZ.nativeSetEnableThemeFont(LIZIZ, z);
            }
        }
    }
}
