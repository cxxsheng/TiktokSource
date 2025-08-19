package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLERichTextStroke extends NLERichTextDeco {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERichTextStroke() {
        this(NLEEditorJniJNI.new_NLERichTextStroke(), true);
    }

    public final float LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Width");
        }
        return NLEEditorJniJNI.NLERichTextStroke_old_getWidth(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERichTextStroke_clone = NLEEditorJniJNI.NLERichTextStroke_clone(this.swigCPtr, this);
        if (jNLERichTextStroke_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichTextStroke_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLERichTextStroke(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZLLL(NLERichTextStroke nLERichTextStroke) {
        return nLERichTextStroke.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLERichTextDeco, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Width", f);
        } else {
            NLEEditorJniJNI.NLERichTextStroke_old_setWidth(this.swigCPtr, this, f);
        }
    }

    public NLERichTextStroke(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichTextStroke_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
