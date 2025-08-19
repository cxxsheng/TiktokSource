package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLERefactoredComposerSegment extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLERefactoredComposerSegmentItem> LIZLLL() {
        return NLEEditorJniJNI.NLERefactoredComposerSegment_getRefactoredComposerSegmentItemLists(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERefactoredComposerSegment() {
        this(NLEEditorJniJNI.new_NLERefactoredComposerSegment(), true);
    }

    public final void LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("SaveInTemplate", true);
        } else {
            NLEEditorJniJNI.NLERefactoredComposerSegment_old_setSaveInTemplate(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERefactoredComposerSegment_clone = NLEEditorJniJNI.NLERefactoredComposerSegment_clone(this.swigCPtr, this);
        if (jNLERefactoredComposerSegment_clone == 0) {
            return null;
        }
        return new NLENode(jNLERefactoredComposerSegment_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERefactoredComposerSegment(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZJ(NLERefactoredComposerSegment nLERefactoredComposerSegment) {
        return nLERefactoredComposerSegment.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem) {
        NLEEditorJniJNI.NLERefactoredComposerSegment_addRefactoredComposerSegmentItemList(this.swigCPtr, this, NLERefactoredComposerSegmentItem.LIZJ(nLERefactoredComposerSegmentItem), nLERefactoredComposerSegmentItem);
    }

    public static NLERefactoredComposerSegment LIZIZ(NLESegment nLESegment) {
        long jNLERefactoredComposerSegment_dynamicCast = NLEEditorJniJNI.NLERefactoredComposerSegment_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLERefactoredComposerSegment_dynamicCast == 0) {
            return null;
        }
        return new NLERefactoredComposerSegment(jNLERefactoredComposerSegment_dynamicCast, true);
    }

    public NLERefactoredComposerSegment(long j, boolean z) {
        super(NLEEditorJniJNI.NLERefactoredComposerSegment_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
