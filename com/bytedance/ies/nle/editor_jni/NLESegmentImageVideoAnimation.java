package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentImageVideoAnimation extends NLESegmentVideoAnimation {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentImageVideoAnimation() {
        this(NLEEditorJniJNI.new_NLESegmentImageVideoAnimation(), true);
    }

    public final float LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("BeginScale");
        }
        return NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_getBeginScale(this.swigCPtr, this);
    }

    public final float LJIIIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("EndScale");
        }
        return NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_getEndScale(this.swigCPtr, this);
    }

    public final boolean LJIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BeginScale");
        }
        return NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_hasBeginScale(this.swigCPtr, this);
    }

    public final boolean LJIIJJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("EndScale");
        }
        return NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_hasEndScale(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentImageVideoAnimation_clone = NLEEditorJniJNI.NLESegmentImageVideoAnimation_clone(this.swigCPtr, this);
        if (jNLESegmentImageVideoAnimation_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentImageVideoAnimation_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentImageVideoAnimation(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLESegmentImageVideoAnimation LJII(NLESegmentVideoAnimation nLESegmentVideoAnimation) {
        long jNLESegmentImageVideoAnimation_dynamicCast = NLEEditorJniJNI.NLESegmentImageVideoAnimation_dynamicCast(NLENode.getCPtr(nLESegmentVideoAnimation), nLESegmentVideoAnimation);
        if (jNLESegmentImageVideoAnimation_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentImageVideoAnimation(jNLESegmentImageVideoAnimation_dynamicCast, true);
    }

    public final void LJIIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("BeginScale", f);
        } else {
            NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_setBeginScale(this.swigCPtr, this, f);
        }
    }

    public final void LJIILIIL(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("EndScale", f);
        } else {
            NLEEditorJniJNI.NLESegmentImageVideoAnimation_old_setEndScale(this.swigCPtr, this, f);
        }
    }

    public NLESegmentImageVideoAnimation(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentImageVideoAnimation_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
