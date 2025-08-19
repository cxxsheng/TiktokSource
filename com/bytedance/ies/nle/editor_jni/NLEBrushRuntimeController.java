package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEBrushRuntimeController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZIZ();
    }

    public final int LIZ() {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_begin2DBrush(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_get2DBrushStrokeCount(this.swigCPtr, this);
    }

    public final boolean LJFF() {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_is2DBrushEmpty(this.swigCPtr, this);
    }

    public final int LJIILJJIL() {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_undo2DBrush(this.swigCPtr, this);
    }

    public final synchronized void LIZIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEBrushRuntimeController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZJ(String str) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_end2DBrush(this.swigCPtr, this, str);
    }

    public final int LJIIJJI(float f) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_set2DBrushCanvasAlpha(this.swigCPtr, this, f);
    }

    public final int LJIIL(int i) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_set2DBrushColor(this.swigCPtr, this, i);
    }

    public final int LJIILIIL(float f) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_set2DBrushSize(this.swigCPtr, this, f);
    }

    public final NLEBrushStickerState LJ(String str) {
        long jNLEBrushRuntimeController_getBrushStickerOutState = NLEMediaPublicJniJNI.NLEBrushRuntimeController_getBrushStickerOutState(this.swigCPtr, this, str, false);
        if (jNLEBrushRuntimeController_getBrushStickerOutState == 0) {
            return null;
        }
        return new NLEBrushStickerState(jNLEBrushRuntimeController_getBrushStickerOutState, true);
    }

    public NLEBrushRuntimeController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LJII(float f, float f2, NLEGestureType nLEGestureType) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_processTouchDownEvent(this.swigCPtr, this, f, f2, nLEGestureType.swigValue());
    }

    public final int LJIIIIZZ(float f, float f2, NLEGestureType nLEGestureType) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_processTouchUpEvent(this.swigCPtr, this, f, f2, nLEGestureType.swigValue());
    }

    public final int LJIIIZ(String str, String str2, NLEBrushSaveCallbackWrapper nLEBrushSaveCallbackWrapper) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_saveBrushStickerContext(this.swigCPtr, this, str, str2, NLEBrushSaveCallbackWrapper.getCPtr(nLEBrushSaveCallbackWrapper), nLEBrushSaveCallbackWrapper);
    }

    public final int LJIIJ(String str, String str2, NLEBrushSaveCallbackWrapper nLEBrushSaveCallbackWrapper) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_saveStickerBrushToPng(this.swigCPtr, this, str, str2, NLEBrushSaveCallbackWrapper.getCPtr(nLEBrushSaveCallbackWrapper), nLEBrushSaveCallbackWrapper);
    }

    public final int LJI(float f, float f2, float f3, float f4) {
        return NLEMediaPublicJniJNI.NLEBrushRuntimeController_processPanEvent(this.swigCPtr, this, f, f2, f3, f4, 1.0f);
    }
}
