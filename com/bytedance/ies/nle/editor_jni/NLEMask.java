package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMask extends NLETimeSpaceNode {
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

    public NLEMask() {
        this(NLEEditorJniJNI.new_NLEMask(), true);
    }

    public final NLESegmentMask LJJJI() {
        long jNLEMask_getSegment = NLEEditorJniJNI.NLEMask_getSegment(this.swigCPtr, this);
        if (jNLEMask_getSegment == 0) {
            return null;
        }
        return new NLESegmentMask(jNLEMask_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEMask_clone = NLEEditorJniJNI.NLEMask_clone(this.swigCPtr, this);
        if (jNLEMask_clone == 0) {
            return null;
        }
        return new NLENode(jNLEMask_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEMask(j);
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

    public NLEMask(long j, boolean z) {
        super(NLEEditorJniJNI.NLEMask_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
