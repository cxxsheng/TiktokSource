package com.bytedance.jarvis.experience.metric;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class SoLoader {
    public static final AtomicBoolean LIZ;

    public static boolean hasInitialized() {
        return LIZ.get();
    }

    static {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        LIZ = atomicBoolean;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("jarvis-experience-metric");
            atomicBoolean.compareAndSet(false, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ja.exp2.met5.SoLoader", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
