package com.bytedance.common.jato.classlinker;

import android.os.Build;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class AnnotationResolvingOpt {
    public static volatile boolean sInited;

    public static native boolean nativeOptimize();

    public static boolean optimize() {
        int i;
        if (!sInited && (i = Build.VERSION.SDK_INT) >= 33 && i <= 34) {
            JatoNativeLoader.loadLibrary();
            try {
                sInited = true;
                return nativeOptimize();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.classlinker.AnnotationResolvingOpt", "optimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.classlinker.AnnotationResolvingOpt", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
