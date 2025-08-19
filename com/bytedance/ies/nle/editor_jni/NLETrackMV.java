package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLETrackMV extends NLETrack {
    public transient boolean LIZJ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLETrackMV() {
        this(NLEEditorJniJNI.new_NLETrackMV(), true);
    }

    public final NLEResourceNode LJLJL() {
        long jNLETrackMV_getAlgorithm = NLEEditorJniJNI.NLETrackMV_getAlgorithm(this.swigCPtr, this);
        if (jNLETrackMV_getAlgorithm == 0) {
            return null;
        }
        return new NLEResourceNode(jNLETrackMV_getAlgorithm, true);
    }

    public final NLEResourceNode LJLJLJ() {
        long jNLETrackMV_getMV = NLEEditorJniJNI.NLETrackMV_getMV(this.swigCPtr, this);
        if (jNLETrackMV_getMV == 0) {
            return null;
        }
        return new NLEResourceNode(jNLETrackMV_getMV, true);
    }

    public final int LJLJLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("MVResolution");
        }
        return NLEEditorJniJNI.NLETrackMV_old_getMVResolution(this.swigCPtr, this);
    }

    public final boolean LJLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("SingleVideo");
        }
        return NLEEditorJniJNI.NLETrackMV_old_getSingleVideo(this.swigCPtr, this);
    }

    public final boolean LJLLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("MVResolution");
        }
        return NLEEditorJniJNI.NLETrackMV_old_hasMVResolution(this.swigCPtr, this);
    }

    public final boolean LJLLILLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("SingleVideo");
        }
        return NLEEditorJniJNI.NLETrackMV_old_hasSingleVideo(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETrackMV_clone = NLEEditorJniJNI.NLETrackMV_clone(this.swigCPtr, this);
        if (jNLETrackMV_clone == 0) {
            return null;
        }
        return new NLENode(jNLETrackMV_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZJ) {
                this.LIZJ = false;
                NLEEditorJniJNI.delete_NLETrackMV(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZJ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJLJJL(NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult) {
        NLEEditorJniJNI.NLETrackMV_addMask(this.swigCPtr, this, NLEMVExternalAlgorithmResult.LIZ(nLEMVExternalAlgorithmResult), nLEMVExternalAlgorithmResult);
    }

    public final void LJLLJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLETrackMV_setAlgorithm(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJLLLL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLETrackMV_setMV(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLETrackMV LJLJJLL(NLENode nLENode) {
        long jNLETrackMV_dynamicCast = NLEEditorJniJNI.NLETrackMV_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLETrackMV_dynamicCast == 0) {
            return null;
        }
        return new NLETrackMV(jNLETrackMV_dynamicCast, true);
    }

    public final void LJLLL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ExtraParams", str);
        } else {
            NLEEditorJniJNI.NLETrackMV_old_setExtraParams(this.swigCPtr, this, str);
        }
    }

    public final void LJLLLLLL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("MVResolution", i);
        } else {
            NLEEditorJniJNI.NLETrackMV_old_setMVResolution(this.swigCPtr, this, i);
        }
    }

    public NLETrackMV(long j, boolean z) {
        super(NLEEditorJniJNI.NLETrackMV_SWIGSmartPtrUpcast(j), true);
        this.LIZJ = z;
        this.swigCPtr = j;
    }
}
