package com.bytedance.fastmalloc;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class FastMalloc {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static native int nativeFastMallocHookInit(String str, int i, boolean z);

    public static native void nativeMallocTest();

    public FastMalloc() {
        LIZIZ();
    }

    public static synchronized void LIZIZ() {
        if (LIZ) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("fastmalloc");
            LIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fastmalloc.FastMalloc", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 33 && !LIZIZ) {
            LIZIZ();
            nativeFastMallocHookInit(str, i, false);
            LIZIZ = true;
        }
    }
}
