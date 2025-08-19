package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLETextTemplateClip extends NLENode {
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

    public NLETextTemplateClip() {
        this(NLEEditorJniJNI.new_NLETextTemplateClip(), true);
    }

    public final String LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("Content");
        }
        return NLEEditorJniJNI.NLETextTemplateClip_old_getContent(this.swigCPtr, this);
    }

    public final NLEStyText LIZJ() {
        long jNLETextTemplateClip_getContentStyle = NLEEditorJniJNI.NLETextTemplateClip_getContentStyle(this.swigCPtr, this);
        if (jNLETextTemplateClip_getContentStyle == 0) {
            return null;
        }
        return new NLEStyText(jNLETextTemplateClip_getContentStyle, true);
    }

    public final int LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("Index");
        }
        return NLEEditorJniJNI.NLETextTemplateClip_old_getIndex(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLETextTemplateClip_clone = NLEEditorJniJNI.NLETextTemplateClip_clone(this.swigCPtr, this);
        if (jNLETextTemplateClip_clone == 0) {
            return null;
        }
        return new NLENode(jNLETextTemplateClip_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLETextTemplateClip(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLETextTemplateClip nLETextTemplateClip) {
        return nLETextTemplateClip.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(NLEStyText nLEStyText) {
        NLEEditorJniJNI.NLETextTemplateClip_setContentStyle(this.swigCPtr, this, NLEStyText.LJIIIIZZ(nLEStyText), nLEStyText);
    }

    public final void LJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("Content", str);
        } else {
            NLEEditorJniJNI.NLETextTemplateClip_old_setContent(this.swigCPtr, this, str);
        }
    }

    public final void LJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("Index", i);
        } else {
            NLEEditorJniJNI.NLETextTemplateClip_old_setIndex(this.swigCPtr, this, i);
        }
    }

    public NLETextTemplateClip(long j, boolean z) {
        super(NLEEditorJniJNI.NLETextTemplateClip_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
