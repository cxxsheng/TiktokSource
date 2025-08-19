package com.ss.avframework.opengl;

import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes8.dex */
public class GlUtil {
    public static int sFilterType = -1;

    public static native int nativeAttachThreadToOpenGl(long j, int i, long j2);

    public static native long nativeCheckGLSyncor();

    public static native void nativeDetachThreadToOpenGl();

    public static native boolean nativeIsOpenGlThread();

    public static native void nativeWaitGLSyncor(long j, boolean z);

    public static long checkGLSyncor() {
        return nativeCheckGLSyncor();
    }

    public static boolean nativeAttachThreadToOpenGl() {
        if (nativeAttachThreadToOpenGl(GLThreadManager.getNativeEGLContext(), 0, 0L) == 0) {
            return false;
        }
        return true;
    }

    public static void clearAllGLError() {
        boolean z = true;
        String strRelease = "";
        int i = 0;
        while (z) {
            int i2 = i + 1;
            if (i >= 10) {
                break;
            }
            try {
                checkAnyGLES2Error("clearAllGLError");
                z = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ope44.glu", "clealgler", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("|");
                sb.append(e.getMessage());
                strRelease = StringBuilderCache.release(sb);
            }
            i = i2;
        }
        if (!TextUtils.isEmpty(strRelease)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearAllGLError:");
            sb2.append(strRelease);
            AVLog.logKibana(6, "GlUtil", StringBuilderCache.release(sb2), new AndroidRuntimeException("clearAllGLError"));
        }
    }

    public static int getFilterType(int i) {
        int i2 = sFilterType;
        if (i2 != 9729 && i2 != 9728) {
            return i;
        }
        return i2;
    }

    public static void setFilterType(int i) {
        if (i == 9729 || i == 9728) {
            sFilterType = i;
        }
    }

    public static void checkNoGLES2Error(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": GLES20 error: ");
        sb.append(iGlGetError);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static void checkNoGLES3Error(String str) {
        int iGlGetError = GLES30.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": GLES30 error: ");
        sb.append(iGlGetError);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static int generateTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        GLES20.glTexParameterf(i, 10241, getFilterType(9729));
        GLES20.glTexParameterf(i, 10240, getFilterType(9729));
        GLES20.glTexParameterf(i, 10242, 33071.0f);
        GLES20.glTexParameterf(i, 10243, 33071.0f);
        GLES20.glPixelStorei(3317, 2);
        checkNoGLES2Error("generateTexture");
        return i2;
    }

    public static int getFilterTypeFromName(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2025410270:
                if (!str.equals("linear_mipmap_linear")) {
                    return 9729;
                }
                return 9987;
            case -1580272728:
                if (!str.equals("nearest_mipmap_nearest")) {
                    return 9729;
                }
                return 9984;
            case -1009299967:
                if (!str.equals("linear_mipmap_nearest")) {
                    return 9729;
                }
                return 9985;
            case -796902757:
                if (!str.equals("nearest_mipmap_linear")) {
                    return 9729;
                }
                return 9986;
            case 1825779806:
                if (!str.equals("nearest")) {
                    return 9729;
                }
                return 9728;
            default:
                return 9729;
        }
    }

    public static void checkAnyGLES2Error(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            if (EGL14.eglGetCurrentDisplay() != EGL14.EGL_NO_DISPLAY) {
                if (EGL14.eglGetCurrentContext() != EGL14.EGL_NO_CONTEXT) {
                    int iGlGetError = GLES20.glGetError();
                    if (iGlGetError == 0) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GLES error:");
                    sb.append(str);
                    sb.append(" (code :");
                    sb.append(iGlGetError);
                    sb.append(")");
                    throw new AndroidRuntimeException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Bad EGL context:");
                sb2.append(str);
                throw new AndroidRuntimeException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Bad EGL display:");
            sb3.append(str);
            throw new AndroidRuntimeException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("EGL error: ");
        sb4.append(str);
        sb4.append(" (code :");
        sb4.append(iEglGetError);
        sb4.append(")");
        throw new AndroidRuntimeException(StringBuilderCache.release(sb4));
    }

    public static void waitGLSyncor(long j, boolean z) {
        nativeWaitGLSyncor(j, z);
    }
}
