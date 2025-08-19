package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEModelToNLEImageModelResult {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEModelToNLEImageModelResult() {
        this(NLEMediaJniJNI.new_NLEModelToNLEImageModelResult(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEModelToNLEImageModelResult(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEModelToNLEImageModelResult(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
