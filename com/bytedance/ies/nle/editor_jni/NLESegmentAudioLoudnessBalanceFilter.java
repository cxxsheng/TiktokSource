package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentAudioLoudnessBalanceFilter extends NLESegmentFilter {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLESegmentAudioLoudnessBalanceFilter() {
        this(NLEEditorJniJNI.new_NLESegmentAudioLoudnessBalanceFilter(), true);
    }

    public final double LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("AvgLoudness");
        }
        return NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_getAvgLoudness(this.swigCPtr, this);
    }

    public final double LJIILL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("PeakLoudness");
        }
        return NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_getPeakLoudness(this.swigCPtr, this);
    }

    public final double LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("TargetLoudness");
        }
        return NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_getTargetLoudness(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentAudioLoudnessBalanceFilter_clone = NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_clone(this.swigCPtr, this);
        if (jNLESegmentAudioLoudnessBalanceFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentAudioLoudnessBalanceFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentAudioLoudnessBalanceFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLESegmentAudioLoudnessBalanceFilter LJIILIIL(NLESegmentFilter nLESegmentFilter) {
        long jNLESegmentAudioLoudnessBalanceFilter_dynamicCast = NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_dynamicCast(NLENode.getCPtr(nLESegmentFilter), nLESegmentFilter);
        if (jNLESegmentAudioLoudnessBalanceFilter_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentAudioLoudnessBalanceFilter(jNLESegmentAudioLoudnessBalanceFilter_dynamicCast, true);
    }

    public final void LJIIZILJ(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("AvgLoudness", d);
        } else {
            NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_setAvgLoudness(this.swigCPtr, this, d);
        }
    }

    public final void LJIJ(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("PeakLoudness", d);
        } else {
            NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_setPeakLoudness(this.swigCPtr, this, d);
        }
    }

    public final void LJIJI(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("TargetLoudness", d);
        } else {
            NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_old_setTargetLoudness(this.swigCPtr, this, d);
        }
    }

    public NLESegmentAudioLoudnessBalanceFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentAudioLoudnessBalanceFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
