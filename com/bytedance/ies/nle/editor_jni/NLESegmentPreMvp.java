package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLESegmentPreMvp extends NLESegment {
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

    public NLESegmentPreMvp() {
        this(NLEEditorJniJNI.new_NLESegmentPreMvp(), true);
    }

    public final double LIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("PosXInCanvas");
        }
        return NLEEditorJniJNI.NLESegmentPreMvp_old_getPosXInCanvas(this.swigCPtr, this);
    }

    public final double LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("PosYInCanvas");
        }
        return NLEEditorJniJNI.NLESegmentPreMvp_old_getPosYInCanvas(this.swigCPtr, this);
    }

    public final double LIZJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("Rotation");
        }
        return NLEEditorJniJNI.NLESegmentPreMvp_old_getRotation(this.swigCPtr, this);
    }

    public final double LIZLLL() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("Scale");
        }
        return NLEEditorJniJNI.NLESegmentPreMvp_old_getScale(this.swigCPtr, this);
    }

    public final double LJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("WidthHeightRatio");
        }
        return NLEEditorJniJNI.NLESegmentPreMvp_old_getWidthHeightRatio(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLESegmentPreMvp_clone = NLEEditorJniJNI.NLESegmentPreMvp_clone(this.swigCPtr, this);
        if (jNLESegmentPreMvp_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentPreMvp_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLESegmentPreMvp(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJFF(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("PosXInCanvas", d);
        } else {
            NLEEditorJniJNI.NLESegmentPreMvp_old_setPosXInCanvas(this.swigCPtr, this, d);
        }
    }

    public final void LJI(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("PosYInCanvas", d);
        } else {
            NLEEditorJniJNI.NLESegmentPreMvp_old_setPosYInCanvas(this.swigCPtr, this, d);
        }
    }

    public final void LJII(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("Rotation", d);
        } else {
            NLEEditorJniJNI.NLESegmentPreMvp_old_setRotation(this.swigCPtr, this, d);
        }
    }

    public final void LJIIIIZZ(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("Scale", d);
        } else {
            NLEEditorJniJNI.NLESegmentPreMvp_old_setScale(this.swigCPtr, this, d);
        }
    }

    public final void LJIIIZ(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("WidthHeightRatio", d);
        } else {
            NLEEditorJniJNI.NLESegmentPreMvp_old_setWidthHeightRatio(this.swigCPtr, this, d);
        }
    }

    public NLESegmentPreMvp(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentPreMvp_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
