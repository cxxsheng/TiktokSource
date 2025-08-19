package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEMVExternalAlgorithmResult extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEMVExternalAlgorithmResult() {
        this(NLEEditorJniJNI.new_NLEMVExternalAlgorithmResult(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEMVExternalAlgorithmResult_clone = NLEEditorJniJNI.NLEMVExternalAlgorithmResult_clone(this.swigCPtr, this);
        if (jNLEMVExternalAlgorithmResult_clone == 0) {
            return null;
        }
        return new NLENode(jNLEMVExternalAlgorithmResult_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEMVExternalAlgorithmResult(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult) {
        return nLEMVExternalAlgorithmResult.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEMVExternalAlgorithmResult_setMask(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LIZLLL(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEMVExternalAlgorithmResult_setPhoto(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LIZIZ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("AlgorithmName", str);
        } else {
            NLEEditorJniJNI.NLEMVExternalAlgorithmResult_old_setAlgorithmName(this.swigCPtr, this, str);
        }
    }

    public final void LJ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("ResultInType", i);
        } else {
            NLEEditorJniJNI.NLEMVExternalAlgorithmResult_old_setResultInType(this.swigCPtr, this, i);
        }
    }

    public NLEMVExternalAlgorithmResult(long j, boolean z) {
        super(NLEEditorJniJNI.NLEMVExternalAlgorithmResult_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
