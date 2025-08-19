package com.bytedance.common.jato.shrinker;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class ShrinkerNativeHolder {
    public static boolean sInited;

    public static native int shrinkHeapNative(int i);

    public static native int shrinkMallocNative(int i, int i2);

    public static native int shrinkRegionNative(int i);

    public static native int shrinkWebviewNative();

    public static synchronized boolean ensureInited() {
        if (!sInited && JatoNativeLoader.loadLibrary()) {
            sInited = true;
        }
        return sInited;
    }
}
