package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentHDRFilter extends NLESegmentFilter {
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

    public NLESegmentHDRFilter() {
        this(NLEEditorJniJNI.new_NLESegmentHDRFilter(), true);
    }

    public final int LJIILJJIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("AsfMode");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_getAsfMode(this.swigCPtr, this);
    }

    public final boolean LJIILL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Denoise");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_getDenoise(this.swigCPtr, this);
    }

    public final String LJIILLIIL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("FilePath");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_getFilePath(this.swigCPtr, this);
    }

    public final int LJIIZILJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("FrameType");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_getFrameType(this.swigCPtr, this);
    }

    public final int LJIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("HdrMode");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_getHdrMode(this.swigCPtr, this);
    }

    public final boolean LJIJI() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("AsfMode");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_hasAsfMode(this.swigCPtr, this);
    }

    public final boolean LJIJJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("HdrMode");
        }
        return NLEEditorJniJNI.NLESegmentHDRFilter_old_hasHdrMode(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentHDRFilter_clone = NLEEditorJniJNI.NLESegmentHDRFilter_clone(this.swigCPtr, this);
        if (jNLESegmentHDRFilter_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentHDRFilter_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegmentFilter, com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLESegmentHDRFilter(j);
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

    public static NLESegmentHDRFilter LJIILIIL(NLESegment nLESegment) {
        long jNLESegmentHDRFilter_dynamicCast = NLEEditorJniJNI.NLESegmentHDRFilter_dynamicCast(NLENode.getCPtr(nLESegment), nLESegment);
        if (jNLESegmentHDRFilter_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentHDRFilter(jNLESegmentHDRFilter_dynamicCast, true);
    }

    public final void LJIJJLI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("AsfMode", i);
        } else {
            NLEEditorJniJNI.NLESegmentHDRFilter_old_setAsfMode(this.swigCPtr, this, i);
        }
    }

    public final void LJIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Denoise", z);
        } else {
            NLEEditorJniJNI.NLESegmentHDRFilter_old_setDenoise(this.swigCPtr, this, z);
        }
    }

    public final void LJJ(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("FilePath", str);
        } else {
            NLEEditorJniJNI.NLESegmentHDRFilter_old_setFilePath(this.swigCPtr, this, str);
        }
    }

    public final void LJJI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("FrameType", i);
        } else {
            NLEEditorJniJNI.NLESegmentHDRFilter_old_setFrameType(this.swigCPtr, this, i);
        }
    }

    public final void LJJIFFI(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("HdrMode", i);
        } else {
            NLEEditorJniJNI.NLESegmentHDRFilter_old_setHdrMode(this.swigCPtr, this, i);
        }
    }

    public NLESegmentHDRFilter(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentHDRFilter_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }
}
