package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEShadowCalculator {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEShadowCalculator() {
        this(NLEEditorJniJNI.new_NLEShadowCalculator(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEShadowCalculator(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEShadowCalculator(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
