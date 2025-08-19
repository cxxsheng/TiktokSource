package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentImageSticker extends NLESegmentSticker {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegmentImageSticker_getType(this.swigCPtr, this));
    }

    public NLESegmentImageSticker() {
        this(NLEEditorJniJNI.new_NLESegmentImageSticker(), true);
    }

    public final NLEResourceNode LJIIJ() {
        long jNLESegmentImageSticker_getImageFile = NLEEditorJniJNI.NLESegmentImageSticker_getImageFile(this.swigCPtr, this);
        if (jNLESegmentImageSticker_getImageFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentImageSticker_getImageFile, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentImageSticker_clone = NLEEditorJniJNI.NLESegmentImageSticker_clone(this.swigCPtr, this);
        if (jNLESegmentImageSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentImageSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentImageSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentImageSticker_getResource = NLEEditorJniJNI.NLESegmentImageSticker_getResource(this.swigCPtr, this);
        if (jNLESegmentImageSticker_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentImageSticker_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIIJJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentImageSticker_setImageFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentImageSticker LJIIIZ(NLESegment nLESegment) {
        long jNLESegmentImageSticker_dynamicCast = NLEEditorJniJNI.NLESegmentImageSticker_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentImageSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentImageSticker(jNLESegmentImageSticker_dynamicCast, true);
    }

    public final void LJIIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("NewEffectProtocol", z);
        } else {
            NLEEditorJniJNI.NLESegmentImageSticker_old_setNewEffectProtocol(this.swigCPtr, this, z);
        }
    }

    public NLESegmentImageSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentImageSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
