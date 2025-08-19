package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEPreMvp extends NLETimeSpaceNode {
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

    public NLEPreMvp() {
        this(NLEEditorJniJNI.new_NLEPreMvp(), true);
    }

    public final NLESegmentPreMvp LJJJI() {
        long jNLEPreMvp_getSegment = NLEEditorJniJNI.NLEPreMvp_getSegment(this.swigCPtr, this);
        if (jNLEPreMvp_getSegment == 0) {
            return null;
        }
        return new NLESegmentPreMvp(jNLEPreMvp_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEPreMvp_clone = NLEEditorJniJNI.NLEPreMvp_clone(this.swigCPtr, this);
        if (jNLEPreMvp_clone == 0) {
            return null;
        }
        return new NLENode(jNLEPreMvp_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEPreMvp(j);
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

    public NLEPreMvp(long j, boolean z) {
        super(NLEEditorJniJNI.NLEPreMvp_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
