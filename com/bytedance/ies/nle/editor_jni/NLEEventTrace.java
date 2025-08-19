package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public class NLEEventTrace {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final double LIZ() {
        return NLEMediaJniJNI.NLEEventTrace_customDouble_get(this.swigCPtr, this);
    }

    public final long LIZIZ() {
        return NLEMediaJniJNI.NLEEventTrace_customInt_get(this.swigCPtr, this);
    }

    public final String LIZJ() {
        return NLEMediaJniJNI.NLEEventTrace_customString_get(this.swigCPtr, this);
    }

    public final double LIZLLL() {
        return NLEMediaJniJNI.NLEEventTrace_duration_get(this.swigCPtr, this);
    }

    public final long LJ() {
        return NLEMediaJniJNI.NLEEventTrace_timeStamp_get(this.swigCPtr, this);
    }

    public NLEEventTrace() {
        this(NLEMediaJniJNI.new_NLEEventTrace(), true);
    }

    public final NLEEventTraceType LJFF() {
        return NLEEventTraceType.swigToEnum(NLEMediaJniJNI.NLEEventTrace_type_get(this.swigCPtr, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEEventTrace(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEEventTrace(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
