package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLESegmentLayerSticker extends NLESegmentInfoSticker {
    public transient boolean LIZJ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentLayerSticker() {
        this(NLEEditorJniJNI.new_NLESegmentLayerSticker(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentLayerSticker_clone = NLEEditorJniJNI.NLESegmentLayerSticker_clone(this.swigCPtr, this);
        if (jNLESegmentLayerSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentLayerSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZJ) {
                this.LIZJ = false;
                NLEEditorJniJNI.delete_NLESegmentLayerSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentLayerSticker_getResource = NLEEditorJniJNI.NLESegmentLayerSticker_getResource(this.swigCPtr, this);
        if (jNLESegmentLayerSticker_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentLayerSticker_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker, com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZJ = z;
        super.swigSetCMemOwn(z);
    }

    public NLESegmentLayerSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentLayerSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZJ = z;
        this.swigCPtr = j;
    }
}
