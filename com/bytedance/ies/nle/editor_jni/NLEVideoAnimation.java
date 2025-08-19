package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEVideoAnimation extends NLETimeSpaceNode {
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

    public NLEVideoAnimation() {
        this(NLEEditorJniJNI.new_NLEVideoAnimation(), true);
    }

    public final NLESegmentVideoAnimation LJJJIL() {
        long jNLEVideoAnimation_getSegment = NLEEditorJniJNI.NLEVideoAnimation_getSegment(this.swigCPtr, this);
        if (jNLEVideoAnimation_getSegment == 0) {
            return null;
        }
        return new NLESegmentVideoAnimation(jNLEVideoAnimation_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEVideoAnimation_clone = NLEEditorJniJNI.NLEVideoAnimation_clone(this.swigCPtr, this);
        if (jNLEVideoAnimation_clone == 0) {
            return null;
        }
        return new NLENode(jNLEVideoAnimation_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEVideoAnimation(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJI(NLEVideoAnimation nLEVideoAnimation) {
        return nLEVideoAnimation.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJ(NLESegmentVideoAnimation nLESegmentVideoAnimation) {
        NLEEditorJniJNI.NLEVideoAnimation_setSegment(this.swigCPtr, this, NLESegmentVideoAnimation.LIZIZ(nLESegmentVideoAnimation), nLESegmentVideoAnimation);
    }

    public NLEVideoAnimation(long j, boolean z) {
        super(NLEEditorJniJNI.NLEVideoAnimation_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
