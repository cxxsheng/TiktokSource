package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class UmengSignalHandlerOpt {
    public static native int nStart();

    public static int start(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            return nStart();
        }
        return -1;
    }
}
