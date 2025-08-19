package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentFilter extends NLESegment {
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

    public NLESegmentFilter() {
        this(NLEEditorJniJNI.new_NLESegmentFilter(), true);
    }

    public final NLEResourceNode LIZJ() {
        long jNLESegmentFilter_getEffectSDKFilter = NLEEditorJniJNI.NLESegmentFilter_getEffectSDKFilter(this.swigCPtr, this);
        if (jNLESegmentFilter_getEffectSDKFilter == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentFilter_getEffectSDKFilter, true);
    }

    public final String LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("FilterName");
        }
        return NLEEditorJniJNI.NLESegmentFilter_old_getFilterName(this.swigCPtr, this);
    }

    public final float LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("FilterPosition");
        }
        return NLEEditorJniJNI.NLESegmentFilter_old_getFilterPosition(this.swigCPtr, this);
    }

    public final float LJFF() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Intensity");
        }
        return NLEEditorJniJNI.NLESegmentFilter_old_getIntensity(this.swigCPtr, this);
    }

    public final NLEResourceNode LJI() {
        long jNLESegmentFilter_getRightFilter = NLEEditorJniJNI.NLESegmentFilter_getRightFilter(this.swigCPtr, this);
        if (jNLESegmentFilter_getRightFilter == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentFilter_getRightFilter, true);
    }

    public final float LJII() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("RightIntensity");
        }
        return NLEEditorJniJNI.NLESegmentFilter_old_getRightIntensity(this.swigCPtr, this);
    }

    public final boolean LJIIIIZZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("UseFilterV3");
        }
        return NLEEditorJniJNI.NLESegmentFilter_old_getUseFilterV3(this.swigCPtr, this);
    }

    public final void LJIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("SaveInTemplate", true);
        } else {
            NLEEditorJniJNI.NLESegmentFilter_old_setSaveInTemplate(this.swigCPtr, this, true);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentFilter_clone = NLEEditorJniJNI.NLESegmentFilter_clone(this.swigCPtr, this);
        if (jNLESegmentFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentFilter(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public final NLEResourceNode getResource() {
        long jNLESegmentFilter_getResource = NLEEditorJniJNI.NLESegmentFilter_getResource(this.swigCPtr, this);
        if (jNLESegmentFilter_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentFilter_getResource, true);
    }

    public static long LIZIZ(NLESegmentFilter nLESegmentFilter) {
        return nLESegmentFilter.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJIIIZ(NLEResourceNode nLEResourceNode) {
        NLEEditorJniJNI.NLESegmentFilter_setEffectSDKFilter(this.swigCPtr, this, NLEResourceNode.LIZ(nLEResourceNode), nLEResourceNode);
    }

    public static NLESegmentFilter LIZ(NLENode nLENode) {
        long jNLESegmentFilter_dynamicCast = NLEEditorJniJNI.NLESegmentFilter_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentFilter_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentFilter(jNLESegmentFilter_dynamicCast, true);
    }

    public final void LJIIJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("FilterName", str);
        } else {
            NLEEditorJniJNI.NLESegmentFilter_old_setFilterName(this.swigCPtr, this, str);
        }
    }

    public final void LJIIJJI(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Intensity", f);
        } else {
            NLEEditorJniJNI.NLESegmentFilter_old_setIntensity(this.swigCPtr, this, f);
        }
    }

    public NLESegmentFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
