package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class ChangeBits {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final boolean LIZ() {
        return NLEEditorJniJNI.ChangeBits_hasChange__SWIG_0(this.swigCPtr, this);
    }

    public final String toString() {
        return NLEEditorJniJNI.ChangeBits_toString(this.swigCPtr, this);
    }

    public ChangeBits() {
        this(NLEEditorJniJNI.new_ChangeBits(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_ChangeBits(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public ChangeBits(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
