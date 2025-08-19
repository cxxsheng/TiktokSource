package com.bytedance.common.jato.scheduler;

import X.C1278190jG2;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DeviceInfoUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class JatoVLinkerOpt {
    public static boolean sIsLoaded;

    public static synchronized boolean loadLibrary() {
        if (DeviceInfoUtils.checkIsRoot()) {
            return false;
        }
        if (sIsLoaded) {
            return true;
        }
        C1278190jG2.LIZ();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("jatolinker");
            sIsLoaded = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.sch5.JatoVLinkerOpt", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return sIsLoaded;
    }
}
