package com.ss.texturerender.base;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.effect.EffectConfig;
import java.util.Arrays;

/* loaded from: classes47.dex */
public class EGLRuntime {
    public EGLConfig eglConfig;
    public EGLContext eglContext;
    public EGLDisplay eglDisplay;
    public EGLSurface eglDummySurface;
    public long mDrawingObjectId;
    public ErrorCallback mErrorCallback;
    public int mGLMinorVersion;
    public volatile EGLConfig mSharedEglConfig;
    public volatile EGLContext mSharedEglContext;
    public int mTexType;
    public boolean mUseGL3;
    public int mIsSupport2020PQ = -1;
    public int mEGLContextClientVersion = 2;
    public int mGLMajorVersion = 2;
    public int mBitDepth = 8;
    public final String LOG_TAG = TextureRenderLog.getLogTag(this);

    public interface ErrorCallback {
        void onError(EGLRuntime eGLRuntime, int i, String str);
    }

    public long getDrawingObjectId() {
        return this.mDrawingObjectId;
    }

    public int getGLMajorVersion() {
        return this.mGLMajorVersion;
    }

    public int getGLMinorVersion() {
        return this.mGLMinorVersion;
    }

    public String toString() {
        return this.LOG_TAG;
    }

    private EGLDisplay getDefaultDisplay() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            notifyEGLError(0, "egl get display failed");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            notifyEGLError(0, "eglInitialize failed");
            return null;
        }
        return eGLDisplayEglGetDisplay;
    }

    private int[] getRGB565Attributes() {
        return new int[]{12352, 4, 12324, 5, 12323, 6, 12322, 5, 12344};
    }

    private int[] getRGB10Attributes() {
        return new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 13113, 13114, 12344};
    }

    private int[] getRGB888Attributes() {
        return new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344};
    }

    private boolean isSupportGL3EGL() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay == null || eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return false;
        }
        int[] iArr = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplay, new int[]{12352, 64, 12344}, 0, new EGLConfig[1], 0, 1, iArr, 0) || iArr[0] <= 0) {
            return false;
        }
        return true;
    }

    public int isSupportBt2020PQ() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay == null) {
            return -1;
        }
        int i = this.mIsSupport2020PQ;
        if (i >= 0) {
            return i;
        }
        String strEglQueryString = EGL14.eglQueryString(eGLDisplay, 12373);
        if (!TextUtils.isEmpty(strEglQueryString) && strEglQueryString.contains("EGL_EXT_gl_colorspace_bt2020_pq")) {
            this.mIsSupport2020PQ = 1;
        } else {
            this.mIsSupport2020PQ = 0;
        }
        return this.mIsSupport2020PQ;
    }

    private EGLConfig chooseEglConfig() {
        int i = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[][] iArr2 = {getRGB10Attributes(), getRGB888Attributes(), getRGB565Attributes()};
        if (this.mBitDepth > 8) {
            i = 0;
        }
        do {
            if (EGL14.eglChooseConfig(this.eglDisplay, iArr2[i], 0, eGLConfigArr, 0, 1, iArr, 0) && iArr[0] > 0) {
                int i2 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("chooseConfig:");
                sb.append(Arrays.toString(iArr2[i]));
                TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
                return eGLConfigArr[0];
            }
            i++;
        } while (i < 3);
        notifyEGLError(0, "eglChooseConfig failed");
        return null;
    }

    private boolean isSupportGL3() {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        boolean z = false;
        try {
            Context context = TextureRenderManager.getManager().getContext();
            if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null) {
                if (deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                    z = true;
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "gles version: " + deviceConfigurationInfo.reqGlEsVersion + ", isSupportGL3: " + z);
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ba.EGLRuntime", "isSupportGL3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return z;
    }

    public void deinitEGL() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return;
        }
        try {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.eglDummySurface;
            if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.eglDisplay, eGLSurface2);
                this.eglDummySurface = EGL14.EGL_NO_SURFACE;
            }
            EGLContext eGLContext = this.eglContext;
            if (eGLContext != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(this.eglDisplay, eGLContext);
                this.eglContext = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglTerminate(this.eglDisplay);
            this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ba.EGLRuntime", "deinitEGL", "java/lang/Exception", ProfileManager.VERSION);
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "OpenGL deinit OK.");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:21:0x0064, B:24:0x006d, B:26:0x0079, B:23:0x0068), top: B:32:0x0064 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int initEGL() {
        /*
            r7 = this;
            android.opengl.EGLDisplay r0 = r7.getDefaultDisplay()
            r7.eglDisplay = r0
            r6 = -1
            if (r0 != 0) goto La
            return r6
        La:
            android.opengl.EGLConfig r0 = r7.mSharedEglConfig
            if (r0 == 0) goto L17
            android.opengl.EGLConfig r0 = r7.mSharedEglConfig
            r7.eglConfig = r0
        L12:
            android.opengl.EGLConfig r0 = r7.eglConfig
            if (r0 != 0) goto L1e
            return r6
        L17:
            android.opengl.EGLConfig r0 = r7.chooseEglConfig()
            r7.eglConfig = r0
            goto L12
        L1e:
            android.opengl.EGLContext r0 = r7.mSharedEglContext
            r5 = 0
            if (r0 == 0) goto L47
            r1 = 3
            r7.mEGLContextClientVersion = r1
            int[] r3 = new int[r1]
            r0 = 12440(0x3098, float:1.7432E-41)
            r3[r5] = r0
            r0 = 1
            r3[r0] = r1
            r1 = 2
            r0 = 12344(0x3038, float:1.7298E-41)
            r3[r1] = r0
            android.opengl.EGLDisplay r2 = r7.eglDisplay
            android.opengl.EGLConfig r1 = r7.mSharedEglConfig
            android.opengl.EGLContext r0 = r7.mSharedEglContext
            android.opengl.EGLContext r0 = android.opengl.EGL14.eglCreateContext(r2, r1, r0, r3, r5)
            r7.eglContext = r0
        L40:
            android.opengl.EGLContext r1 = r7.eglContext
            android.opengl.EGLContext r0 = android.opengl.EGL14.EGL_NO_CONTEXT
            if (r1 != r0) goto L52
            return r6
        L47:
            android.opengl.EGLDisplay r1 = r7.eglDisplay
            android.opengl.EGLConfig r0 = r7.eglConfig
            android.opengl.EGLContext r0 = r7.createContext(r1, r0)
            r7.eglContext = r0
            goto L40
        L52:
            r0 = 5
            int[] r2 = new int[r0]
            r2 = {x00be: FILL_ARRAY_DATA , data: [12375, 1, 12374, 1, 12344} // fill-array
            android.opengl.EGLDisplay r1 = r7.eglDisplay
            android.opengl.EGLConfig r0 = r7.eglConfig
            android.opengl.EGLSurface r1 = android.opengl.EGL14.eglCreatePbufferSurface(r1, r0, r2, r5)
            r7.eglDummySurface = r1
            if (r1 == 0) goto L68
            android.opengl.EGLSurface r0 = android.opengl.EGL14.EGL_NO_SURFACE     // Catch: java.lang.Exception -> La8
            if (r1 != r0) goto L6d
        L68:
            java.lang.String r0 = "create eglCreatePbufferSurface failed"
            r7.notifyEGLError(r5, r0)     // Catch: java.lang.Exception -> La8
        L6d:
            android.opengl.EGLDisplay r2 = r7.eglDisplay     // Catch: java.lang.Exception -> La8
            android.opengl.EGLSurface r1 = r7.eglDummySurface     // Catch: java.lang.Exception -> La8
            android.opengl.EGLContext r0 = r7.eglContext     // Catch: java.lang.Exception -> La8
            boolean r0 = android.opengl.EGL14.eglMakeCurrent(r2, r1, r1, r0)     // Catch: java.lang.Exception -> La8
            if (r0 != 0) goto L7e
            java.lang.String r0 = "eglMakeCurrent failed"
            r7.notifyEGLError(r5, r0)     // Catch: java.lang.Exception -> La8
        L7e:
            int r0 = r7.mEGLContextClientVersion
            r7.mGLMajorVersion = r0
            r7.mGLMinorVersion = r5
            int r3 = r7.mTexType
            java.lang.String r2 = r7.LOG_TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "gles version:"
            r1.append(r0)
            int r0 = r7.mGLMajorVersion
            r1.append(r0)
            java.lang.String r0 = "."
            r1.append(r0)
            int r0 = r7.mGLMinorVersion
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.texturerender.TextureRenderLog.i(r3, r2, r0)
            return r5
        La8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.texturerender.ba.EGLRuntime"
            java.lang.String r0 = "initEGL"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.String r0 = "create dummy env failed"
            r7.notifyEGLError(r5, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.base.EGLRuntime.initEGL():int");
    }

    public void setBitDepth(int i) {
        this.mBitDepth = i;
    }

    public void setUseGL3(boolean z) {
        this.mUseGL3 = z;
    }

    public boolean isCurrentObject(long j) {
        if (this.mDrawingObjectId == j) {
            return true;
        }
        return false;
    }

    public void setDrawingObjectId(long j) {
        this.mDrawingObjectId = j;
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDrawingObjectId:");
        sb.append(this.mDrawingObjectId);
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
    }

    public int clearSurface(Surface surface) {
        try {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create window surface from ");
            sb.append(surface);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, surface, new int[]{12344}, 0);
            if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                int i2 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create window surface failed");
                sb2.append(GLUtils.getEGLErrorString(EGL14.eglGetError()));
                TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
                return 0;
            }
            if (!EGL14.eglMakeCurrent(this.eglDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.eglContext)) {
                int i3 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("make current failed = ");
                sb3.append(eGLSurfaceEglCreateWindowSurface);
                TextureRenderLog.e(i3, str3, StringBuilderCache.release(sb3));
                return 0;
            }
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            EGL14.eglSwapBuffers(this.eglDisplay, eGLSurfaceEglCreateWindowSurface);
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLSurface eGLSurface = this.eglDummySurface;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext);
            EGL14.eglDestroySurface(this.eglDisplay, eGLSurfaceEglCreateWindowSurface);
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ba.EGLRuntime", "clesur", "java/lang/Exception", ProfileManager.VERSION);
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create current exception failed");
            return 0;
        }
    }

    private void notifyEGLError(int i, String str) {
        ErrorCallback errorCallback = this.mErrorCallback;
        if (errorCallback != null) {
            errorCallback.onError(this, i, str);
        }
    }

    public EGLRuntime(int i, ErrorCallback errorCallback) {
        this.mTexType = i;
        this.mErrorCallback = errorCallback;
    }

    private EGLContext createContext(EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        boolean zIsSupportGL3;
        int[] iArr;
        if (EffectConfig.sEnableEGLCheckSupportGL3V) {
            zIsSupportGL3 = isSupportGL3EGL();
        } else {
            zIsSupportGL3 = isSupportGL3();
        }
        if (this.mUseGL3 && zIsSupportGL3) {
            this.mEGLContextClientVersion = 3;
            iArr = new int[]{12440, 3, 12344};
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "use GL3");
        } else {
            this.mEGLContextClientVersion = 2;
            iArr = new int[]{12440, 2, 12344};
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "use GL2");
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            notifyEGLError(0, "eglcreateContext failed");
        }
        return eGLContextEglCreateContext;
    }

    public EGLRuntime(int i, ErrorCallback errorCallback, EGLContext eGLContext, EGLConfig eGLConfig) {
        this.mTexType = i;
        this.mErrorCallback = errorCallback;
        this.mSharedEglContext = eGLContext;
        this.mSharedEglConfig = eGLConfig;
    }
}
