package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLERefactoredComposerFilter extends NLETimeSpaceNode {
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

    public NLERefactoredComposerFilter() {
        this(NLEEditorJniJNI.new_NLERefactoredComposerFilter(), true);
    }

    public final NLERefactoredComposerSegment LJJJJ() {
        long jNLERefactoredComposerFilter_getSegment = NLEEditorJniJNI.NLERefactoredComposerFilter_getSegment(this.swigCPtr, this);
        if (jNLERefactoredComposerFilter_getSegment == 0) {
            return null;
        }
        return new NLERefactoredComposerSegment(jNLERefactoredComposerFilter_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERefactoredComposerFilter_clone = NLEEditorJniJNI.NLERefactoredComposerFilter_clone(this.swigCPtr, this);
        if (jNLERefactoredComposerFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLERefactoredComposerFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLERefactoredComposerFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJIL(NLERefactoredComposerFilter nLERefactoredComposerFilter) {
        if (nLERefactoredComposerFilter == null) {
            return 0L;
        }
        return nLERefactoredComposerFilter.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJI(NLERefactoredComposerSegment nLERefactoredComposerSegment) {
        NLEEditorJniJNI.NLERefactoredComposerFilter_setSegment(this.swigCPtr, this, NLERefactoredComposerSegment.LIZJ(nLERefactoredComposerSegment), nLERefactoredComposerSegment);
    }

    public static NLERefactoredComposerFilter LJJJI(NLENode nLENode) {
        long jNLERefactoredComposerFilter_dynamicCast = NLEEditorJniJNI.NLERefactoredComposerFilter_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLERefactoredComposerFilter_dynamicCast == 0) {
            return null;
        }
        return new NLERefactoredComposerFilter(jNLERefactoredComposerFilter_dynamicCast, true);
    }

    public NLERefactoredComposerFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLERefactoredComposerFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
