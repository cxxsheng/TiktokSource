package com.bytedance.sysoptimizer.fdleak;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes13.dex */
public class SoLoader {
    public static volatile boolean mOptimzerLibLoaded;

    public static boolean loadOptimizerLibrary(Context context) {
        if (mOptimzerLibLoaded) {
            return true;
        }
        synchronized (SoLoader.class) {
            if (mOptimzerLibLoaded) {
                return true;
            }
            try {
                if (context == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("fdtracker");
                } else {
                    Librarian.LJ(context, "fdtracker");
                }
                mOptimzerLibLoaded = true;
                return true;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.fdleak.SoLoader", "loadOptimizerLibrary", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
    }
}
