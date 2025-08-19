package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes10.dex */
public class NLEResourceProtocol {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public void finalize() {
        LIZ();
    }

    public final String LIZIZ() {
        return NLEEditorJniJNI.NLEResourceProtocol_toResourceId(this.swigCPtr, this);
    }

    public synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEResourceProtocol(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
