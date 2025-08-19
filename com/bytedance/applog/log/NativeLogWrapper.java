package com.bytedance.applog.log;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class NativeLogWrapper {
    public static native void nativeSetLogEnable(boolean z);

    public static void LIZ() {
        try {
            nativeSetLogEnable(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.log.NativeLogWrapper", "setLogEnable", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
