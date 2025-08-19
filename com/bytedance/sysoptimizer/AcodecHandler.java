package com.bytedance.sysoptimizer;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;

/* loaded from: classes21.dex */
public class AcodecHandler {
    public static volatile boolean mInit;

    public static native void fixAcodecMessage();

    public static boolean inAndroid4x() {
        return false;
    }

    public static boolean inAndroid5x() {
        return false;
    }

    public static synchronized void fixAcodecMessage(Context context) {
        if ((inAndroid4x() || inAndroid5x()) && SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            fixAcodecMessage();
        }
    }
}
