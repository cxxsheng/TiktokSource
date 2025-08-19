package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLERefactoredComposerSegmentItem extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    public final ArrayList<NLEStringFloatPair> LIZIZ() {
        return NLEEditorJniJNI.NLERefactoredComposerSegmentItem_getAttributeLists(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLERefactoredComposerSegmentItem() {
        this(NLEEditorJniJNI.new_NLERefactoredComposerSegmentItem(), true);
    }

    public final long LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("EndTime");
        }
        return NLEEditorJniJNI.NLERefactoredComposerSegmentItem_old_getEndTime(this.swigCPtr, this);
    }

    public final long LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("StartTime");
        }
        return NLEEditorJniJNI.NLERefactoredComposerSegmentItem_old_getStartTime(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLERefactoredComposerSegmentItem_clone = NLEEditorJniJNI.NLERefactoredComposerSegmentItem_clone(this.swigCPtr, this);
        if (jNLERefactoredComposerSegmentItem_clone == 0) {
            return null;
        }
        return new NLENode(jNLERefactoredComposerSegmentItem_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLERefactoredComposerSegmentItem(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEResourceNode getResource() {
        long jNLERefactoredComposerSegmentItem_getResource = NLEEditorJniJNI.NLERefactoredComposerSegmentItem_getResource(this.swigCPtr, this);
        if (jNLERefactoredComposerSegmentItem_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLERefactoredComposerSegmentItem_getResource, true);
    }

    public static long LIZJ(NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem) {
        if (nLERefactoredComposerSegmentItem == null) {
            return 0L;
        }
        return nLERefactoredComposerSegmentItem.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LIZ(NLEStringFloatPair nLEStringFloatPair) {
        NLEEditorJniJNI.NLERefactoredComposerSegmentItem_addAttributeList(this.swigCPtr, this, NLEStringFloatPair.LIZIZ(nLEStringFloatPair), nLEStringFloatPair);
    }

    public final void LJII(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLERefactoredComposerSegmentItem_setResource(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJFF(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("EndTime", -2L);
        } else {
            NLEEditorJniJNI.NLERefactoredComposerSegmentItem_old_setEndTime(this.swigCPtr, this, -2L);
        }
    }

    public final void LJI(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("IsVisible", z);
        } else {
            NLEEditorJniJNI.NLERefactoredComposerSegmentItem_old_setIsVisible(this.swigCPtr, this, z);
        }
    }

    public final void LJIIIIZZ(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("StartTime", j);
        } else {
            NLEEditorJniJNI.NLERefactoredComposerSegmentItem_old_setStartTime(this.swigCPtr, this, j);
        }
    }

    public NLERefactoredComposerSegmentItem(long j, boolean z) {
        super(NLEEditorJniJNI.NLERefactoredComposerSegmentItem_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
