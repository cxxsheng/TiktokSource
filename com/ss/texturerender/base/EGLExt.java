package com.ss.texturerender.base;

import O.O;
import android.hardware.HardwareBuffer;
import android.opengl.EGLDisplay;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes47.dex */
public class EGLExt {
    public static boolean isLibLoaded;

    public static native int nAddReleaseFence();

    public static native int nBindHardwareBufferToTexture(long j, HardwareBuffer hardwareBuffer, int i, int i2);

    public static native long nCreateEGLImage(HardwareBuffer hardwareBuffer);

    public static native HardwareBuffer nCreateHardwareBuffer(int i, int i2, int i3, int i4, long j);

    public static native long nCreateHardwareBufferEglPool(int i);

    public static native void nDestroyEGLImage(long j);

    public static native void nDestroyHardwareBuffer(HardwareBuffer hardwareBuffer);

    public static native void nDestroyHardwareBufferEglPool(long j);

    public static native int nGetOrCreateTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3);

    public static native int nGetTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3, int i4);

    public static native int nGlEGLImageTargetTexture2DOES(int i, long j);

    public static native int nSyncForRelease(int i, long j);

    public static int addReleaseFence() {
        return nAddReleaseFence();
    }

    static {
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("texturerender_native");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.ba.EGLExt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(-1, "EGLExt", O.C("load texturerender_native fail,error:", e.toString()));
            }
        } finally {
            TextureRenderLog.d(-1, "EGLExt", "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public static void destroyEGLImage(long j) {
        nDestroyEGLImage(j);
    }

    public static void destroyHardwareBuffer(HardwareBuffer hardwareBuffer) {
        nDestroyHardwareBuffer(hardwareBuffer);
    }

    public static long createEGLImage(HardwareBuffer hardwareBuffer) {
        return nCreateEGLImage(hardwareBuffer);
    }

    public static long createHardwareBufferEglPool(int i) {
        if (isLibLoaded && i > 0) {
            return nCreateHardwareBufferEglPool(i);
        }
        return -1L;
    }

    public static void destroyHardwareBufferEglPool(long j) {
        if (j != 0) {
            nDestroyHardwareBufferEglPool(j);
        }
    }

    public static int glEGLImageTargetTexture2DOES(int i, long j) {
        return nGlEGLImageTargetTexture2DOES(i, j);
    }

    public static int syncForRelease(int i, long j) {
        return nSyncForRelease(i, j);
    }

    public static int bindHardwareBufferToTexture(EGLDisplay eGLDisplay, HardwareBuffer hardwareBuffer, int i, int i2) {
        if (eGLDisplay != null && hardwareBuffer != null && i != 0 && isLibLoaded) {
            return nBindHardwareBufferToTexture(eGLDisplay.getNativeHandle(), hardwareBuffer, i, i2);
        }
        return -1;
    }

    public static HardwareBuffer createHardwareBuffer(int i, int i2, int i3, int i4, long j) {
        return nCreateHardwareBuffer(i, i2, i3, i4, j);
    }

    public static int getOrCreateTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3) {
        if (j != 0 && hardwareBuffer != null) {
            return nGetOrCreateTextureByHardwareBuffer(j, hardwareBuffer, i, i2, i3);
        }
        return -1;
    }

    public static int getTextureByHardwareBuffer(long j, HardwareBuffer hardwareBuffer, int i, int i2, int i3, int i4) {
        if (j != 0 && hardwareBuffer != null) {
            return nGetTextureByHardwareBuffer(j, hardwareBuffer, i, i2, i3, i4);
        }
        return -1;
    }
}
