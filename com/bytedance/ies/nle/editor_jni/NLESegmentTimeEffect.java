package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentTimeEffect extends NLESegment {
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
    public final NLEResType getType() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLESegmentTimeEffect_getType(this.swigCPtr, this));
    }

    public NLESegmentTimeEffect() {
        this(NLEEditorJniJNI.new_NLESegmentTimeEffect(), true);
    }

    public final long LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("TimeEffectType");
        }
        return NLEEditorJniJNI.NLESegmentTimeEffect_old_getTimeEffectType(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentTimeEffect_clone = NLEEditorJniJNI.NLESegmentTimeEffect_clone(this.swigCPtr, this);
        if (jNLESegmentTimeEffect_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentTimeEffect_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentTimeEffect(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZIZ(NLESegmentTimeEffect nLESegmentTimeEffect) {
        return nLESegmentTimeEffect.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLESegmentTimeEffect LIZ(NLESegment nLESegment) {
        long jNLESegmentTimeEffect_dynamicCast = NLEEditorJniJNI.NLESegmentTimeEffect_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentTimeEffect_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentTimeEffect(jNLESegmentTimeEffect_dynamicCast, true);
    }

    public final void LIZLLL(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyUInt("TimeEffectType", j);
        } else {
            NLEEditorJniJNI.NLESegmentTimeEffect_old_setTimeEffectType(this.swigCPtr, this, j);
        }
    }

    public NLESegmentTimeEffect(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentTimeEffect_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
