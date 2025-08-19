package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLERenderImageResizeInfo extends NLENode {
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

    public NLERenderImageResizeInfo() {
        this(NLEEditorJniJNI.new_NLERenderImageResizeInfo(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERenderImageResizeInfo_clone = NLEEditorJniJNI.NLERenderImageResizeInfo_clone(this.swigCPtr, this);
        if (jNLERenderImageResizeInfo_clone == 0) {
            return null;
        }
        return new NLENode(jNLERenderImageResizeInfo_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERenderImageResizeInfo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEResizeAlgorithm LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEResizeAlgorithm.swigToEnum(getEnumProperty("ResAlgorithm"));
        }
        return NLEResizeAlgorithm.swigToEnum(NLEEditorJniJNI.NLERenderImageResizeInfo_old_getResAlgorithm(this.swigCPtr, this));
    }

    public final NLEResFillMode LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEResFillMode.swigToEnum(getEnumProperty("ResFillMode"));
        }
        return NLEResFillMode.swigToEnum(NLEEditorJniJNI.NLERenderImageResizeInfo_old_getResFillMode(this.swigCPtr, this));
    }

    public static long LIZ(NLERenderImageResizeInfo nLERenderImageResizeInfo) {
        return nLERenderImageResizeInfo.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZLLL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("Height", i);
        } else {
            NLEEditorJniJNI.NLERenderImageResizeInfo_old_setHeight(this.swigCPtr, this, i);
        }
    }

    public final void LJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("Width", i);
        } else {
            NLEEditorJniJNI.NLERenderImageResizeInfo_old_setWidth(this.swigCPtr, this, i);
        }
    }

    public final void LJ(NLEResizeAlgorithm nLEResizeAlgorithm) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("ResAlgorithm", nLEResizeAlgorithm.swigValue());
        } else {
            NLEEditorJniJNI.NLERenderImageResizeInfo_old_setResAlgorithm(this.swigCPtr, this, nLEResizeAlgorithm.swigValue());
        }
    }

    public final void LJFF(NLEResFillMode nLEResFillMode) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("ResFillMode", nLEResFillMode.swigValue());
        } else {
            NLEEditorJniJNI.NLERenderImageResizeInfo_old_setResFillMode(this.swigCPtr, this, nLEResFillMode.swigValue());
        }
    }

    public NLERenderImageResizeInfo(long j, boolean z) {
        super(NLEEditorJniJNI.NLERenderImageResizeInfo_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
