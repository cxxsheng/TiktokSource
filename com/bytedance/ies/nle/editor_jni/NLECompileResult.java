package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public class NLECompileResult {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLECompileResult() {
        this(NLEMediaJniJNI.new_NLECompileResult(), true);
    }

    public final NLEUploadParams LIZ() {
        long jNLECompileResult_uploadParams_get = NLEMediaJniJNI.NLECompileResult_uploadParams_get(this.swigCPtr, this);
        if (jNLECompileResult_uploadParams_get == 0) {
            return null;
        }
        return new NLEUploadParams(jNLECompileResult_uploadParams_get, false);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLECompileResult(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLECompileResult(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
