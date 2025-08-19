package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEVideoInvisibleWatermark {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_algoVersion_get(this.swigCPtr, this);
    }

    public final String LIZIZ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_algorithmName_get(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_enableDelayInit_get(this.swigCPtr, this);
    }

    public final long LJ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_endWaterDuration_get(this.swigCPtr, this);
    }

    public final int LJFF() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_memLazyload_get(this.swigCPtr, this);
    }

    public final String LJI() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_modelPath_get(this.swigCPtr, this);
    }

    public final String LJII() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_modelPathSec_get(this.swigCPtr, this);
    }

    public final int LJIIIIZZ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_pFlag_get(this.swigCPtr, this);
    }

    public final int LJIIIZ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_watermarkInterval_get(this.swigCPtr, this);
    }

    public final String LJIIJ() {
        return NLEMediaJniJNI.NLEVideoInvisibleWatermark_watermarkStr_get(this.swigCPtr, this);
    }

    public NLEVideoInvisibleWatermark() {
        this(NLEMediaJniJNI.new_NLEVideoInvisibleWatermark(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVideoInvisibleWatermark(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZJ(NLEVideoInvisibleWatermark nLEVideoInvisibleWatermark) {
        if (nLEVideoInvisibleWatermark == null) {
            return 0L;
        }
        return nLEVideoInvisibleWatermark.swigCPtr;
    }

    public final void LJIIJJI(int i) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_algoVersion_set(this.swigCPtr, this, i);
    }

    public final void LJIIL(String str) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_algorithmName_set(this.swigCPtr, this, str);
    }

    public final void LJIILIIL(boolean z) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_enableDelayInit_set(this.swigCPtr, this, z);
    }

    public final void LJIILJJIL(long j) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_endWaterDuration_set(this.swigCPtr, this, j);
    }

    public final void LJIILL(int i) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_memLazyload_set(this.swigCPtr, this, i);
    }

    public final void LJIILLIIL(String str) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_modelPath_set(this.swigCPtr, this, str);
    }

    public final void LJIIZILJ(String str) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_modelPathSec_set(this.swigCPtr, this, str);
    }

    public final void LJIJ(int i) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_pFlag_set(this.swigCPtr, this, i);
    }

    public final void LJIJI(int i) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_watermarkInterval_set(this.swigCPtr, this, i);
    }

    public final void LJIJJ(String str) {
        NLEMediaJniJNI.NLEVideoInvisibleWatermark_watermarkStr_set(this.swigCPtr, this, str);
    }

    public NLEVideoInvisibleWatermark(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
