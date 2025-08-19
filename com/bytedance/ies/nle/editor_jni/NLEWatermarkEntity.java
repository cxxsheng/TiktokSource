package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes49.dex */
public class NLEWatermarkEntity {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_height_get(this.swigCPtr, this);
    }

    public final ArrayList<String> LIZIZ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_getImages(this.swigCPtr, this);
    }

    public final int LIZJ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_interval_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_rotation_get(this.swigCPtr, this);
    }

    public final long LJFF() {
        return NLEMediaJniJNI.NLEWatermarkEntity_sequenceIn_get(this.swigCPtr, this);
    }

    public final long LJI() {
        return NLEMediaJniJNI.NLEWatermarkEntity_sequenceOut_get(this.swigCPtr, this);
    }

    public final int LJII() {
        return NLEMediaJniJNI.NLEWatermarkEntity_width_get(this.swigCPtr, this);
    }

    public final int LJIIIIZZ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_xOffset_get(this.swigCPtr, this);
    }

    public final int LJIIIZ() {
        return NLEMediaJniJNI.NLEWatermarkEntity_yOffset_get(this.swigCPtr, this);
    }

    public NLEWatermarkEntity() {
        this(NLEMediaJniJNI.new_NLEWatermarkEntity(), true);
    }

    public final NLEWaterMarkPosition LIZLLL() {
        return NLEWaterMarkPosition.swigToEnum(NLEMediaJniJNI.NLEWatermarkEntity_position_get(this.swigCPtr, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEWatermarkEntity(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LJIIJ(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_height_set(this.swigCPtr, this, i);
    }

    public final void LJIIJJI(ArrayList<String> arrayList) {
        NLEMediaJniJNI.NLEWatermarkEntity_setImages(this.swigCPtr, this, arrayList);
    }

    public final void LJIIL(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_interval_set(this.swigCPtr, this, i);
    }

    public final void LJIILJJIL(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_rotation_set(this.swigCPtr, this, i);
    }

    public final void LJIILL(long j) {
        NLEMediaJniJNI.NLEWatermarkEntity_sequenceIn_set(this.swigCPtr, this, j);
    }

    public final void LJIILLIIL(long j) {
        NLEMediaJniJNI.NLEWatermarkEntity_sequenceOut_set(this.swigCPtr, this, j);
    }

    public final void LJIIZILJ(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_width_set(this.swigCPtr, this, i);
    }

    public final void LJIJ(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_xOffset_set(this.swigCPtr, this, i);
    }

    public final void LJIJI(int i) {
        NLEMediaJniJNI.NLEWatermarkEntity_yOffset_set(this.swigCPtr, this, i);
    }

    public final void LJIILIIL(NLEWaterMarkPosition nLEWaterMarkPosition) {
        NLEMediaJniJNI.NLEWatermarkEntity_position_set(this.swigCPtr, this, nLEWaterMarkPosition.swigValue());
    }

    public NLEWatermarkEntity(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
