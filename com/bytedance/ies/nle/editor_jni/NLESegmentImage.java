package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESegmentImage extends NLESegment {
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

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void copyValueNotMappedToStage() {
        NLEEditorJniJNI.NLESegmentImage_copyValueNotMappedToStage(this.swigCPtr, this);
    }

    public NLESegmentImage() {
        this(NLEEditorJniJNI.new_NLESegmentImage(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentImage_clone = NLEEditorJniJNI.NLESegmentImage_clone(this.swigCPtr, this);
        if (jNLESegmentImage_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentImage_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentImage(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentImage_getResource = NLEEditorJniJNI.NLESegmentImage_getResource(this.swigCPtr, this);
        if (jNLESegmentImage_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentImage_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLESegmentImage(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentImage_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
