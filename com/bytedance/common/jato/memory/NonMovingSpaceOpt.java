package com.bytedance.common.jato.memory;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;

/* loaded from: classes47.dex */
public class NonMovingSpaceOpt {
    public static WeakReference<GcWatcher> sGcWatcher;

    public interface GcCondition {
        boolean enableOptimize();
    }

    public static native boolean optimizeNonMovingSpace(int i, int i2);

    public static native void printHeapStatus();

    public static final class GcWatcher {
        public static GcCondition condition = null;
        public static int mFreeThresholdInM = -1;
        public static int mGCThreshold = -1;

        public GcWatcher() {
        }

        public void finalize() {
            GcCondition gcCondition = condition;
            if (gcCondition != null && gcCondition.enableOptimize()) {
                NonMovingSpaceOpt.doOptimize(mFreeThresholdInM, mGCThreshold);
                NonMovingSpaceOpt.sGcWatcher = null;
            } else {
                NonMovingSpaceOpt.sGcWatcher = new WeakReference<>(new GcWatcher());
            }
        }
    }

    public static void doOptimize(int i, int i2) {
        if (Build.VERSION.SDK_INT >= 26 && JatoNativeLoader.loadLibrary() && i >= 0 && i2 >= 0) {
            try {
                optimizeNonMovingSpace(i * 1024 * 1024, i2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.NonMovingSpaceOpt", "doOptimize", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void doOptimizeAfterGC(int i, int i2, GcCondition gcCondition) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        sGcWatcher = new WeakReference<>(new GcWatcher());
        GcWatcher.mFreeThresholdInM = i;
        GcWatcher.mGCThreshold = i2;
        GcWatcher.condition = gcCondition;
    }
}
