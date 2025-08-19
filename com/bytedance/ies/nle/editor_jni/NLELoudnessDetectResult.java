package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLELoudnessDetectResult {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLELoudnessDetectResult() {
        this(NLEMediaJniJNI.new_NLELoudnessDetectResult(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLELoudnessDetectResult(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLELoudnessDetectResult(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
