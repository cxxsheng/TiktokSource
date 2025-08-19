package com.bytedance.common.jato.gfx;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class RenderThreadUnblockOpt {
    public static native int nativeUnblockRenderThreadTask(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void unblockTask(int i) {
        nativeUnblockRenderThreadTask(i);
    }
}
