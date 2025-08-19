package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESize {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final float LIZIZ() {
        return NLEEditorJniJNI.NLESize_height_get(this.swigCPtr, this);
    }

    public final float LIZJ() {
        return NLEEditorJniJNI.NLESize_width_get(this.swigCPtr, this);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLESize(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLESize nLESize) {
        if (nLESize == null) {
            return 0L;
        }
        return nLESize.swigCPtr;
    }

    public NLESize(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
