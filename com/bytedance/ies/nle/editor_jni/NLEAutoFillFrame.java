package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLEAutoFillFrame extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLEAutoFillFrame() {
        this(NLEEditorJniJNI.new_NLEAutoFillFrame(), true);
    }

    public final boolean LJJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("isTemplate");
        }
        return NLEEditorJniJNI.NLEAutoFillFrame_old_getisTemplate(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLEAutoFillFrame_clone = NLEEditorJniJNI.NLEAutoFillFrame_clone(this.swigCPtr, this);
        if (jNLEAutoFillFrame_clone == 0) {
            return null;
        }
        return new NLENode(jNLEAutoFillFrame_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLEAutoFillFrame(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LJJJI(NLEAutoFillFrame nLEAutoFillFrame) {
        return nLEAutoFillFrame.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJJ(NLESegmentAutoFillFrame nLESegmentAutoFillFrame) {
        NLEEditorJniJNI.NLEAutoFillFrame_setSegment(this.swigCPtr, this, NLESegmentAutoFillFrame.LIZ(nLESegmentAutoFillFrame), nLESegmentAutoFillFrame);
    }

    public NLEAutoFillFrame(long j, boolean z) {
        super(NLEEditorJniJNI.NLEAutoFillFrame_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
