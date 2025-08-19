package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEResourceComposite extends NLEResourceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEResourceComposite() {
        this(NLEEditorJniJNI.new_NLEResourceComposite(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEResourceComposite_clone = NLEEditorJniJNI.NLEResourceComposite_clone(this.swigCPtr, this);
        if (jNLEResourceComposite_clone == 0) {
            return null;
        }
        return new NLENode(jNLEResourceComposite_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEResourceComposite(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJIJJ(NLEResourceComposite nLEResourceComposite) {
        return nLEResourceComposite.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIJJLI(NLEModel nLEModel) {
        NLEEditorJniJNI.NLEResourceComposite_setCompositeNode(this.swigCPtr, this, NLENode.getCPtr(nLEModel), nLEModel);
    }

    public NLEResourceComposite(long j, boolean z) {
        super(NLEEditorJniJNI.NLEResourceComposite_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
