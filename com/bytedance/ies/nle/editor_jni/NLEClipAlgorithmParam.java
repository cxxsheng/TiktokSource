package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes10.dex */
public class NLEClipAlgorithmParam {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZ() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_bingoEffect_get(this.swigCPtr, this);
    }

    public final int LIZIZ() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_index_get(this.swigCPtr, this);
    }

    public final long LIZJ() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_range_get(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_rotate_get(this.swigCPtr, this);
    }

    public final long LJ() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_trimIn_get(this.swigCPtr, this);
    }

    public final long LJFF() {
        return NLEMediaJniJNI.NLEClipAlgorithmParam_trimOut_get(this.swigCPtr, this);
    }

    public NLEClipAlgorithmParam() {
        this(NLEMediaJniJNI.new_NLEClipAlgorithmParam(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEClipAlgorithmParam(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LJI(int i) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_bingoEffect_set(this.swigCPtr, this, i);
    }

    public final void LJII(int i) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_index_set(this.swigCPtr, this, i);
    }

    public final void LJIIIIZZ(long j) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_range_set(this.swigCPtr, this, j);
    }

    public final void LJIIIZ(int i) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_rotate_set(this.swigCPtr, this, i);
    }

    public final void LJIIJ(long j) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_trimIn_set(this.swigCPtr, this, j);
    }

    public final void LJIIJJI(long j) {
        NLEMediaJniJNI.NLEClipAlgorithmParam_trimOut_set(this.swigCPtr, this, j);
    }

    public NLEClipAlgorithmParam(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
