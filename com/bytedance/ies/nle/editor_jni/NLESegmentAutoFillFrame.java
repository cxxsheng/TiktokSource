package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentAutoFillFrame extends NLESegment {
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

    public NLESegmentAutoFillFrame() {
        this(NLEEditorJniJNI.new_NLESegmentAutoFillFrame(), true);
    }

    public final void LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("AlgScale", 1.0f);
        } else {
            NLEEditorJniJNI.NLESegmentAutoFillFrame_old_setAlgScale(this.swigCPtr, this, 1.0f);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentAutoFillFrame_clone = NLEEditorJniJNI.NLESegmentAutoFillFrame_clone(this.swigCPtr, this);
        if (jNLESegmentAutoFillFrame_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentAutoFillFrame_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentAutoFillFrame(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentAutoFillFrame_getResource = NLEEditorJniJNI.NLESegmentAutoFillFrame_getResource(this.swigCPtr, this);
        if (jNLESegmentAutoFillFrame_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentAutoFillFrame_getResource, true);
    }

    public static long LIZ(NLESegmentAutoFillFrame nLESegmentAutoFillFrame) {
        return nLESegmentAutoFillFrame.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZLLL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentAutoFillFrame_setEffectSDKAutoFillFrame(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LIZJ(NLEAutoFillAlgType nLEAutoFillAlgType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("AutoFillAlgType", nLEAutoFillAlgType.swigValue());
        } else {
            NLEEditorJniJNI.NLESegmentAutoFillFrame_old_setAutoFillAlgType(this.swigCPtr, this, nLEAutoFillAlgType.swigValue());
        }
    }

    public NLESegmentAutoFillFrame(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentAutoFillFrame_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
