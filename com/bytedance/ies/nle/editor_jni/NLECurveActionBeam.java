package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes19.dex */
public class NLECurveActionBeam extends NLENode {
    public transient boolean LIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public NLECurveActionBeam() {
        this(NLEEditorJniJNI.new_NLECurveActionBeam(), true);
    }

    public final void LIZIZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("CycleTime", 0L);
        } else {
            NLEEditorJniJNI.NLECurveActionBeam_old_setCycleTime(this.swigCPtr, this, 0L);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public final NLENode mo416clone() {
        long jNLECurveActionBeam_clone = NLEEditorJniJNI.NLECurveActionBeam_clone(this.swigCPtr, this);
        if (jNLECurveActionBeam_clone == 0) {
            return null;
        }
        return new NLENode(jNLECurveActionBeam_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEEditorJniJNI.delete_NLECurveActionBeam(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long LIZ(NLECurveActionBeam nLECurveActionBeam) {
        if (nLECurveActionBeam == null) {
            return 0L;
        }
        return nLECurveActionBeam.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLENode
    public final void swigSetCMemOwn(boolean z) {
        this.LIZ = z;
        super.swigSetCMemOwn(z);
    }

    public NLECurveActionBeam(long j, boolean z) {
        super(NLEEditorJniJNI.NLECurveActionBeam_SWIGSmartPtrUpcast(j), true);
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
