package com.bytedance.sysoptimizer;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;

/* loaded from: classes.dex */
public class HuaweiWebViewIncludeJavaStack {
    public static native int nStart();

    public static int start(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            return nStart();
        }
        return -1;
    }
}
