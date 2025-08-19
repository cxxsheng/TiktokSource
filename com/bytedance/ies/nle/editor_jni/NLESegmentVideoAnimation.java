package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentVideoAnimation extends NLESegment {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final long getDuration() {
        return NLEEditorJniJNI.NLESegmentVideoAnimation_getDuration(this.swigCPtr, this);
    }

    public NLESegmentVideoAnimation() {
        this(NLEEditorJniJNI.new_NLESegmentVideoAnimation(), true);
    }

    public final String LIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("AnimJsonParam");
        }
        return NLEEditorJniJNI.NLESegmentVideoAnimation_old_getAnimJsonParam(this.swigCPtr, this);
    }

    public final NLEResourceNode LIZJ() {
        long jNLESegmentVideoAnimation_getEffectSDKVideoAnimation = NLEEditorJniJNI.NLESegmentVideoAnimation_getEffectSDKVideoAnimation(this.swigCPtr, this);
        if (jNLESegmentVideoAnimation_getEffectSDKVideoAnimation == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentVideoAnimation_getEffectSDKVideoAnimation, true);
    }

    public final boolean LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("AnimationDuration");
        }
        return NLEEditorJniJNI.NLESegmentVideoAnimation_old_hasAnimationDuration(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentVideoAnimation_clone = NLEEditorJniJNI.NLESegmentVideoAnimation_clone(this.swigCPtr, this);
        if (jNLESegmentVideoAnimation_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentVideoAnimation_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentVideoAnimation(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentVideoAnimation_getResource = NLEEditorJniJNI.NLESegmentVideoAnimation_getResource(this.swigCPtr, this);
        if (jNLESegmentVideoAnimation_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentVideoAnimation_getResource, true);
    }

    public static long LIZIZ(NLESegmentVideoAnimation nLESegmentVideoAnimation) {
        return nLESegmentVideoAnimation.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJI(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentVideoAnimation_setEffectSDKVideoAnimation(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public final void LJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("AnimJsonParam", str);
        } else {
            NLEEditorJniJNI.NLESegmentVideoAnimation_old_setAnimJsonParam(this.swigCPtr, this, str);
        }
    }

    public final void LJFF(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("AnimationDuration", j);
        } else {
            NLEEditorJniJNI.NLESegmentVideoAnimation_old_setAnimationDuration(this.swigCPtr, this, j);
        }
    }

    public NLESegmentVideoAnimation(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentVideoAnimation_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
