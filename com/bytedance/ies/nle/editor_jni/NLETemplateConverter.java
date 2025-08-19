package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETemplateConverter {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLETemplateConverter(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLETemplateConverter(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
