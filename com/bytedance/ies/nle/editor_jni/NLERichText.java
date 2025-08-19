package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLERichText extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final void LIZIZ() {
        NLEEditorJniJNI.NLERichText_clearStyles(this.swigCPtr, this);
    }

    public final ArrayList<NLERichTextStyle> LIZJ() {
        return NLEEditorJniJNI.NLERichText_getStyless(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERichText() {
        this(NLEEditorJniJNI.new_NLERichText(), true);
    }

    public final String LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("Text");
        }
        return NLEEditorJniJNI.NLERichText_old_getText(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERichText_clone = NLEEditorJniJNI.NLERichText_clone(this.swigCPtr, this);
        if (jNLERichText_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichText_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERichText(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLERichTextStyle nLERichTextStyle) {
        NLEEditorJniJNI.NLERichText_addStyles(this.swigCPtr, this, NLERichTextStyle.LIZLLL(nLERichTextStyle), nLERichTextStyle);
    }

    public final void LJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("Text", str);
        } else {
            NLEEditorJniJNI.NLERichText_old_setText(this.swigCPtr, this, str);
        }
    }

    public NLERichText(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichText_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
