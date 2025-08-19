package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEAlgorithmResourceProtocol extends NLEResourceProtocol {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceProtocol
    public final void finalize() {
        LIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceProtocol
    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEAlgorithmResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
        super.LIZ();
    }

    public NLEAlgorithmResourceProtocol(long j, boolean z) {
        super(NLEEditorJniJNI.NLEAlgorithmResourceProtocol_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
