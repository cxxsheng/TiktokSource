package com.ss.android.push.daemon.nativ;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.push.daemon.NativeDaemonBase;

/* loaded from: classes.dex */
public class NativeDaemonAPI extends NativeDaemonBase {
    public native void doDaemon(String str, String str2, String str3, String str4);

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("daemon");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus.daemon.nativ.NativeDaemonAPI", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
