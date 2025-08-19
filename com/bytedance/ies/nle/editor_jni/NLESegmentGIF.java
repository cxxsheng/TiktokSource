package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESegmentGIF extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentGIF() {
        this(NLEEditorJniJNI.new_NLESegmentGIF(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentGIF_clone = NLEEditorJniJNI.NLESegmentGIF_clone(this.swigCPtr, this);
        if (jNLESegmentGIF_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentGIF_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentGIF(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentGIF_getResource = NLEEditorJniJNI.NLESegmentGIF_getResource(this.swigCPtr, this);
        if (jNLESegmentGIF_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentGIF_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLEResourceGIF nLEResourceGIF) {
        NLEEditorJniJNI.NLESegmentGIF_setGifResource(this.swigCPtr, this, NLEResourceGIF.LJIJJ(nLEResourceGIF), nLEResourceGIF);
    }

    public NLESegmentGIF(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentGIF_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
