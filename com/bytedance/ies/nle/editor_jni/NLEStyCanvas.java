package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStyCanvas extends NLENode {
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

    public NLEStyCanvas() {
        this(NLEEditorJniJNI.new_NLEStyCanvas(), true);
    }

    public final boolean LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Antialiasing");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getAntialiasing(this.swigCPtr, this);
    }

    public final float LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BlurRadius");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getBlurRadius(this.swigCPtr, this);
    }

    public final long LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("BorderColor");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getBorderColor(this.swigCPtr, this);
    }

    public final long LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("BorderWidth");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getBorderWidth(this.swigCPtr, this);
    }

    public final long LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Color");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getColor(this.swigCPtr, this);
    }

    public final long LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("EndColor");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getEndColor(this.swigCPtr, this);
    }

    public final NLEResourceNode LJIIIIZZ() {
        long jNLEStyCanvas_getImage = NLEEditorJniJNI.NLEStyCanvas_getImage(this.swigCPtr, this);
        if (jNLEStyCanvas_getImage == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyCanvas_getImage, true);
    }

    public final long LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("StartColor");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_getStartColor(this.swigCPtr, this);
    }

    public final boolean LJIIJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BorderColor");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_hasBorderColor(this.swigCPtr, this);
    }

    public final boolean LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BorderWidth");
        }
        return NLEEditorJniJNI.NLEStyCanvas_old_hasBorderWidth(this.swigCPtr, this);
    }

    public final void LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Antialiasing", true);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setAntialiasing(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyCanvas_clone = NLEEditorJniJNI.NLEStyCanvas_clone(this.swigCPtr, this);
        if (jNLEStyCanvas_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyCanvas_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyCanvas(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLECanvasType LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLECanvasType.swigToEnum(getEnumProperty("Type"));
        }
        return NLECanvasType.swigToEnum(NLEEditorJniJNI.NLEStyCanvas_old_getType(this.swigCPtr, this));
    }

    public static long LJFF(NLEStyCanvas nLEStyCanvas) {
        if (nLEStyCanvas == null) {
            return 0L;
        }
        return nLEStyCanvas.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEStyCanvas_setImage(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLEStyCanvas LIZ(NLEStyCanvas nLEStyCanvas) {
        long jNLEStyCanvas_dynamicCast = NLEEditorJniJNI.NLEStyCanvas_dynamicCast(NLENode.getCPtr(nLEStyCanvas), nLEStyCanvas);
        if (jNLEStyCanvas_dynamicCast == 0) {
            return null;
        }
        return new NLEStyCanvas(jNLEStyCanvas_dynamicCast, true);
    }

    public final void LJIILJJIL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("BorderColor", j);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setBorderColor(this.swigCPtr, this, j);
        }
    }

    public final void LJIILL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("BorderWidth", j);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setBorderWidth(this.swigCPtr, this, j);
        }
    }

    public final void LJIILLIIL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Color", j);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setColor(this.swigCPtr, this, j);
        }
    }

    public final void LJIIZILJ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("EndColor", j);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setEndColor(this.swigCPtr, this, j);
        }
    }

    public final void LJIJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("StartColor", j);
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setStartColor(this.swigCPtr, this, j);
        }
    }

    public final void LJIJJ(NLECanvasType nLECanvasType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("Type", nLECanvasType.swigValue());
        } else {
            NLEEditorJniJNI.NLEStyCanvas_old_setType(this.swigCPtr, this, nLECanvasType.swigValue());
        }
    }

    public NLEStyCanvas(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyCanvas_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
