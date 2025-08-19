package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class GetUidOpt {
    public static native void nStart(int i);

    public static void start(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context) && i >= 0 && i <= 2) {
            if (i == 0) {
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                ShadowHook.init(c1278600jGh.LIZ());
            } else {
                ByteHook.init();
            }
            nStart(i);
        }
    }
}
