package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentChromaChannel extends NLESegment {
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

    public NLESegmentChromaChannel() {
        this(NLEEditorJniJNI.new_NLESegmentChromaChannel(), true);
    }

    public final long LIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyUInt("Color");
        }
        return NLEEditorJniJNI.NLESegmentChromaChannel_old_getColor(this.swigCPtr, this);
    }

    public final NLEResourceNode LIZIZ() {
        long jNLESegmentChromaChannel_getEffectSDKChroma = NLEEditorJniJNI.NLESegmentChromaChannel_getEffectSDKChroma(this.swigCPtr, this);
        if (jNLESegmentChromaChannel_getEffectSDKChroma == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentChromaChannel_getEffectSDKChroma, true);
    }

    public final float LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Intensity");
        }
        return NLEEditorJniJNI.NLESegmentChromaChannel_old_getIntensity(this.swigCPtr, this);
    }

    public final float LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Shadow");
        }
        return NLEEditorJniJNI.NLESegmentChromaChannel_old_getShadow(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentChromaChannel_clone = NLEEditorJniJNI.NLESegmentChromaChannel_clone(this.swigCPtr, this);
        if (jNLESegmentChromaChannel_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentChromaChannel_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentChromaChannel(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentChromaChannel_getResource = NLEEditorJniJNI.NLESegmentChromaChannel_getResource(this.swigCPtr, this);
        if (jNLESegmentChromaChannel_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentChromaChannel_getResource, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLESegmentChromaChannel(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentChromaChannel_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
