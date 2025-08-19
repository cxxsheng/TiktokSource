package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMetricsRuntimeController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZ();
    }

    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEMetricsRuntimeController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEMetricsRuntimeController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
