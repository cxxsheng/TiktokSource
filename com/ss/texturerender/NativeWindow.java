package com.ss.texturerender;

import O.O;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes46.dex */
public class NativeWindow {
    public static boolean isLibLoaded;
    public final String TAG;
    public long mHandle;
    public Surface mSurface;
    public int mTexType;

    public static native int nativeGetFormat(Surface surface);

    public static native int nativeGetHeight(long j);

    public static native int nativeGetSurfaceFormat(long j);

    public static native int nativeGetWidth(long j);

    public static native int nativeReleaseSurface(long j);

    public static native int nativeSetBuffersGeometry(long j, int i, int i2, int i3);

    public static native long nativeSetSurface(Surface surface);

    public int getHeight() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetHeight(j);
    }

    public int getSurfaceFormat() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetSurfaceFormat(j);
    }

    public int getWidth() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        return nativeGetWidth(j);
    }

    public int releaseWindow() {
        long j = this.mHandle;
        if (j <= 0) {
            return -1;
        }
        int iNativeReleaseSurface = nativeReleaseSurface(j);
        this.mHandle = 0L;
        return iNativeReleaseSurface;
    }

    static {
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("texturerender_native");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.NativeWindow", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(-1, "TR_NativeWindow", O.C("load texturerender_native fail,error:", e.toString()));
            }
        } finally {
            TextureRenderLog.d(-1, "TR_NativeWindow", "load texturerender_native success");
            isLibLoaded = true;
        }
    }

    public static int getFormat(Surface surface) {
        if (!isLibLoaded) {
            TextureRenderLog.d(-1, "TR_NativeWindow", "lib not loaded");
            return -1;
        }
        return nativeGetFormat(surface);
    }

    public NativeWindow(int i, Surface surface) {
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        if (!isLibLoaded) {
            TextureRenderLog.d(this.mTexType, logTag, "lib not loaded");
            return;
        }
        this.mSurface = surface;
        this.mHandle = nativeSetSurface(surface);
        this.mTexType = i;
    }

    public int setBuffersGeometry(int i, int i2, int i3) {
        if (this.mHandle <= 0) {
            return -1;
        }
        int i4 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBuffersGeometry,w:");
        sb.append(i);
        sb.append(",h:");
        sb.append(i2);
        sb.append(",fmt:");
        sb.append(i3);
        TextureRenderLog.d(i4, str, StringBuilderCache.release(sb));
        return nativeSetBuffersGeometry(this.mHandle, i, i2, i3);
    }
}
