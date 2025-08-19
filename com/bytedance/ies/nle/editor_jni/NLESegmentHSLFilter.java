package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentHSLFilter extends NLESegmentFilter {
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

    public NLESegmentHSLFilter() {
        this(NLEEditorJniJNI.new_NLESegmentHSLFilter(), true);
    }

    public final double LJIILL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("Hue");
        }
        return NLEEditorJniJNI.NLESegmentHSLFilter_old_getHue(this.swigCPtr, this);
    }

    public final double LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("Lightness");
        }
        return NLEEditorJniJNI.NLESegmentHSLFilter_old_getLightness(this.swigCPtr, this);
    }

    public final double LJIIZILJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("Saturation");
        }
        return NLEEditorJniJNI.NLESegmentHSLFilter_old_getSaturation(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentHSLFilter_clone = NLEEditorJniJNI.NLESegmentHSLFilter_clone(this.swigCPtr, this);
        if (jNLESegmentHSLFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentHSLFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentHSLFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final NLEHSLColorType LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEHSLColorType.swigToEnum(getEnumProperty("ColorType"));
        }
        return NLEHSLColorType.swigToEnum(NLEEditorJniJNI.NLESegmentHSLFilter_old_getColorType(this.swigCPtr, this));
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public static NLESegmentHSLFilter LJIILIIL(NLESegment nLESegment) {
        long jNLESegmentHSLFilter_dynamicCast = NLEEditorJniJNI.NLESegmentHSLFilter_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentHSLFilter_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentHSLFilter(jNLESegmentHSLFilter_dynamicCast, true);
    }

    public NLESegmentHSLFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentHSLFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
