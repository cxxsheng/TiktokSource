package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMVResourceBean {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZ() {
        return NLEMediaJniJNI.NLEMVResourceBean_clipIndex_get(this.swigCPtr, this);
    }

    public final String LIZIZ() {
        return NLEMediaJniJNI.NLEMVResourceBean_content_get(this.swigCPtr, this);
    }

    public final int LIZJ() {
        return NLEMediaJniJNI.NLEMVResourceBean_isLoop_get(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        return NLEMediaJniJNI.NLEMVResourceBean_isMute_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEMVResourceBean_rid_get(this.swigCPtr, this);
    }

    public final long LJFF() {
        return NLEMediaJniJNI.NLEMVResourceBean_seqIn_get(this.swigCPtr, this);
    }

    public final long LJI() {
        return NLEMediaJniJNI.NLEMVResourceBean_seqOut_get(this.swigCPtr, this);
    }

    public final int LJII() {
        return NLEMediaJniJNI.NLEMVResourceBean_trackIndex_get(this.swigCPtr, this);
    }

    public final long LJIIIIZZ() {
        return NLEMediaJniJNI.NLEMVResourceBean_trimIn_get(this.swigCPtr, this);
    }

    public final long LJIIIZ() {
        return NLEMediaJniJNI.NLEMVResourceBean_trimOut_get(this.swigCPtr, this);
    }

    public final String LJIIJ() {
        return NLEMediaJniJNI.NLEMVResourceBean_type_get(this.swigCPtr, this);
    }

    public NLEMVResourceBean() {
        this(NLEMediaJniJNI.new_NLEMVResourceBean(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEMVResourceBean(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMVResourceBean(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
