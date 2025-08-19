package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class PrePageFaultOpt {
    public static native boolean mlockCodeItem(int i);

    public static native void munlockInBackground();

    public static native boolean prePageFaultInner(int i, int i2);

    public static native boolean reclaimCodeItem(int i);

    public static native boolean reclaimPluginCodeItem(int i, String str, ClassLoader classLoader);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void prePageFault(int i, int i2) {
        prePageFaultInner(i, i2);
    }
}
