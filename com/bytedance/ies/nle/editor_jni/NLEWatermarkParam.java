package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLEWatermarkParam {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final long LIZIZ() {
        return NLEMediaJniJNI.NLEWatermarkParam_duration_get(this.swigCPtr, this);
    }

    public final ArrayList<NLEWatermarkEntity> LIZJ() {
        return NLEMediaJniJNI.NLEWatermarkParam_getEntities(this.swigCPtr, this);
    }

    public final String LIZLLL() {
        return NLEMediaJniJNI.NLEWatermarkParam_extFile_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEWatermarkParam_height_get(this.swigCPtr, this);
    }

    public final ArrayList<String> LJFF() {
        return NLEMediaJniJNI.NLEWatermarkParam_getImages(this.swigCPtr, this);
    }

    public final int LJI() {
        return NLEMediaJniJNI.NLEWatermarkParam_interval_get(this.swigCPtr, this);
    }

    public final boolean LJIIIIZZ() {
        return NLEMediaJniJNI.NLEWatermarkParam_needExtFile_get(this.swigCPtr, this);
    }

    public final int LJIIJ() {
        return NLEMediaJniJNI.NLEWatermarkParam_rotation_get(this.swigCPtr, this);
    }

    public final ArrayList<String> LJIIJJI() {
        return NLEMediaJniJNI.NLEWatermarkParam_getSecondHalfImages(this.swigCPtr, this);
    }

    public final int LJIIL() {
        return NLEMediaJniJNI.NLEWatermarkParam_width_get(this.swigCPtr, this);
    }

    public final int LJIILIIL() {
        return NLEMediaJniJNI.NLEWatermarkParam_xOffset_get(this.swigCPtr, this);
    }

    public final int LJIILJJIL() {
        return NLEMediaJniJNI.NLEWatermarkParam_yOffset_get(this.swigCPtr, this);
    }

    public NLEWatermarkParam() {
        this(NLEMediaJniJNI.new_NLEWatermarkParam(), true);
    }

    public final NLEWaterMarkPosition LJIIIZ() {
        return NLEWaterMarkPosition.swigToEnum(NLEMediaJniJNI.NLEWatermarkParam_position_get(this.swigCPtr, this));
    }

    public final NLEWatermarkMask LJII() {
        long jNLEWatermarkParam_mask_get = NLEMediaJniJNI.NLEWatermarkParam_mask_get(this.swigCPtr, this);
        if (jNLEWatermarkParam_mask_get == 0) {
            return null;
        }
        return new NLEWatermarkMask(jNLEWatermarkParam_mask_get, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEWatermarkParam(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEWatermarkParam nLEWatermarkParam) {
        if (nLEWatermarkParam == null) {
            return 0L;
        }
        return nLEWatermarkParam.swigCPtr;
    }

    public final void LJIILL(long j) {
        NLEMediaJniJNI.NLEWatermarkParam_duration_set(this.swigCPtr, this, j);
    }

    public final void LJIILLIIL(ArrayList<NLEWatermarkEntity> arrayList) {
        NLEMediaJniJNI.NLEWatermarkParam_setEntities(this.swigCPtr, this, arrayList);
    }

    public final void LJIIZILJ(String str) {
        NLEMediaJniJNI.NLEWatermarkParam_extFile_set(this.swigCPtr, this, str);
    }

    public final void LJIJ(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_height_set(this.swigCPtr, this, i);
    }

    public final void LJIJI(ArrayList<String> arrayList) {
        NLEMediaJniJNI.NLEWatermarkParam_setImages(this.swigCPtr, this, arrayList);
    }

    public final void LJIJJ(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_interval_set(this.swigCPtr, this, i);
    }

    public final void LJIL(boolean z) {
        NLEMediaJniJNI.NLEWatermarkParam_needExtFile_set(this.swigCPtr, this, z);
    }

    public final void LJJI(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_rotation_set(this.swigCPtr, this, i);
    }

    public final void LJJIFFI(ArrayList<String> arrayList) {
        NLEMediaJniJNI.NLEWatermarkParam_setSecondHalfImages(this.swigCPtr, this, arrayList);
    }

    public final void LJJII(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_width_set(this.swigCPtr, this, i);
    }

    public final void LJJIII(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_xOffset_set(this.swigCPtr, this, i);
    }

    public final void LJJIIJ(int i) {
        NLEMediaJniJNI.NLEWatermarkParam_yOffset_set(this.swigCPtr, this, i);
    }

    public final void LJIJJLI(NLEWatermarkMask nLEWatermarkMask) {
        NLEMediaJniJNI.NLEWatermarkParam_mask_set(this.swigCPtr, this, NLEWatermarkMask.LIZ(nLEWatermarkMask), nLEWatermarkMask);
    }

    public final void LJJ(NLEWaterMarkPosition nLEWaterMarkPosition) {
        NLEMediaJniJNI.NLEWatermarkParam_position_set(this.swigCPtr, this, nLEWaterMarkPosition.swigValue());
    }

    public NLEWatermarkParam(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
