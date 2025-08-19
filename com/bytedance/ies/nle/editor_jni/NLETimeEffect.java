package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLETimeEffect extends NLETimeSpaceNode {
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

    public NLETimeEffect() {
        this(NLEEditorJniJNI.new_NLETimeEffect(), true);
    }

    public final NLESegmentTimeEffect LJJJIL() {
        long jNLETimeEffect_getSegment = NLEEditorJniJNI.NLETimeEffect_getSegment(this.swigCPtr, this);
        if (jNLETimeEffect_getSegment == 0) {
            return null;
        }
        return new NLESegmentTimeEffect(jNLETimeEffect_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETimeEffect_clone = NLEEditorJniJNI.NLETimeEffect_clone(this.swigCPtr, this);
        if (jNLETimeEffect_clone == 0) {
            return null;
        }
        return new NLENode(jNLETimeEffect_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLETimeEffect(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJI(NLETimeEffect nLETimeEffect) {
        if (nLETimeEffect == null) {
            return 0L;
        }
        return nLETimeEffect.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJ(NLESegmentTimeEffect nLESegmentTimeEffect) {
        NLEEditorJniJNI.NLETimeEffect_setSegment(this.swigCPtr, this, NLESegmentTimeEffect.LIZIZ(nLESegmentTimeEffect), nLESegmentTimeEffect);
    }

    public NLETimeEffect(long j, boolean z) {
        super(NLEEditorJniJNI.NLETimeEffect_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
