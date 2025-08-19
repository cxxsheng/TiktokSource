package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStyText extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final String LJJJJIZL() {
        return NLEEditorJniJNI.NLEStyText_toEffectJsonString(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEStyText() {
        this(NLEEditorJniJNI.new_NLEStyText__SWIG_0(), true);
    }

    public final int LIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("AlignType");
        }
        return NLEEditorJniJNI.NLEStyText_old_getAlignType(this.swigCPtr, this);
    }

    public final boolean LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Background");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackground(this.swigCPtr, this);
    }

    public final long LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("BackgroundColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundColor(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BackgroundHeight");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundHeight(this.swigCPtr, this);
    }

    public final boolean LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("BackgroundRoundCorner");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundRoundCorner(this.swigCPtr, this);
    }

    public final float LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BackgroundRoundRadius");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundRoundRadius(this.swigCPtr, this);
    }

    public final float LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BackgroundRoundRadiusScale");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundRoundRadiusScale(this.swigCPtr, this);
    }

    public final float LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BackgroundWidth");
        }
        return NLEEditorJniJNI.NLEStyText_old_getBackgroundWidth(this.swigCPtr, this);
    }

    public final NLEResourceNode LJIIIZ() {
        long jNLEStyText_getFlower = NLEEditorJniJNI.NLEStyText_getFlower(this.swigCPtr, this);
        if (jNLEStyText_getFlower == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyText_getFlower, true);
    }

    public final NLEResourceNode LJIIJ() {
        long jNLEStyText_getFont = NLEEditorJniJNI.NLEStyText_getFont(this.swigCPtr, this);
        if (jNLEStyText_getFont == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyText_getFont, true);
    }

    public final boolean LJIIJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Outline");
        }
        return NLEEditorJniJNI.NLEStyText_old_getOutline(this.swigCPtr, this);
    }

    public final long LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("OutlineColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_getOutlineColor(this.swigCPtr, this);
    }

    public final float LJIILIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("OutlineWidth");
        }
        return NLEEditorJniJNI.NLEStyText_old_getOutlineWidth(this.swigCPtr, this);
    }

    public final long LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("ShadowColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_getShadowColor(this.swigCPtr, this);
    }

    public final float LJIILL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("ShadowOffsetX");
        }
        return NLEEditorJniJNI.NLEStyText_old_getShadowOffsetX(this.swigCPtr, this);
    }

    public final float LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("ShadowOffsetY");
        }
        return NLEEditorJniJNI.NLEStyText_old_getShadowOffsetY(this.swigCPtr, this);
    }

    public final float LJIIZILJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("ShadowSmoothing");
        }
        return NLEEditorJniJNI.NLEStyText_old_getShadowSmoothing(this.swigCPtr, this);
    }

    public final long LJIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("TextColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_getTextColor(this.swigCPtr, this);
    }

    public final boolean LJIJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("AlignType");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasAlignType(this.swigCPtr, this);
    }

    public final boolean LJIJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Background");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackground(this.swigCPtr, this);
    }

    public final boolean LJIJJLI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundColor(this.swigCPtr, this);
    }

    public final boolean LJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundHeight");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundHeight(this.swigCPtr, this);
    }

    public final boolean LJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundRoundCorner");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundRoundCorner(this.swigCPtr, this);
    }

    public final boolean LJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundRoundRadius");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundRoundRadius(this.swigCPtr, this);
    }

    public final boolean LJJIFFI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundRoundRadiusScale");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundRoundRadiusScale(this.swigCPtr, this);
    }

    public final boolean LJJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BackgroundWidth");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasBackgroundWidth(this.swigCPtr, this);
    }

    public final boolean LJJIII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Outline");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasOutline(this.swigCPtr, this);
    }

    public final boolean LJJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("OutlineColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasOutlineColor(this.swigCPtr, this);
    }

    public final boolean LJJIIJZLJL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("OutlineWidth");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasOutlineWidth(this.swigCPtr, this);
    }

    public final boolean LJJIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("TextColor");
        }
        return NLEEditorJniJNI.NLEStyText_old_hasTextColor(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyText_clone = NLEEditorJniJNI.NLEStyText_clone(this.swigCPtr, this);
        if (jNLEStyText_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyText_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyText(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJIIIIZZ(NLEStyText nLEStyText) {
        if (nLEStyText == null) {
            return 0L;
        }
        return nLEStyText.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJIZ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEStyText_setFont(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJJIIZI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("AlignType", i);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setAlignType(this.swigCPtr, this, i);
        }
    }

    public final void LJJIJ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Background", z);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackground(this.swigCPtr, this, z);
        }
    }

    public final void LJJIJIIJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("BackgroundColor", j);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundColor(this.swigCPtr, this, j);
        }
    }

    public final void LJJIJIIJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("BackgroundHeight", f);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundHeight(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("BackgroundRoundCorner", z);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundRoundCorner(this.swigCPtr, this, z);
        }
    }

    public final void LJJIJL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("BackgroundRoundRadius", f);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundRoundRadius(this.swigCPtr, this, f);
        }
    }

    public final void LJJIJLIJ(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("BackgroundRoundRadiusScale", f);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundRoundRadiusScale(this.swigCPtr, this, f);
        }
    }

    public final void LJJIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("BackgroundWidth", f);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setBackgroundWidth(this.swigCPtr, this, f);
        }
    }

    public final void LJJJ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("FontSize", j);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setFontSize(this.swigCPtr, this, j);
        }
    }

    public final void LJJJI(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Outline", z);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setOutline(this.swigCPtr, this, z);
        }
    }

    public final void LJJJIL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("OutlineColor", j);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setOutlineColor(this.swigCPtr, this, j);
        }
    }

    public final void LJJJJ(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("OutlineWidth", f);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setOutlineWidth(this.swigCPtr, this, f);
        }
    }

    public final void LJJJJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("TextColor", j);
        } else {
            NLEEditorJniJNI.NLEStyText_old_setTextColor(this.swigCPtr, this, j);
        }
    }

    public NLEStyText(String str) {
        this(NLEEditorJniJNI.new_NLEStyText__SWIG_2(str), true);
    }

    public NLEStyText(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyText_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
