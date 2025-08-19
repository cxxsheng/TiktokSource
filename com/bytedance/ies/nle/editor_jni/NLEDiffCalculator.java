package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEDiffCalculator {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEDiffCalculator() {
        this(NLEMediaPublicJniJNI.new_NLEDiffCalculator(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEDiffCalculator(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEDiffCalculator(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
