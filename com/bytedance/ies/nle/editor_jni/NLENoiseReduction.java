package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLENoiseReduction extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLENoiseReduction() {
        this(NLEEditorJniJNI.new_NLENoiseReduction(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLENoiseReduction_clone = NLEEditorJniJNI.NLENoiseReduction_clone(this.swigCPtr, this);
        if (jNLENoiseReduction_clone == 0) {
            return null;
        }
        return new NLENode(jNLENoiseReduction_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLENoiseReduction(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLENoiseReduction(long j, boolean z) {
        super(NLEEditorJniJNI.NLENoiseReduction_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
