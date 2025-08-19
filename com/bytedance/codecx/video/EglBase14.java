package com.bytedance.codecx.video;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.os.Build;
import android.view.Surface;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes48.dex */
public class EglBase14 implements EglBase {
    public static final int CURRENT_SDK_VERSION = Build.VERSION.SDK_INT;
    public static int egl14ContextCount;
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public EGLSurface eglSurface = EGL14.EGL_NO_SURFACE;
    public int glesVersion = -1;

    public static class Context implements EglBase.Context {
        public final EGLContext egl14Context;
        public final int glesVersion;

        @Override // com.bytedance.codecx.video.EglBase.Context
        public javax.microedition.khronos.egl.EGLContext getEgl10Context() {
            return null;
        }

        @Override // com.bytedance.codecx.video.EglBase.Context
        public EGLContext getEgl14Context() {
            return this.egl14Context;
        }

        @Override // com.bytedance.codecx.video.EglBase.Context
        public int getGLESVersion() {
            return this.glesVersion;
        }

        @Override // com.bytedance.codecx.video.EglBase.Context
        public long getNativeEglContext() {
            if (EglBase14.CURRENT_SDK_VERSION >= 21) {
                return this.egl14Context.getNativeHandle();
            }
            return this.egl14Context.getHandle();
        }

        public Context(EGLContext eGLContext) {
            this.egl14Context = eGLContext;
            this.glesVersion = 2;
        }

        public Context(EGLContext eGLContext, int i) {
            this.egl14Context = eGLContext;
            this.glesVersion = i;
        }
    }

    @Override // com.bytedance.codecx.video.EglBase
    public EGLDisplay getDisplay() {
        return this.eglDisplay;
    }

    @Override // com.bytedance.codecx.video.EglBase
    public int getGLESVersion() {
        return this.glesVersion;
    }

    @Override // com.bytedance.codecx.video.EglBase
    public EGLSurface getSurface() {
        return this.eglSurface;
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    @Override // com.bytedance.codecx.video.EglBase
    public Context getEglBaseContext() {
        return new Context(this.eglContext, this.glesVersion);
    }

    @Override // com.bytedance.codecx.video.EglBase
    public boolean hasSurface() {
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void releaseSurface() {
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.eglDisplay, eGLSurface);
            this.eglSurface = EGL14.EGL_NO_SURFACE;
        }
    }

    @Override // com.bytedance.codecx.video.EglBase
    public int surfaceHeight() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, iArr, 0);
        return iArr[0];
    }

    @Override // com.bytedance.codecx.video.EglBase
    public int surfaceWidth() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, iArr, 0);
        return iArr[0];
    }

    private void checkIsNotReleased() {
        if (this.eglDisplay != EGL14.EGL_NO_DISPLAY && this.eglContext != EGL14.EGL_NO_CONTEXT && this.eglConfig != null) {
        } else {
            throw new RuntimeException("This object has been released");
        }
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void detachCurrent() {
        if (EglBase.EglLock.enableEglLock) {
            synchronized (EglBase.lock) {
                eglDetachCurrent();
            }
            return;
        }
        eglDetachCurrent();
    }

    private void eglDetachCurrent() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eglDetachCurrent failed: 0x");
        sb.append(Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    private void eglMakeCurrent() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglSurface;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eglMakeCurrent failed: 0x");
        sb.append(Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static boolean isEGL14Supported() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SDK version: ");
        int i = CURRENT_SDK_VERSION;
        sb.append(i);
        sb.append(". isEGL14Supported: ");
        if (i >= 18) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (i >= 18) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface != EGL14.EGL_NO_SURFACE) {
            if (EglBase.EglLock.enableEglLock) {
                synchronized (EglBase.lock) {
                    eglMakeCurrent();
                }
                return;
            }
            eglMakeCurrent();
            return;
        }
        throw new RuntimeException("No EGLSurface - can't make current");
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void swapBuffers() {
        checkIsNotReleased();
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            if (EglBase.EglLock.enableEglLock) {
                synchronized (EglBase.lock) {
                    EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
                }
                return;
            }
            EGL14.eglSwapBuffers(this.eglDisplay, eGLSurface);
            return;
        }
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }

    public static EGLDisplay getEglDisplay() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                return eGLDisplayEglGetDisplay;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to initialize EGL14: 0x");
            sb.append(Integer.toHexString(EGL14.eglGetError()));
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unable to get EGL14 display: 0x");
        sb2.append(Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void release() {
        checkIsNotReleased();
        releaseSurface();
        detachCurrent();
        EglBase.CC.eglContextDestoryStart();
        EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
        EglBase.CC.eglContextDestoryEnd();
        if (!GlReleaseThreadByPass.isEglReleaseThreadByPass()) {
            EGL14.eglReleaseThread();
        }
        EGL14.eglTerminate(this.eglDisplay);
        this.eglContext = EGL14.EGL_NO_CONTEXT;
        this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        this.eglConfig = null;
        egl14ContextCount--;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EGL14 context destroy. current count is:");
        sb.append(egl14ContextCount);
        CodecXLogging.w("EglBase14", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void createSurface(SurfaceTexture surfaceTexture) {
        createSurfaceInternal(surfaceTexture);
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void createSurface(Surface surface) {
        createSurfaceInternal(surface);
    }

    private void createSurfaceInternal(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new IllegalStateException("Input must be either a Surface or SurfaceTexture");
        }
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) {
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, obj, new int[]{12344}, 0);
            this.eglSurface = eGLSurfaceEglCreateWindowSurface;
            if (eGLSurfaceEglCreateWindowSurface != EGL14.EGL_NO_SURFACE) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to create window surface: 0x");
            sb.append(Integer.toHexString(EGL14.eglGetError()));
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("Already has an EGLSurface");
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void swapBuffers(long j) {
        checkIsNotReleased();
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            if (EglBase.EglLock.enableEglLock) {
                synchronized (EglBase.lock) {
                    EGLExt.eglPresentationTimeANDROID(this.eglDisplay, this.eglSurface, j);
                    EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
                }
                return;
            }
            EGLExt.eglPresentationTimeANDROID(this.eglDisplay, eGLSurface, j);
            EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
            return;
        }
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }

    public EglBase14(Context context, int[] iArr) {
        init(EglBase.EglVersion.getPreferredEglVersion(), context, iArr);
    }

    public static EGLConfig getEglConfig(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
            if (iArr2[0] > 0) {
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig != null) {
                    return eGLConfig;
                }
                throw new RuntimeException("eglChooseConfig returned null");
            }
            throw new RuntimeException("Unable to find any matching EGL config");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eglChooseConfig failed: 0x");
        sb.append(Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.codecx.video.EglBase
    public void createPbufferSurface(int i, int i2) {
        checkIsNotReleased();
        if (this.eglSurface == EGL14.EGL_NO_SURFACE) {
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, i, 12374, i2, 12344}, 0);
            this.eglSurface = eGLSurfaceEglCreatePbufferSurface;
            if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to create pixel buffer surface with size ");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append(": 0x");
            sb.append(Integer.toHexString(EGL14.eglGetError()));
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("Already has an EGLSurface");
    }

    public EglBase14(int i, Context context, int[] iArr) {
        init(i, context, iArr);
    }

    private void init(int i, Context context, int[] iArr) {
        this.glesVersion = i;
        EGLDisplay eglDisplay = getEglDisplay();
        this.eglDisplay = eglDisplay;
        try {
            EGLConfig eglConfig = getEglConfig(eglDisplay, iArr);
            this.eglConfig = eglConfig;
            this.eglContext = createEglContext(context, i, this.eglDisplay, eglConfig);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.egl2", "in", "java/lang/RuntimeException", ProfileManager.VERSION);
            if (i == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EGL14 GLES3 context create failed: ");
                sb.append(e.toString());
                sb.append(". trying falback to EGLS2");
                CodecXLogging.w("EglBase14", StringBuilderCache.release(sb));
                EGLConfig eglConfig2 = getEglConfig(this.eglDisplay, EglBase.CC.createModifiedEGLConfigArray(iArr, 12352, 64, 4));
                this.eglConfig = eglConfig2;
                this.eglContext = createEglContext(context, 2, this.eglDisplay, eglConfig2);
                return;
            }
            CodecXLogging.w("EglBase14", "EGL14 GLES context create failed.");
            throw e;
        }
    }

    public static EGLContext createEglContext(Context context, int i, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContext;
        EGLContext eGLContextEglCreateContext;
        if (context != null && context.egl14Context == EGL14.EGL_NO_CONTEXT) {
            throw new RuntimeException("Invalid sharedContext");
        }
        int[] iArr = {12440, i, 12344};
        if (context == null || (eGLContext = context.egl14Context) == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        synchronized (EglBase.lock) {
            eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr, 0);
        }
        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
            egl14ContextCount++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EGL14 context create. current count is:");
            sb.append(egl14ContextCount);
            CodecXLogging.w("EglBase14", StringBuilderCache.release(sb));
            return eGLContextEglCreateContext;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Failed to create EGL context: 0x");
        sb2.append(Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }
}
