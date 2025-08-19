package com.bytedance.common.jato.boost;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class RSpaceLiveRatioOpt {
    public static native int nRegionSpaceLiveRatioOpt(int i, int i2);

    public static native void nResetRegionSpaceLiveRatioOpt();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void resetRegionSpaceLiveRatioOpt() {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            nResetRegionSpaceLiveRatioOpt();
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.RSpaceLiveRatioOpt", "resetRegionSpaceLiveRatioOpt", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.RSpaceLiveRatioOpt", "resetRegionSpaceLiveRatioOpt", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static int regionSpaceLiveRatioOpt(int i, int i2) {
        int iNRegionSpaceLiveRatioOpt = -1;
        if (Build.VERSION.SDK_INT < 26) {
            return -1;
        }
        try {
            iNRegionSpaceLiveRatioOpt = nRegionSpaceLiveRatioOpt(i, i2);
            return iNRegionSpaceLiveRatioOpt;
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.RSpaceLiveRatioOpt", "regionSpaceLiveRatioOpt", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iNRegionSpaceLiveRatioOpt;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.RSpaceLiveRatioOpt", "regionSpaceLiveRatioOpt", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return iNRegionSpaceLiveRatioOpt;
        }
    }
}
