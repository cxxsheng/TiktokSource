package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEInstantMode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEInstantMode() {
        this(NLEEditorJniJNI.new_NLEInstantMode(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEInstantMode(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEInstantMode(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
