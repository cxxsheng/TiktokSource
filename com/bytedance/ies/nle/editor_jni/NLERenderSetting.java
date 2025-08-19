package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLERenderSetting extends NLENode {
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

    public NLERenderSetting() {
        this(NLEEditorJniJNI.new_NLERenderSetting(), true);
    }

    public final int LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("CanvasHeight");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getCanvasHeight(this.swigCPtr, this);
    }

    public final int LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("CanvasWidth");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getCanvasWidth(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("DisableInternalRefresh");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getDisableInternalRefresh(this.swigCPtr, this);
    }

    public final boolean LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("DisableSeekAfterPrepare");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getDisableSeekAfterPrepare(this.swigCPtr, this);
    }

    public final boolean LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("EnableEffect");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getEnableEffect(this.swigCPtr, this);
    }

    public final NLERenderImageResizeInfo LJI() {
        long jNLERenderSetting_getImageResizeInfo = NLEEditorJniJNI.NLERenderSetting_getImageResizeInfo(this.swigCPtr, this);
        if (jNLERenderSetting_getImageResizeInfo == 0) {
            return null;
        }
        return new NLERenderImageResizeInfo(jNLERenderSetting_getImageResizeInfo, true);
    }

    public final int LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("MaxHeight");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getMaxHeight(this.swigCPtr, this);
    }

    public final int LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("MaxWidth");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_getMaxWidth(this.swigCPtr, this);
    }

    public final boolean LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("DisableSeekAfterPrepare");
        }
        return NLEEditorJniJNI.NLERenderSetting_old_hasDisableSeekAfterPrepare(this.swigCPtr, this);
    }

    public final void LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("DisableInternalRefresh", true);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setDisableInternalRefresh(this.swigCPtr, this, true);
        }
    }

    public final void LJIILL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("EnableEffect", false);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setEnableEffect(this.swigCPtr, this, false);
        }
    }

    public final void LJIJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("PreviewBackgroundColor", 0L);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setPreviewBackgroundColor(this.swigCPtr, this, 0L);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERenderSetting_clone = NLEEditorJniJNI.NLERenderSetting_clone(this.swigCPtr, this);
        if (jNLERenderSetting_clone == 0) {
            return null;
        }
        return new NLENode(jNLERenderSetting_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERenderSetting(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEPlayerPreviewMode LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEPlayerPreviewMode.swigToEnum(getEnumProperty("PreviewFillMode"));
        }
        return NLEPlayerPreviewMode.swigToEnum(NLEEditorJniJNI.NLERenderSetting_old_getPreviewFillMode(this.swigCPtr, this));
    }

    public static long LIZ(NLERenderSetting nLERenderSetting) {
        if (nLERenderSetting == null) {
            return 0L;
        }
        return nLERenderSetting.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIILLIIL(NLERenderImageResizeInfo nLERenderImageResizeInfo) {
        NLEEditorJniJNI.NLERenderSetting_setImageResizeInfo(this.swigCPtr, this, NLERenderImageResizeInfo.LIZ(nLERenderImageResizeInfo), nLERenderImageResizeInfo);
    }

    public final void LJIIJJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("CanvasHeight", i);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setCanvasHeight(this.swigCPtr, this, i);
        }
    }

    public final void LJIIL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("CanvasWidth", i);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setCanvasWidth(this.swigCPtr, this, i);
        }
    }

    public final void LJIILJJIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("DisableSeekAfterPrepare", z);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setDisableSeekAfterPrepare(this.swigCPtr, this, z);
        }
    }

    public final void LJIIZILJ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("MaxHeight", i);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setMaxHeight(this.swigCPtr, this, i);
        }
    }

    public final void LJIJ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("MaxWidth", i);
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setMaxWidth(this.swigCPtr, this, i);
        }
    }

    public final void LJIJJ(NLEPlayerPreviewMode nLEPlayerPreviewMode) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("PreviewFillMode", nLEPlayerPreviewMode.swigValue());
        } else {
            NLEEditorJniJNI.NLERenderSetting_old_setPreviewFillMode(this.swigCPtr, this, nLEPlayerPreviewMode.swigValue());
        }
    }

    public NLERenderSetting(long j, boolean z) {
        super(NLEEditorJniJNI.NLERenderSetting_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
