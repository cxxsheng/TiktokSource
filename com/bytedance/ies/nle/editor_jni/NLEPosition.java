package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEPosition {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final float LIZ() {
        return NLEMediaJniJNI.NLEPosition_x_get(this.swigCPtr, this);
    }

    public final float LIZIZ() {
        return NLEMediaJniJNI.NLEPosition_y_get(this.swigCPtr, this);
    }

    public NLEPosition() {
        this(NLEMediaJniJNI.new_NLEPosition__SWIG_0(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEPosition(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public final void LIZJ(float f) {
        NLEMediaJniJNI.NLEPosition_x_set(this.swigCPtr, this, f);
    }

    public final void LIZLLL(float f) {
        NLEMediaJniJNI.NLEPosition_y_set(this.swigCPtr, this, f);
    }

    public NLEPosition(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
