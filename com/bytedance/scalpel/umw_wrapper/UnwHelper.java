package com.bytedance.scalpel.umw_wrapper;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class UnwHelper {
    public static boolean initCrashed;
    public static boolean initSuccess;

    public static native String getNativeStack(int i);

    public static native void increase(int i);

    public static boolean isRunningState(int i) {
        return true;
    }

    public static synchronized void init() {
        if (initSuccess) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("scalpel_unw");
            increase(31);
            initSuccess = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.umw_wrapper.UnwHelper", "in", "java/lang/Exception", ProfileManager.VERSION);
            initCrashed = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String dumpNativeStack(int i) {
        if (initCrashed) {
            return "";
        }
        if (!initSuccess) {
            init();
        }
        if (!initSuccess || !isRunningState(i)) {
            return "";
        }
        return getNativeStack(i);
    }
}
