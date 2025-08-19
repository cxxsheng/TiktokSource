package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEFilter extends NLETimeSpaceNode {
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

    public NLEFilter() {
        this(NLEEditorJniJNI.new_NLEFilter(), true);
    }

    public final NLESegmentFilter LJJJJ() {
        long jNLEFilter_getSegment = NLEEditorJniJNI.NLEFilter_getSegment(this.swigCPtr, this);
        if (jNLEFilter_getSegment == 0) {
            return null;
        }
        return new NLESegmentFilter(jNLEFilter_getSegment, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEFilter_clone = NLEEditorJniJNI.NLEFilter_clone(this.swigCPtr, this);
        if (jNLEFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLEFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJIL(NLEFilter nLEFilter) {
        if (nLEFilter == null) {
            return 0L;
        }
        return nLEFilter.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJI(NLESegmentFilter nLESegmentFilter) {
        NLEEditorJniJNI.NLEFilter_setSegment(this.swigCPtr, this, NLESegmentFilter.LIZIZ(nLESegmentFilter), nLESegmentFilter);
    }

    public static NLEFilter LJJJI(NLENode nLENode) {
        long jNLEFilter_dynamicCast = NLEEditorJniJNI.NLEFilter_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLEFilter_dynamicCast == 0) {
            return null;
        }
        return new NLEFilter(jNLEFilter_dynamicCast, true);
    }

    public NLEFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLEFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
