package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMatrix {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final float LIZ() {
        return NLEEditorJniJNI.NLEMatrix_relativeHeight_get(this.swigCPtr, this);
    }

    public final float LIZIZ() {
        return NLEEditorJniJNI.NLEMatrix_relativeWidth_get(this.swigCPtr, this);
    }

    public final float LIZJ() {
        return NLEEditorJniJNI.NLEMatrix_transformX_get(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        return NLEEditorJniJNI.NLEMatrix_transformY_get(this.swigCPtr, this);
    }

    public final String toString() {
        return NLEEditorJniJNI.NLEMatrix_toString(this.swigCPtr, this);
    }

    public NLEMatrix() {
        this(NLEEditorJniJNI.new_NLEMatrix(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEEditorJniJNI.delete_NLEMatrix(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMatrix(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
