package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEVideoEffect extends NLETimeSpaceNode {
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

    public NLEVideoEffect() {
        this(NLEEditorJniJNI.new_NLEVideoEffect(), true);
    }

    public final NLESegmentEffect LJJJI() {
        long jNLEVideoEffect_getSegment = NLEEditorJniJNI.NLEVideoEffect_getSegment(this.swigCPtr, this);
        if (jNLEVideoEffect_getSegment == 0) {
            return null;
        }
        return new NLESegmentEffect(jNLEVideoEffect_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEVideoEffect_clone = NLEEditorJniJNI.NLEVideoEffect_clone(this.swigCPtr, this);
        if (jNLEVideoEffect_clone == 0) {
            return null;
        }
        return new NLENode(jNLEVideoEffect_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEVideoEffect(j);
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

    public NLEVideoEffect(long j, boolean z) {
        super(NLEEditorJniJNI.NLEVideoEffect_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
