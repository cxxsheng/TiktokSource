package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLERichTextSolidRender extends NLENode {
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

    public NLERichTextSolidRender() {
        this(NLEEditorJniJNI.new_NLERichTextSolidRender(), true);
    }

    public final long LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Color");
        }
        return NLEEditorJniJNI.NLERichTextSolidRender_old_getColor(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERichTextSolidRender_clone = NLEEditorJniJNI.NLERichTextSolidRender_clone(this.swigCPtr, this);
        if (jNLERichTextSolidRender_clone == 0) {
            return null;
        }
        return new NLENode(jNLERichTextSolidRender_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERichTextSolidRender(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLERichTextSolidRender nLERichTextSolidRender) {
        return nLERichTextSolidRender.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZJ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("Color", j);
        } else {
            NLEEditorJniJNI.NLERichTextSolidRender_old_setColor(this.swigCPtr, this, j);
        }
    }

    public NLERichTextSolidRender(long j, boolean z) {
        super(NLEEditorJniJNI.NLERichTextSolidRender_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
