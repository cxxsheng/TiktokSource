package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMediaSettingsController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZ();
    }

    public final void LIZJ() {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_enableHighSpeedForSingle(this.swigCPtr, this, true);
    }

    public final void LIZLLL() {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_enableImageEditor(this.swigCPtr, this, true);
    }

    public final void LJ() {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_enableSimpleProcessor(this.swigCPtr, this, false);
    }

    public final int LJII() {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_setDestroyVersion(this.swigCPtr, this, true);
    }

    public final void LJIIIIZZ() {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setDldEnabled(this.swigCPtr, this, true);
    }

    public final void LJIILIIL() {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setForceDetectForFirstFrameByClip(this.swigCPtr, this, true);
    }

    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEMediaSettingsController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZIZ(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_enableEffectSegment(this.swigCPtr, this, z);
    }

    public final int LJFF(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_enableVeEffectFusion(this.swigCPtr, this, z);
    }

    public final void LJI(boolean z) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setAutoPrepare(this.swigCPtr, this, z);
    }

    public final void LJIIIZ(int i) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setDldThrVal(this.swigCPtr, this, i);
    }

    public final void LJIIJ(boolean z) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setDleEnabled(this.swigCPtr, this, z);
    }

    public final void LJIIJJI(boolean z) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setDleEnabledPreview(this.swigCPtr, this, z);
    }

    public final void LJIILL(boolean z) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setLoopPlay(this.swigCPtr, this, z);
    }

    public final void LJIILLIIL(int i) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setPageMode(this.swigCPtr, this, i);
    }

    public final int LJIIZILJ(int i) {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_setPreviewFps__SWIG_0(this.swigCPtr, this, i, true);
    }

    public final int LJIJ(int i) {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_setPreviewFps__SWIG_1(this.swigCPtr, this, i);
    }

    public NLEMediaSettingsController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LJIIL(int i, long j) {
        return NLEMediaPublicJniJNI.NLEMediaSettingsController_setDropFrameParam(this.swigCPtr, this, true, j, i);
    }

    public final void LJIILJJIL(int i, int i2, NLEResFillMode nLEResFillMode, NLEResizeAlgorithm nLEResizeAlgorithm) {
        NLEMediaPublicJniJNI.NLEMediaSettingsController_setImageResizeInfo(this.swigCPtr, this, i, i2, nLEResFillMode.swigValue(), nLEResizeAlgorithm.swigValue());
    }
}
