package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentSticker extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    public final ArrayList<String> LJ() {
        return NLEEditorJniJNI.NLESegmentSticker_getInfoStringList(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentSticker() {
        this(NLEEditorJniJNI.new_NLESegmentSticker(), true);
    }

    public final NLEStyStickerAnim LIZIZ() {
        long jNLESegmentSticker_getAnimation = NLEEditorJniJNI.NLESegmentSticker_getAnimation(this.swigCPtr, this);
        if (jNLESegmentSticker_getAnimation == 0) {
            return null;
        }
        return new NLEStyStickerAnim(jNLESegmentSticker_getAnimation, true);
    }

    public final String LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("EffectInfo");
        }
        return NLEEditorJniJNI.NLESegmentSticker_old_getEffectInfo(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentSticker_clone = NLEEditorJniJNI.NLESegmentSticker_clone(this.swigCPtr, this);
        if (jNLESegmentSticker_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentSticker_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentSticker(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final float getAlpha() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Alpha");
        }
        return NLEEditorJniJNI.NLESegmentSticker_old_getAlpha(this.swigCPtr, this);
    }

    public final boolean hasAlpha() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Alpha");
        }
        return NLEEditorJniJNI.NLESegmentSticker_old_hasAlpha(this.swigCPtr, this);
    }

    public static long LIZJ(NLESegmentBrushSticker nLESegmentBrushSticker) {
        if (nLESegmentBrushSticker == null) {
            return 0L;
        }
        return ((NLESegmentSticker) nLESegmentBrushSticker).swigCPtr;
    }

    public final void LJII(ArrayList<String> arrayList) {
        NLEEditorJniJNI.NLESegmentSticker_setInfoStringList(this.swigCPtr, this, arrayList);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(NLEStyStickerAnim nLEStyStickerAnim) {
        NLEEditorJniJNI.NLESegmentSticker_setAnimation(this.swigCPtr, this, NLEStyStickerAnim.LIZ(nLEStyStickerAnim), nLEStyStickerAnim);
    }

    public static NLESegmentSticker LIZ(NLENode nLENode) {
        long jNLESegmentSticker_dynamicCast = NLEEditorJniJNI.NLESegmentSticker_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentSticker_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentSticker(jNLESegmentSticker_dynamicCast, true);
    }

    public final void LJI(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("EffectInfo", str);
        } else {
            NLEEditorJniJNI.NLESegmentSticker_old_setEffectInfo(this.swigCPtr, this, str);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Visible", z);
        } else {
            NLEEditorJniJNI.NLESegmentSticker_old_setVisible(this.swigCPtr, this, z);
        }
    }

    public final void setAlpha(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Alpha", f);
        } else {
            NLEEditorJniJNI.NLESegmentSticker_old_setAlpha(this.swigCPtr, this, f);
        }
    }

    public NLESegmentSticker(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentSticker_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
