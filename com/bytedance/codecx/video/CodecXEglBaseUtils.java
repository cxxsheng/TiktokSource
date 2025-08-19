package com.bytedance.codecx.video;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.bytedance.codecx.video.EglBase;

/* loaded from: classes48.dex */
public class CodecXEglBaseUtils {
    public static EGLContext getCurrentContext() {
        return EGL14.eglGetCurrentContext();
    }

    public static int getPreferredEglVersion() {
        return EglBase.EglVersion.getPreferredEglVersion();
    }

    public static void setPreferredEglVersion(int i) {
        EglBase.EglVersion.setPreferredEglVersion(i);
    }

    public static void releaseEGLBase(EglBase eglBase) {
        if (eglBase != null) {
            eglBase.release();
        }
    }

    public static EglBase.Context getEGLBaseContext(EglBase eglBase) {
        if (eglBase != null) {
            return eglBase.getEglBaseContext();
        }
        return null;
    }

    public static long getNativeContextFromEGLBaseContext(EglBase.Context context) {
        if (context != null) {
            return context.getNativeEglContext();
        }
        return 0L;
    }

    public static long getNativeEGLContext(EGLContext eGLContext) {
        if (eGLContext == null) {
            return 0L;
        }
        return eGLContext.getNativeHandle();
    }

    public static EglBase createEGLBase(EGLContext eGLContext) {
        if (eGLContext != EGL14.EGL_NO_CONTEXT && eGLContext != null) {
            return EglBase.CC.createEgl14(eGLContext, EglBase.CC.getEGLConfig(getPreferredEglVersion(), EglBase.Config.CONFIG_PLAIN));
        }
        return EglBase.CC.createEgl14(EglBase.CC.getEGLConfig(getPreferredEglVersion(), EglBase.Config.CONFIG_PLAIN));
    }
}
