package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class JitDebugInfoOptimizer {
    public static volatile boolean isOptimized;

    public static native void doOptimize(int i, boolean z);

    public static synchronized void install(Context context, boolean z) {
        int i;
        if (!isOptimized && (i = Build.VERSION.SDK_INT) >= 28 && SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            doOptimize(i, z);
            isOptimized = true;
        }
    }
}
