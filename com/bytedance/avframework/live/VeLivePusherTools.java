package com.bytedance.avframework.live;

import android.opengl.EGL14;
import android.opengl.EGLContext;

/* loaded from: classes8.dex */
public class VeLivePusherTools {
    public static EGLContext context;

    public static native void nativeSetEGLContext(long j);

    public static native void nativeSetEGLVersion(int i);

    public static native void nativeSetupClassLoader();

    public static void setEGLVersion(int i) {
    }

    static {
        nativeSetupClassLoader();
    }

    public static void setEGLContextFromNative() {
        context = EGL14.eglGetCurrentContext();
    }

    public static EGLContext getEGLContext() {
        if (context == null) {
            nativeSetEGLContext(0L);
        }
        return context;
    }

    public static void setEGLContext(EGLContext eGLContext) {
        context = eGLContext;
        if (eGLContext != null) {
            nativeSetEGLContext(eGLContext.getNativeHandle());
        }
    }
}
