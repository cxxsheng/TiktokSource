package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;

/* loaded from: classes21.dex */
public class RenderNodeLeakFixer {
    public static boolean sInited;

    public static native void fixRenderNodeLeak();

    public static void fixAndroidN(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i == 24 || i == 25) {
            fix(context);
        }
    }

    public static void fix(Context context) {
        if (sInited) {
            return;
        }
        sInited = true;
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            fixRenderNodeLeak();
        }
    }
}
