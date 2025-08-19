package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEStyStickerAnim extends NLENode {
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

    public NLEStyStickerAnim() {
        this(NLEEditorJniJNI.new_NLEStyStickerAnim(), true);
    }

    public final NLEResourceNode LIZIZ() {
        long jNLEStyStickerAnim_getInAnim = NLEEditorJniJNI.NLEStyStickerAnim_getInAnim(this.swigCPtr, this);
        if (jNLEStyStickerAnim_getInAnim == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyStickerAnim_getInAnim, true);
    }

    public final int LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("InDuration");
        }
        return NLEEditorJniJNI.NLEStyStickerAnim_old_getInDuration(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Loop");
        }
        return NLEEditorJniJNI.NLEStyStickerAnim_old_getLoop(this.swigCPtr, this);
    }

    public final NLEResourceNode LJ() {
        long jNLEStyStickerAnim_getOutAnim = NLEEditorJniJNI.NLEStyStickerAnim_getOutAnim(this.swigCPtr, this);
        if (jNLEStyStickerAnim_getOutAnim == 0) {
            return null;
        }
        return new NLEResourceNode(jNLEStyStickerAnim_getOutAnim, true);
    }

    public final int LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("OutDuration");
        }
        return NLEEditorJniJNI.NLEStyStickerAnim_old_getOutDuration(this.swigCPtr, this);
    }

    public final boolean LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("InDuration");
        }
        return NLEEditorJniJNI.NLEStyStickerAnim_old_hasInDuration(this.swigCPtr, this);
    }

    public final boolean LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("OutDuration");
        }
        return NLEEditorJniJNI.NLEStyStickerAnim_old_hasOutDuration(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEStyStickerAnim_clone = NLEEditorJniJNI.NLEStyStickerAnim_clone(this.swigCPtr, this);
        if (jNLEStyStickerAnim_clone == 0) {
            return null;
        }
        return new NLENode(jNLEStyStickerAnim_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLEStyStickerAnim(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLEStyStickerAnim nLEStyStickerAnim) {
        if (nLEStyStickerAnim == null) {
            return 0L;
        }
        return nLEStyStickerAnim.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void checkFeatureList(String str) {
        NLEEditorJniJNI.NLEStyStickerAnim_checkFeatureList(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIIIIZZ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEStyStickerAnim_setInAnim(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIIJJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLEStyStickerAnim_setOutAnim(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJIIIZ(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("InDuration", i);
        } else {
            NLEEditorJniJNI.NLEStyStickerAnim_old_setInDuration(this.swigCPtr, this, i);
        }
    }

    public final void LJIIJ(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Loop", z);
        } else {
            NLEEditorJniJNI.NLEStyStickerAnim_old_setLoop(this.swigCPtr, this, z);
        }
    }

    public final void LJIIL(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("OutDuration", i);
        } else {
            NLEEditorJniJNI.NLEStyStickerAnim_old_setOutDuration(this.swigCPtr, this, i);
        }
    }

    public NLEStyStickerAnim(long j, boolean z) {
        super(NLEEditorJniJNI.NLEStyStickerAnim_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
