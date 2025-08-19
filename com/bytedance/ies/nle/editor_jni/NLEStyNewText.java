package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStyNewText extends NLENode {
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

    public NLEStyNewText() {
        this(NLEEditorJniJNI.new_NLEStyNewText(), true);
    }

    public final boolean LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Canvas");
        }
        return NLEEditorJniJNI.NLEStyNewText_old_getCanvas(this.swigCPtr, this);
    }

    public final long LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("CanvasColor");
        }
        return NLEEditorJniJNI.NLEStyNewText_old_getCanvasColor(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("CanvasRoundCorner");
        }
        return NLEEditorJniJNI.NLEStyNewText_old_getCanvasRoundCorner(this.swigCPtr, this);
    }

    public final float LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("CanvasRoundRadius");
        }
        return NLEEditorJniJNI.NLEStyNewText_old_getCanvasRoundRadius(this.swigCPtr, this);
    }

    public final float LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("CanvasRoundRadiusScale");
        }
        return NLEEditorJniJNI.NLEStyNewText_old_getCanvasRoundRadiusScale(this.swigCPtr, this);
    }

    public final void LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasHeight", 0.1f);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasHeight(this.swigCPtr, this, 0.1f);
        }
    }

    public final void LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasWidth", 1.0f);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasWidth(this.swigCPtr, this, 1.0f);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyNewText_clone = NLEEditorJniJNI.NLEStyNewText_clone(this.swigCPtr, this);
        if (jNLEStyNewText_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyNewText_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyNewText(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEStyNewText nLEStyNewText) {
        if (nLEStyNewText == null) {
            return 0L;
        }
        return nLEStyNewText.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJI(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Canvas", z);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvas(this.swigCPtr, this, z);
        }
    }

    public final void LJII(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("CanvasColor", j);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasColor(this.swigCPtr, this, j);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("CanvasCustomized", z);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasCustomized(this.swigCPtr, this, z);
        }
    }

    public final void LJIIJ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("CanvasRoundCorner", z);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasRoundCorner(this.swigCPtr, this, z);
        }
    }

    public final void LJIIJJI(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasRoundRadius", f);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasRoundRadius(this.swigCPtr, this, f);
        }
    }

    public final void LJIIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("CanvasRoundRadiusScale", f);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setCanvasRoundRadiusScale(this.swigCPtr, this, f);
        }
    }

    public final void LJIILJJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("LineMaxWidth", f);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setLineMaxWidth(this.swigCPtr, this, f);
        }
    }

    public final void LJIILL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("TypeSettingAlign", i);
        } else {
            NLEEditorJniJNI.NLEStyNewText_old_setTypeSettingAlign(this.swigCPtr, this, i);
        }
    }

    public NLEStyNewText(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyNewText_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
