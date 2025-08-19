package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class NativeMutexSpinOpt {
    public static native void nStart(int i, int i2, int i3);

    public static void start(Context context, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            nStart(i, i2, Build.VERSION.SDK_INT);
        }
    }
}
