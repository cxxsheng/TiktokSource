package com.bytedance.common.jato.memory;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;

/* loaded from: classes43.dex */
public class TlabOpt {
    public static WeakReference<GcWatcher> sGcWatcher;

    public interface DisableExpandTlabCondition {
        boolean disableExpand();
    }

    public static native void nativeDisableExpandTlab();

    public static native void nativeExpandTlab(String[] strArr, int[] iArr, int i);

    public static final class GcWatcher {
        public DisableExpandTlabCondition condition;

        public void finalize() {
            DisableExpandTlabCondition disableExpandTlabCondition = this.condition;
            if (disableExpandTlabCondition != null && disableExpandTlabCondition.disableExpand()) {
                TlabOpt.disableExpandTlab();
                TlabOpt.sGcWatcher = null;
            } else {
                TlabOpt.sGcWatcher = new WeakReference<>(new GcWatcher(this.condition));
            }
        }

        public GcWatcher(DisableExpandTlabCondition disableExpandTlabCondition) {
            this.condition = disableExpandTlabCondition;
        }
    }

    public static void disableExpandTlab() {
        if (Build.VERSION.SDK_INT < 26 || !JatoNativeLoader.loadLibrary()) {
            return;
        }
        try {
            nativeDisableExpandTlab();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.TlabOpt", "disableExpandTlab", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void tryDisableExpandTlabAfterGC(DisableExpandTlabCondition disableExpandTlabCondition) {
        if (Build.VERSION.SDK_INT <= 29) {
            return;
        }
        sGcWatcher = new WeakReference<>(new GcWatcher(disableExpandTlabCondition));
    }

    public static void expandTlab(String[] strArr, int[] iArr, int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        if ((i == 0 && (strArr == null || iArr == null || strArr.length == 0 || iArr.length == 0)) || !JatoNativeLoader.loadLibrary()) {
            return;
        }
        try {
            nativeExpandTlab(strArr, iArr, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.TlabOpt", "expandTlab", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
