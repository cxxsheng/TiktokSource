package com.ss.vcbkit;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class VCBaseKitLoader {
    public static volatile boolean LIZ;

    public static synchronized boolean loadLibrary() {
        if (LIZ) {
            return true;
        }
        if (!UnExpected.LIZ) {
            try {
                Ensure.getInstance();
                UnExpected.LIZ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vcbkit.UnExpected", "in", "java/lang/Throwable", ProfileManager.VERSION);
                UnExpected.LIZ = false;
            }
            try {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("vcbasekit");
                    LIZ = true;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.vcbkit.VCBaseKitLoader", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.vcbkit.VCBaseKitLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return LIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("vcbasekit");
        LIZ = true;
        return LIZ;
    }
}
