package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEModelVESequenceError {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEModelVESequenceError() {
        this(NLEMediaJniJNI.new_NLEModelVESequenceError(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEModelVESequenceError(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEModelVESequenceError(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
