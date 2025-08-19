package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentTransition extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final long getDuration() {
        return NLEEditorJniJNI.NLESegmentTransition_getDuration(this.swigCPtr, this);
    }

    public NLESegmentTransition() {
        this(NLEEditorJniJNI.new_NLESegmentTransition(), true);
    }

    public final NLEResourceNode LIZIZ() {
        long jNLESegmentTransition_getEffectSDKTransition = NLEEditorJniJNI.NLESegmentTransition_getEffectSDKTransition(this.swigCPtr, this);
        if (jNLESegmentTransition_getEffectSDKTransition == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentTransition_getEffectSDKTransition, true);
    }

    public final boolean LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Overlap");
        }
        return NLEEditorJniJNI.NLESegmentTransition_old_getOverlap(this.swigCPtr, this);
    }

    public final long LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TransitionDuration");
        }
        return NLEEditorJniJNI.NLESegmentTransition_old_getTransitionDuration(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentTransition_clone = NLEEditorJniJNI.NLESegmentTransition_clone(this.swigCPtr, this);
        if (jNLESegmentTransition_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentTransition_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentTransition(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentTransition_getResource = NLEEditorJniJNI.NLESegmentTransition_getResource(this.swigCPtr, this);
        if (jNLESegmentTransition_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentTransition_getResource, true);
    }

    public static long LIZ(NLESegmentTransition nLESegmentTransition) {
        if (nLESegmentTransition == null) {
            return 0L;
        }
        return nLESegmentTransition.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentTransition_setEffectSDKTransition(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJFF(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Overlap", z);
        } else {
            NLEEditorJniJNI.NLESegmentTransition_old_setOverlap(this.swigCPtr, this, z);
        }
    }

    public final void LJI(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("TransitionDuration", j);
        } else {
            NLEEditorJniJNI.NLESegmentTransition_old_setTransitionDuration(this.swigCPtr, this, j);
        }
    }

    public NLESegmentTransition(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentTransition_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
