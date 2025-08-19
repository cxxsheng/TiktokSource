package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentMask extends NLESegment {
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

    public NLESegmentMask() {
        this(NLEEditorJniJNI.new_NLESegmentMask(), true);
    }

    public final float LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("CenterX");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getCenterX(this.swigCPtr, this);
    }

    public final float LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("CenterY");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getCenterY(this.swigCPtr, this);
    }

    public final NLEResourceNode LIZLLL() {
        long jNLESegmentMask_getEffectSDKMask = NLEEditorJniJNI.NLESegmentMask_getEffectSDKMask(this.swigCPtr, this);
        if (jNLESegmentMask_getEffectSDKMask == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentMask_getEffectSDKMask, true);
    }

    public final float LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Feather");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getFeather(this.swigCPtr, this);
    }

    public final float LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Height");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getHeight(this.swigCPtr, this);
    }

    public final float LJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Rotation");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getRotation(this.swigCPtr, this);
    }

    public final float LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("RoundCorner");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getRoundCorner(this.swigCPtr, this);
    }

    public final float LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Width");
        }
        return NLEEditorJniJNI.NLESegmentMask_old_getWidth(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentMask_clone = NLEEditorJniJNI.NLESegmentMask_clone(this.swigCPtr, this);
        if (jNLESegmentMask_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentMask_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentMask(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentMask_getResource = NLEEditorJniJNI.NLESegmentMask_getResource(this.swigCPtr, this);
        if (jNLESegmentMask_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentMask_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final String LJIIIZ(NLETrackSlot nLETrackSlot) {
        return NLEEditorJniJNI.NLESegmentMask_toEffectJson(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public static NLESegmentMask LIZ(NLENode nLENode) {
        long jNLESegmentMask_dynamicCast = NLEEditorJniJNI.NLESegmentMask_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentMask_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentMask(jNLESegmentMask_dynamicCast, true);
    }

    public NLESegmentMask(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentMask_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
