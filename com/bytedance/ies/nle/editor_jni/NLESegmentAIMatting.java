package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentAIMatting extends NLESegment {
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

    public NLESegmentAIMatting() {
        this(NLEEditorJniJNI.new_NLESegmentAIMatting(), true);
    }

    public final int LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("MattingType");
        }
        return NLEEditorJniJNI.NLESegmentAIMatting_old_getMattingType(this.swigCPtr, this);
    }

    public final NLEResourceNode LIZJ() {
        long jNLESegmentAIMatting_getResourceAiMatting = NLEEditorJniJNI.NLESegmentAIMatting_getResourceAiMatting(this.swigCPtr, this);
        if (jNLESegmentAIMatting_getResourceAiMatting == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentAIMatting_getResourceAiMatting, true);
    }

    public final String LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("WorkSpace");
        }
        return NLEEditorJniJNI.NLESegmentAIMatting_old_getWorkSpace(this.swigCPtr, this);
    }

    public final void LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("DisableDownSampleForBach", true);
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setDisableDownSampleForBach(this.swigCPtr, this, true);
        }
    }

    public final void LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("DisableSaveCacheInCompile", true);
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setDisableSaveCacheInCompile(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentAIMatting_clone = NLEEditorJniJNI.NLESegmentAIMatting_clone(this.swigCPtr, this);
        if (jNLESegmentAIMatting_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentAIMatting_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentAIMatting(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentAIMatting_getResource = NLEEditorJniJNI.NLESegmentAIMatting_getResource(this.swigCPtr, this);
        if (jNLESegmentAIMatting_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentAIMatting_getResource, true);
    }

    public static long LIZ(NLESegmentAIMatting nLESegmentAIMatting) {
        return nLESegmentAIMatting.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void checkFeatureList(String str) {
        NLEEditorJniJNI.NLESegmentAIMatting_checkFeatureList(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIIIZ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentAIMatting_setResourceAlgorithm(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("BlendBackGroundColor", i);
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setBlendBackGroundColor(this.swigCPtr, this, i);
        }
    }

    public final void LJIIIIZZ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("MattingType", i);
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setMattingType(this.swigCPtr, this, i);
        }
    }

    public final void LJIIJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("WorkSpace", str);
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setWorkSpace(this.swigCPtr, this, str);
        }
    }

    public final void LJFF(NLEMattingBlendMode nLEMattingBlendMode) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("BlendMode", nLEMattingBlendMode.swigValue());
        } else {
            NLEEditorJniJNI.NLESegmentAIMatting_old_setBlendMode(this.swigCPtr, this, nLEMattingBlendMode.swigValue());
        }
    }

    public NLESegmentAIMatting(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentAIMatting_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
