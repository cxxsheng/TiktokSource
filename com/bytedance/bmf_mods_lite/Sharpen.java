package com.bytedance.bmf_mods_lite;

import X.C1FA5;
import X.C2272161Dpr;
import X.C2304801F3j;
import X.C461620Hwj;
import X.InterfaceC2272151Dpq;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_lite_api.exception.BmfException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public class Sharpen implements InterfaceC2272151Dpq {
    public int algType;
    public long mNativePtr;
    public int maxHeight;
    public int maxWidth;

    private native long nativeCreateHydraSharp();

    private native int nativeHydraSharpGetQueuingTaskNum(long j);

    private native int nativeHydraSharpGetResultTexture(long j);

    private native int nativeHydraSharpProcess(long j, int i, int i2, int i3, boolean z);

    private native int nativeHydraSharpProcessDynamic(long j, int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5, boolean z2);

    private native int nativeHydraSharpProcessOes(long j, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, boolean z2);

    private native int nativeHydraSharpProcessOesDynamic(long j, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, float f, float f2, float f3, boolean z2, float f4, float f5, boolean z3);

    private native int nativeHydraSharpProcessRgbaDynamic(long j, Bitmap bitmap, Bitmap bitmap2, float f, float f2, float f3, boolean z, float f4, float f5);

    private native int nativeInitHydraSharp(long j, int i, int i2, int i3, int i4, String str, int i5, float f, float f2, float f3, boolean z, float f4, float f5);

    private native void nativeReleaseHydraSharp(long j);

    public Sharpen() {
        C461620Hwj.LIZJ("bmf_mods_lite", "New Sharpen");
    }

    @Override // X.InterfaceC2272151Dpq
    public void Free() {
        long j = this.mNativePtr;
        if (j == 0) {
            return;
        }
        nativeReleaseHydraSharp(j);
        this.mNativePtr = 0L;
    }

    @Override // X.InterfaceC2272151Dpq
    public int GetResult() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        return nativeHydraSharpGetResultTexture(j);
    }

    @Override // X.InterfaceC2272151Dpq
    public int getQueuingTaskNum() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        return nativeHydraSharpGetQueuingTaskNum(j);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessTexture(int i, int i2, int i3) {
        return ProcessTexture(i, i2, i3, null);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessTexture(int i, int i2, int i3, C2272161Dpr c2272161Dpr) {
        boolean z;
        boolean z2 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        if (c2272161Dpr != null) {
            z = true;
        } else {
            z = false;
        }
        return nativeHydraSharpProcess(j, i, i2, i3, z);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FA5 c1fa5) {
        return ProcessOesTexture(i, i2, i3, fArr, c1fa5, null);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FA5 c1fa5, C2272161Dpr c2272161Dpr) {
        boolean z;
        boolean z2 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        if (c2272161Dpr != null) {
            z = true;
        } else {
            z = false;
        }
        if (c1fa5 != null) {
            return nativeHydraSharpProcessOes(j, i, i2, i3, c1fa5.LIZ, c1fa5.LIZIZ, fArr, c1fa5.LIZJ, z);
        }
        return nativeHydraSharpProcessOes(j, i, i2, i3, null, null, fArr, false, z);
    }

    @Override // X.InterfaceC2272151Dpq
    public Bitmap ProcessBitmap(Bitmap bitmap, float f, float f2, float f3, boolean z, float f4, float f5) throws BmfException {
        boolean z2 = C2304801F3j.LIZIZ;
        if (C2304801F3j.LIZIZ && this.mNativePtr != 0) {
            if (this.algType > 2) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width <= Math.max(this.maxWidth, this.maxHeight) && height <= Math.max(this.maxWidth, this.maxHeight) && width > 0 && height > 0) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    int iNativeHydraSharpProcessRgbaDynamic = nativeHydraSharpProcessRgbaDynamic(this.mNativePtr, bitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, f, f2, f3, z, f4, f5);
                    if (iNativeHydraSharpProcessRgbaDynamic == 0) {
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Process Bitmap failed, error code: ");
                    sb.append(iNativeHydraSharpProcessRgbaDynamic);
                    throw new BmfException(iNativeHydraSharpProcessRgbaDynamic, StringBuilderCache.release(sb));
                }
                throw new BmfException(-100020, "Bitmap size invalid");
            }
            throw new BmfException(-100020, "Api not supported by current algType");
        }
        throw new BmfException(-100010, "Not initialized");
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessTexture(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5) {
        return ProcessTexture(i, i2, i3, f, f2, f3, z, f4, f5, null);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessTexture(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5, C2272161Dpr c2272161Dpr) {
        boolean z2;
        boolean z3 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        if (this.algType <= 2) {
            return -100020;
        }
        if (c2272161Dpr != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        return nativeHydraSharpProcessDynamic(j, i, i2, i3, f, f2, f3, z, f4, f5, z2);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, float f, float f2, float f3, boolean z, float f4, float f5, C1FA5 c1fa5) {
        return ProcessOesTexture(i, i2, i3, fArr, c1fa5, null);
    }

    @Override // X.InterfaceC2272151Dpq
    public int Init(int i, int i2, int i3, int i4, String str, float f, float f2, float f3, boolean z, float f4, float f5) {
        boolean z2 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        return Init(i, i2, i3, i4, str, 0, f, f2, f3, z, f4, f5);
    }

    @Override // X.InterfaceC2272151Dpq
    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, float f, float f2, float f3, boolean z, float f4, float f5, C1FA5 c1fa5, C2272161Dpr c2272161Dpr) {
        boolean z2;
        boolean z3 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return -1;
        }
        if (this.algType <= 2) {
            return -100020;
        }
        if (c2272161Dpr != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c1fa5 != null) {
            return nativeHydraSharpProcessOesDynamic(j, i, i2, i3, c1fa5.LIZ, c1fa5.LIZIZ, fArr, c1fa5.LIZJ, f, f2, f3, z, f4, f5, z2);
        }
        return nativeHydraSharpProcessOesDynamic(j, i, i2, i3, null, null, fArr, false, f, f2, f3, z, f4, f5, z2);
    }

    @Override // X.InterfaceC2272151Dpq
    public int Init(int i, int i2, int i3, int i4, String str, int i5, float f, float f2, float f3, boolean z, float f4, float f5) {
        String str2 = str;
        boolean z2 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sharpen init, alg_type ");
        sb.append(i);
        sb.append(" max ");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        sb.append(" pool_size ");
        sb.append(i4);
        sb.append(" program_cache ");
        sb.append(str2);
        sb.append(" scene ");
        sb.append(i5);
        sb.append(" wt ");
        sb.append(f);
        sb.append(" thr ");
        sb.append(f2);
        sb.append(" ovrt ");
        sb.append(f3);
        sb.append(" adaptive ");
        sb.append(z);
        sb.append(" g0 ");
        sb.append(f4);
        sb.append(" lc_wt_thr ");
        sb.append(f5);
        C461620Hwj.LIZJ("bmf_mods_lite", StringBuilderCache.release(sb));
        long jNativeCreateHydraSharp = nativeCreateHydraSharp();
        this.mNativePtr = jNativeCreateHydraSharp;
        if (jNativeCreateHydraSharp == 0) {
            return -1;
        }
        this.algType = i;
        this.maxWidth = i2;
        this.maxHeight = i3;
        if (str2 == null) {
            str2 = "";
        }
        return nativeInitHydraSharp(jNativeCreateHydraSharp, i, i2, i3, i4, str2, i5, f, f2, f3, z, f4, f5);
    }
}
