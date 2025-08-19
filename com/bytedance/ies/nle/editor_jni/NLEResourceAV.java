package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEResourceAV extends NLEResourceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEResourceAV() {
        this(NLEEditorJniJNI.new_NLEResourceAV(), true);
    }

    public final String LJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("FileInfo");
        }
        return NLEEditorJniJNI.NLEResourceAV_old_getFileInfo(this.swigCPtr, this);
    }

    public final boolean LJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("HasAudio");
        }
        return NLEEditorJniJNI.NLEResourceAV_old_getHasAudio(this.swigCPtr, this);
    }

    public final String LJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("ReverseResourceFile");
        }
        return NLEEditorJniJNI.NLEResourceAV_old_getReverseResourceFile(this.swigCPtr, this);
    }

    public final boolean LJJIFFI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("FileInfo");
        }
        return NLEEditorJniJNI.NLEResourceAV_old_hasFileInfo(this.swigCPtr, this);
    }

    public final boolean LJJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("ReverseResourceFile");
        }
        return NLEEditorJniJNI.NLEResourceAV_old_hasReverseResourceFile(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEResourceAV_clone = NLEEditorJniJNI.NLEResourceAV_clone(this.swigCPtr, this);
        if (jNLEResourceAV_clone == 0) {
            return null;
        }
        return new NLENode(jNLEResourceAV_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEResourceAV(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJIJJLI(NLEResourceAV nLEResourceAV) {
        if (nLEResourceAV == null) {
            return 0L;
        }
        return nLEResourceAV.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLEResourceAV LJIJJ(NLENode nLENode) {
        long jNLEResourceAV_dynamicCast = NLEEditorJniJNI.NLEResourceAV_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLEResourceAV_dynamicCast == 0) {
            return null;
        }
        return new NLEResourceAV(jNLEResourceAV_dynamicCast, true);
    }

    public final void LJJIII(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("FileInfo", str);
        } else {
            NLEEditorJniJNI.NLEResourceAV_old_setFileInfo(this.swigCPtr, this, str);
        }
    }

    public final void LJJIIJ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("HasAudio", z);
        } else {
            NLEEditorJniJNI.NLEResourceAV_old_setHasAudio(this.swigCPtr, this, z);
        }
    }

    public final void LJJIIJZLJL(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("ReverseResourceFile", str);
        } else {
            NLEEditorJniJNI.NLEResourceAV_old_setReverseResourceFile(this.swigCPtr, this, str);
        }
    }

    public NLEResourceAV(long j, boolean z) {
        super(NLEEditorJniJNI.NLEResourceAV_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
