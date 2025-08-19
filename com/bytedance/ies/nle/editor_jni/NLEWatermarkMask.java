package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEWatermarkMask {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZIZ() {
        return NLEMediaJniJNI.NLEWatermarkMask_height_get(this.swigCPtr, this);
    }

    public final String LIZJ() {
        return NLEMediaJniJNI.NLEWatermarkMask_maskImage_get(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaJniJNI.NLEWatermarkMask_width_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEWatermarkMask_xOffset_get(this.swigCPtr, this);
    }

    public final int LJFF() {
        return NLEMediaJniJNI.NLEWatermarkMask_yOffset_get(this.swigCPtr, this);
    }

    public NLEWatermarkMask() {
        this(NLEMediaJniJNI.new_NLEWatermarkMask(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEWatermarkMask(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEWatermarkMask nLEWatermarkMask) {
        return nLEWatermarkMask.swigCPtr;
    }

    public final void LJI(int i) {
        NLEMediaJniJNI.NLEWatermarkMask_height_set(this.swigCPtr, this, i);
    }

    public final void LJII(String str) {
        NLEMediaJniJNI.NLEWatermarkMask_maskImage_set(this.swigCPtr, this, str);
    }

    public final void LJIIIIZZ(int i) {
        NLEMediaJniJNI.NLEWatermarkMask_width_set(this.swigCPtr, this, i);
    }

    public final void LJIIIZ(int i) {
        NLEMediaJniJNI.NLEWatermarkMask_xOffset_set(this.swigCPtr, this, i);
    }

    public final void LJIIJ(int i) {
        NLEMediaJniJNI.NLEWatermarkMask_yOffset_set(this.swigCPtr, this, i);
    }

    public NLEWatermarkMask(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
