package com.bytedance.velivepusher.core;

import X.C1786950wUc;
import X.C2268691DkG;
import X.C470270IPm;
import Y.ACallableS422S0100000_35;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.velivepusher.core.CoreSurfaceTextureCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class CoreSurfaceTextureCallback implements SurfaceTexture.OnFrameAvailableListener {
    public DelegateOnFrameAvailableListener _d_p;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public final EGLContext eglSharedContext;
    public EGLSurface eglSurface;
    public SurfaceTexture mCameraSurfaceTexture;
    public boolean mEnable;
    public boolean mReleased;
    public float mRotation;
    public final Object mStatusFence = new Object();
    public final float[] mTexMatrix;
    public final C470270IPm mVideoFrameStatistics;
    public final long nativeHandler;
    public int oesTextureId;
    public final Handler threadHandler;

    private native void nativeOnFrameAvailable(int i, float[] fArr, float[] fArr2, long j, long j2);

    public native void nativeSendEOSEvent(long j);

    private Handler getGLHandlerFromNative() {
        return this.threadHandler;
    }

    private int getOESTextureFromNative() {
        return this.oesTextureId;
    }

    private long getEGLContextFromNative() {
        return this.eglContext.getNativeHandle();
    }

    private float[] getInputPrjMatrix() {
        Matrix matrix = new Matrix();
        matrix.reset();
        return C1786950wUc.LIZ(matrix);
    }

    private synchronized void release() {
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        setEnable(false);
        C2268691DkG.LIZ(this.threadHandler, new ACallableS422S0100000_35(new Runnable() { // from class: X.0wUa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CoreSurfaceTextureCallback coreSurfaceTextureCallback = this.a;
                coreSurfaceTextureCallback.nativeSendEOSEvent(coreSurfaceTextureCallback.nativeHandler);
                this.a.releaseOnGLThread();
            }
        }, 17));
    }

    public int getFps() {
        float size;
        C470270IPm c470270IPm = this.mVideoFrameStatistics;
        synchronized (c470270IPm.LIZ) {
            c470270IPm.LIZIZ();
            if (!((ArrayList) c470270IPm.LIZ).isEmpty()) {
                size = (((ArrayList) c470270IPm.LIZ).size() * 1000.0f) / c470270IPm.LIZIZ;
            } else {
                size = 0.0f;
            }
        }
        return (int) size;
    }

    public void releaseOnGLThread() {
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.mCameraSurfaceTexture, null);
        this.mCameraSurfaceTexture.release();
        this.mCameraSurfaceTexture = null;
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(this.eglDisplay, this.eglSurface);
        EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
    }

    private float[] getInputTexMatrix() {
        Matrix matrix;
        Matrix matrix2 = new Matrix();
        matrix2.reset();
        this.mCameraSurfaceTexture.getTransformMatrix(this.mTexMatrix);
        if (this.mRotation != 0.0f) {
            matrix2.preTranslate(0.5f, 0.5f);
            matrix2.preRotate(-this.mRotation);
            matrix2.preTranslate(-0.5f, -0.5f);
        }
        float[] fArr = this.mTexMatrix;
        if (fArr == null) {
            matrix = null;
        } else {
            float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
            matrix = new Matrix();
            matrix.setValues(fArr2);
        }
        matrix2.preConcat(matrix);
        matrix2.preTranslate(0.5f, 0.5f);
        matrix2.preScale(1.0f, -1.0f);
        matrix2.preTranslate(-0.5f, -0.5f);
        return C1786950wUc.LIZ(matrix2);
    }

    public void initEGLOnGLThread() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.eglDisplay = eGLDisplayEglGetDisplay;
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(this.eglDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.eglContext = EGL14.eglCreateContext(this.eglDisplay, eGLConfig, this.eglSharedContext, new int[]{12440, 3, 12344}, 0);
        this.eglSurface = EGL14.eglCreatePbufferSurface(this.eglDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12376, 1, 12344}, 0);
        EGL14.eglQueryContext(this.eglDisplay, this.eglContext, 12440, new int[1], 0);
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglSurface;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
    }

    private void setRotation(int i) {
        this.mRotation = i;
    }

    private void setEnable(boolean z) {
        if (this.mEnable != z) {
            synchronized (this.mStatusFence) {
                this.mEnable = z;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (!this.mReleased) {
            surfaceTexture.updateTexImage();
            if (this.mEnable) {
                synchronized (this.mStatusFence) {
                    if (this.mEnable) {
                        this.mVideoFrameStatistics.LIZ();
                        nativeOnFrameAvailable(this.oesTextureId, getInputTexMatrix(), getInputPrjMatrix(), this.mCameraSurfaceTexture.getTimestamp() / 1000, this.nativeHandler);
                    }
                }
            }
        }
    }

    private SurfaceTexture initFromNative(final int i, final int i2) {
        SurfaceTexture surfaceTexture = this.mCameraSurfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        C2268691DkG.LIZ(this.threadHandler, new ACallableS422S0100000_35(new Runnable() { // from class: X.0Ojr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                CoreSurfaceTextureCallback coreSurfaceTextureCallback = this.c;
                int i3 = iArr[0];
                coreSurfaceTextureCallback.oesTextureId = i3;
                GLES20.glBindTexture(36197, i3);
                GLES20.glTexParameterf(36197, 10241, 9729.0f);
                GLES20.glTexParameterf(36197, 10240, 9729.0f);
                GLES20.glTexParameteri(36197, 10242, 33071);
                GLES20.glTexParameteri(36197, 10243, 33071);
                this.c.mCameraSurfaceTexture = new SurfaceTexture(this.c.oesTextureId);
                this.c.mCameraSurfaceTexture.setDefaultBufferSize(i2, i);
                CoreSurfaceTextureCallback coreSurfaceTextureCallback2 = this.c;
                TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(coreSurfaceTextureCallback2.mCameraSurfaceTexture, coreSurfaceTextureCallback2, coreSurfaceTextureCallback2.threadHandler);
            }
        }, 17));
        return this.mCameraSurfaceTexture;
    }

    public CoreSurfaceTextureCallback(EGLContext eGLContext, long j) {
        this.nativeHandler = j;
        this.eglSharedContext = eGLContext;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CoreSurfaceTextureCallback");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "CoreSurfaceTextureCallback_<init>_threadHandler");
        this.threadHandler = transmitHandler;
        C2268691DkG.LIZ(transmitHandler, new ACallableS422S0100000_35(new Runnable() { // from class: X.0wUb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.initEGLOnGLThread();
            }
        }, 17));
        this.mTexMatrix = new float[16];
        this.mVideoFrameStatistics = new C470270IPm();
    }
}
