package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMeasure {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEMeasure() {
        this(NLEEditorJniJNI.new_NLEMeasure(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEMeasure(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMeasure(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
