package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentInfoSticker extends NLESegmentSticker {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void copyValueNotMappedToStage() {
        NLEEditorJniJNI.NLESegmentInfoSticker_copyValueNotMappedToStage(this.swigCPtr, this);
    }

    public NLESegmentInfoSticker() {
        this(NLEEditorJniJNI.new_NLESegmentInfoSticker(), true);
    }

    public final boolean LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("AddWithBuffer");
        }
        return NLEEditorJniJNI.NLESegmentInfoSticker_old_getAddWithBuffer(this.swigCPtr, this);
    }

    public final NLEResourceNode LJIIJJI() {
        long jNLESegmentInfoSticker_getEffectSDKFile = NLEEditorJniJNI.NLESegmentInfoSticker_getEffectSDKFile(this.swigCPtr, this);
        if (jNLESegmentInfoSticker_getEffectSDKFile == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentInfoSticker_getEffectSDKFile, true);
    }

    public final void LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("AddWithBuffer", true);
        } else {
            NLEEditorJniJNI.NLESegmentInfoSticker_old_setAddWithBuffer(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentInfoSticker_clone = NLEEditorJniJNI.NLESegmentInfoSticker_clone(this.swigCPtr, this);
        if (jNLESegmentInfoSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentInfoSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentInfoSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public NLEResourceNode getResource() {
        long jNLESegmentInfoSticker_getResource = NLEEditorJniJNI.NLESegmentInfoSticker_getResource(this.swigCPtr, this);
        if (jNLESegmentInfoSticker_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentInfoSticker_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentSticker, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIILIIL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentInfoSticker_setEffectSDKFile(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentInfoSticker LJIIIZ(NLENode nLENode) {
        long jNLESegmentInfoSticker_dynamicCast = NLEEditorJniJNI.NLESegmentInfoSticker_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentInfoSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentInfoSticker(jNLESegmentInfoSticker_dynamicCast, true);
    }

    public final void LJIILJJIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("NewEffectProtocol", z);
        } else {
            NLEEditorJniJNI.NLESegmentInfoSticker_old_setNewEffectProtocol(this.swigCPtr, this, z);
        }
    }

    public NLESegmentInfoSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentInfoSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
