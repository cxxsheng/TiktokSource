package com.ss.android.ttve.nativePort;

/* loaded from: classes30.dex */
public class TEGLGlobalContext {
    public static native void nativeSetGLVersion(int i);

    public static native void nativeSetMaxRenderSize(int i, int i2);

    static {
        TECodecNativeLibsLoader.LIZJ();
    }
}
