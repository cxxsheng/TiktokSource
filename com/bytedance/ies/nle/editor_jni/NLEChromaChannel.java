package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEChromaChannel extends NLETimeSpaceNode {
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

    public NLEChromaChannel() {
        this(NLEEditorJniJNI.new_NLEChromaChannel(), true);
    }

    public final NLESegmentChromaChannel LJJJI() {
        long jNLEChromaChannel_getSegment = NLEEditorJniJNI.NLEChromaChannel_getSegment(this.swigCPtr, this);
        if (jNLEChromaChannel_getSegment == 0) {
            return null;
        }
        return new NLESegmentChromaChannel(jNLEChromaChannel_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEChromaChannel_clone = NLEEditorJniJNI.NLEChromaChannel_clone(this.swigCPtr, this);
        if (jNLEChromaChannel_clone == 0) {
            return null;
        }
        return new NLENode(jNLEChromaChannel_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEChromaChannel(j);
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

    public NLEChromaChannel(long j, boolean z) {
        super(NLEEditorJniJNI.NLEChromaChannel_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
