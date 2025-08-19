package com.bytedance.common.jato.view;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class ViewNative {
    public static volatile int inited;

    public static native long nativeGetCurrentThreadRenderNodeCount();

    public static native long nativeGetMainThreadRenderNodeCount();

    public static native long nativeGetRenderNodeCreatedCount();

    public static native long nativeGetRenderNodeDestroyedCount();

    public static native boolean nativeInit(Class cls);

    public static native boolean nativeRegister(long j);

    public static native boolean nativeSetEnableMonitor(boolean z);

    public static native void nativeUnregister(long j);

    static {
        JatoNativeLoader.loadLibrary();
        inited = -1;
    }

    public static boolean init() {
        int i;
        if (inited == -1) {
            synchronized (ViewNative.class) {
                if (inited == -1) {
                    if (nativeInit(ViewDestroyMonitor.class)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    inited = i;
                }
            }
        }
        if (inited != 1) {
            return false;
        }
        return true;
    }
}
