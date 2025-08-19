package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEAIMatting extends NLETimeSpaceNode {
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

    public NLEAIMatting() {
        this(NLEEditorJniJNI.new_NLEAIMatting(), true);
    }

    public final NLESegmentAIMatting LJJJIL() {
        long jNLEAIMatting_getSegment = NLEEditorJniJNI.NLEAIMatting_getSegment(this.swigCPtr, this);
        if (jNLEAIMatting_getSegment == 0) {
            return null;
        }
        return new NLESegmentAIMatting(jNLEAIMatting_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEAIMatting_clone = NLEEditorJniJNI.NLEAIMatting_clone(this.swigCPtr, this);
        if (jNLEAIMatting_clone == 0) {
            return null;
        }
        return new NLENode(jNLEAIMatting_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEAIMatting(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJI(NLEAIMatting nLEAIMatting) {
        return nLEAIMatting.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJ(NLESegmentAIMatting nLESegmentAIMatting) {
        NLEEditorJniJNI.NLEAIMatting_setSegment(this.swigCPtr, this, NLESegmentAIMatting.LIZ(nLESegmentAIMatting), nLESegmentAIMatting);
    }

    public NLEAIMatting(long j, boolean z) {
        super(NLEEditorJniJNI.NLEAIMatting_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
