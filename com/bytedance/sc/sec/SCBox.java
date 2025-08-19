package com.bytedance.sc.sec;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class SCBox {
    public static native int initBox(boolean z);

    public static native void setHookPathsImpl(String[] strArr);

    public static native void setPathsAllowAccessImpl(String[] strArr);

    public static native void setPathsForbiddenWriteImpl(String[] strArr);

    public static void LIZIZ(String[] strArr) {
        if (strArr.length > 0) {
            setHookPathsImpl(strArr);
        }
    }

    public static void LIZJ(String[] strArr) {
        if (strArr.length > 0) {
            setPathsAllowAccessImpl(strArr);
        }
    }

    public static void LIZLLL(String[] strArr) {
        if (strArr.length > 0) {
            setPathsForbiddenWriteImpl(strArr);
        }
    }

    public static int LIZ(boolean z) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("scbox");
            return initBox(z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sc.sec2.SCBox", "in", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }
}
