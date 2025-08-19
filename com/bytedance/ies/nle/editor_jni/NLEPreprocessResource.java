package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEPreprocessResource extends NLENode {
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

    public NLEPreprocessResource() {
        this(NLEEditorJniJNI.new_NLEPreprocessResource(), true);
    }

    public final String LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("KeyID");
        }
        return NLEEditorJniJNI.NLEPreprocessResource_old_getKeyID(this.swigCPtr, this);
    }

    public final String LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("StringValue");
        }
        return NLEEditorJniJNI.NLEPreprocessResource_old_getStringValue(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEPreprocessResource_clone = NLEEditorJniJNI.NLEPreprocessResource_clone(this.swigCPtr, this);
        if (jNLEPreprocessResource_clone == 0) {
            return null;
        }
        return new NLENode(jNLEPreprocessResource_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEPreprocessResource(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEResourceNode getResource() {
        long jNLEPreprocessResource_getResource = NLEEditorJniJNI.NLEPreprocessResource_getResource(this.swigCPtr, this);
        if (jNLEPreprocessResource_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEPreprocessResource_getResource, true);
    }

    public static long LIZ(NLEPreprocessResource nLEPreprocessResource) {
        if (nLEPreprocessResource == null) {
            return 0L;
        }
        return nLEPreprocessResource.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEPreprocessResource_setResource(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LIZLLL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("KeyID", str);
        } else {
            NLEEditorJniJNI.NLEPreprocessResource_old_setKeyID(this.swigCPtr, this, str);
        }
    }

    public final void LJFF(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("StringValue", str);
        } else {
            NLEEditorJniJNI.NLEPreprocessResource_old_setStringValue(this.swigCPtr, this, str);
        }
    }

    public NLEPreprocessResource(long j, boolean z) {
        super(NLEEditorJniJNI.NLEPreprocessResource_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
