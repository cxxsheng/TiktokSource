package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes10.dex */
public class NLELokiResourceProtocol extends NLEResourceProtocol {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceProtocol
    public final void finalize() {
        LIZ();
    }

    public final String LIZJ() {
        return NLEEditorJniJNI.NLELokiResourceProtocol_effectId_get(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceProtocol
    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLELokiResourceProtocol(j);
            }
            this.swigCPtr = 0L;
        }
        super.LIZ();
    }

    public NLELokiResourceProtocol(String str) {
        this(NLEEditorJniJNI.new_NLELokiResourceProtocol__SWIG_0(str), true);
    }

    public NLELokiResourceProtocol(long j, boolean z) {
        super(NLEEditorJniJNI.NLELokiResourceProtocol_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
