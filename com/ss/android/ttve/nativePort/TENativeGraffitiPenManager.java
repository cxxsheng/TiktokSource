package com.ss.android.ttve.nativePort;

import X.C1765120vvP;
import android.view.Surface;
import com.ss.android.vesdk.VEGraffitiPenConfig;
import com.ss.android.vesdk.VEStickerBrushParam;
import com.ss.android.vesdk.VEStickerBrushState;

/* loaded from: classes30.dex */
public class TENativeGraffitiPenManager {
    public final String TAG = "[VEGraffitiPen]";
    public long mNativeHandle = nativeCreateHandle();

    private native long nativeCreateHandle();

    private native int nativeDeleteBrushFilter(long j, int i);

    private native int nativeDestroy(long j);

    private native String nativeGetDisplayPixelColor(long j, float f, float f2);

    private native int nativeInit(long j, VEGraffitiPenConfig vEGraffitiPenConfig);

    private native int nativeInsertBrushFilter(long j, String str, String[] strArr, int i, String str2);

    private native int nativePause(long j);

    private native void nativeSetDisplayState(long j, float f, float f2, float f3, int i, int i2);

    private native int nativeSetPreviewSurface(long j, Surface surface);

    private native int nativeSetPreviewSurfaceSize(long j, int i, int i2);

    private native int nativeStart(long j);

    private native float[] nativeTransformSurfacePointToCanvas(long j, float[] fArr);

    private native int nativeUpdateBrushFilter(long j, int i, VEStickerBrushParam vEStickerBrushParam, String str);

    private native int nativeUpdateInitConfig(long j, VEGraffitiPenConfig vEGraffitiPenConfig);

    private native int nativeUpdateStickerTransform(long j, int i, float f, int i2, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6);

    public native int nativeGetBrushStickerOutState(long j, int i, VEStickerBrushState vEStickerBrushState, boolean z);

    public int destroy() {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        int iNativeDestroy = nativeDestroy(j);
        this.mNativeHandle = 0L;
        return iNativeDestroy;
    }

    public int pause() {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativePause(j);
    }

    public int start() {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeStart(j);
    }

    public int deleteBrushFilter(int i) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeDeleteBrushFilter(j, i);
    }

    public int init(VEGraffitiPenConfig vEGraffitiPenConfig) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeInit(j, vEGraffitiPenConfig);
    }

    public int setPreviewSurface(Surface surface) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeSetPreviewSurface(j, surface);
    }

    public float[] transformSurfacePointToCanvas(float[] fArr) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return null;
        }
        return nativeTransformSurfacePointToCanvas(j, fArr);
    }

    public int updateInitConfig(VEGraffitiPenConfig vEGraffitiPenConfig) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeUpdateInitConfig(j, vEGraffitiPenConfig);
    }

    public String getDisplayPixelColor(float f, float f2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return "#########";
        }
        return nativeGetDisplayPixelColor(j, f, f2);
    }

    public int setPreviewSurfaceSize(int i, int i2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeSetPreviewSurfaceSize(j, i, i2);
    }

    public int getBrushStickerOutState(int i, VEStickerBrushState vEStickerBrushState, boolean z) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeGetBrushStickerOutState(j, i, vEStickerBrushState, z);
    }

    public int updateBrushFilter(int i, VEStickerBrushParam vEStickerBrushParam, String str) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeUpdateBrushFilter(j, i, vEStickerBrushParam, str);
    }

    public int insertBrushFilter(String str, String[] strArr, int i, String str2) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeInsertBrushFilter(j, str, strArr, i, str2);
    }

    public void setDisplayState(float f, float f2, float f3, int i, int i2) {
        nativeSetDisplayState(this.mNativeHandle, f, f2, f3, i, i2);
    }

    public int updateStickerTransform(int i, float f, int i2, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6) {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LIZJ("[VEGraffitiPen]", "native handle is null");
            return -1;
        }
        return nativeUpdateStickerTransform(j, i, f, i2, f2, f3, f4, f5, z, z2, f6);
    }
}
