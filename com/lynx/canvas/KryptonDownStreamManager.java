package com.lynx.canvas;

import X.C1792260wdB;
import android.graphics.RectF;
import android.os.Looper;
import android.view.Surface;
import com.GlobalProxyLancet;

/* loaded from: classes30.dex */
public class KryptonDownStreamManager {
    public static native long nativeAddSurface(long j, String str, Surface surface, int i, int i2, int i3, float f, float f2, float f3, float f4, int i4);

    public static native void nativeRemoveSurface(long j, String str, long j2);

    public static KryptonDownStreamManager getInstance() {
        return C1792260wdB.LIZ;
    }

    public KryptonDownStreamManager() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
        } else {
            throw new IllegalStateException("KryptonDownStreamManager should be used on main thread only.");
        }
    }

    public void removeDownStreamSurface(KryptonApp kryptonApp, String str, long j) {
        long jNewNativeWeakPtr = kryptonApp.newNativeWeakPtr();
        if (jNewNativeWeakPtr == 0) {
            KryptonLLog.e("KryptonDownStreamManager", "canvas app weak ptr is nullptr.");
        } else {
            nativeRemoveSurface(jNewNativeWeakPtr, str, j);
        }
    }

    public long addDownStreamSurface(KryptonApp kryptonApp, String str, Surface surface, int i, int i2, SurfaceScaleMode surfaceScaleMode, RectF rectF) {
        return LIZ(kryptonApp, str, surface, i, i2, surfaceScaleMode, rectF, 0);
    }

    public static long LIZ(KryptonApp kryptonApp, String str, Surface surface, int i, int i2, SurfaceScaleMode surfaceScaleMode, RectF rectF, int i3) {
        long jNewNativeWeakPtr = kryptonApp.newNativeWeakPtr();
        if (jNewNativeWeakPtr == 0) {
            KryptonLLog.e("KryptonDownStreamManager", "canvas app weak ptr is nullptr.");
            return 0L;
        }
        if (surfaceScaleMode == SurfaceScaleMode.SCALE_TO_FILL_WITH_SOURCE_CROP) {
            if (rectF != null) {
                return nativeAddSurface(jNewNativeWeakPtr, str, surface, i, i2, surfaceScaleMode.value, rectF.left, (1.0f - rectF.top) - rectF.height(), rectF.width(), rectF.height(), i3);
            }
            throw new IllegalArgumentException("sourceRect must be passed if use SCALE_TO_FILL_WITH_SOURCE_CROP");
        }
        return nativeAddSurface(jNewNativeWeakPtr, str, surface, i, i2, surfaceScaleMode.value, 0.0f, 0.0f, 0.0f, 0.0f, i3);
    }
}
