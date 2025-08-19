package com.bytedance.ies.nle.editor_jni;

import X.C1114610f0C;
import X.C1114660f0H;
import X.C1114670f0I;
import java.util.HashMap;

/* loaded from: classes19.dex */
public class NLEStickerController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZLLL();
    }

    public final int LJJIFFI() {
        return NLEMediaPublicJniJNI.NLEStickerController_stopStickerAnimationPreview(this.swigCPtr, this);
    }

    public final synchronized void LIZLLL() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEStickerController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_beginInfoStickerPin(this.swigCPtr, this, str);
    }

    public final int LIZIZ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_cancelInfoStickerPin(this.swigCPtr, this, str);
    }

    public final int LIZJ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_cleanInfoStickerBuffer(this.swigCPtr, this, str);
    }

    public final boolean LJFF(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_forceCommitStickerParam(this.swigCPtr, this, str);
    }

    public final byte[] LJIIIIZZ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerPinData(this.swigCPtr, this, str);
    }

    public final float LJIIIZ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerRotate(this.swigCPtr, this, str);
    }

    public final float LJIIJ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerScale(this.swigCPtr, this, str);
    }

    public final String LJIIJJI(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerTemplateParams(this.swigCPtr, this, str);
    }

    public final boolean LJIIL(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerVisible(this.swigCPtr, this, str);
    }

    public final HashMap<String, String> LJIILJJIL(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getNewTextTemplateLayoutParams(this.swigCPtr, this, str);
    }

    public final boolean LJIILLIIL(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_getStickerIsDynamic(this.swigCPtr, this, str);
    }

    public final boolean LJIIZILJ(String str) {
        return NLEMediaPublicJniJNI.NLEStickerController_isInfoStickerAnimatable(this.swigCPtr, this, str);
    }

    public final int LJIJI(int i) {
        return NLEMediaPublicJniJNI.NLEStickerController_setInfoStickerRestoreMode(this.swigCPtr, this, i);
    }

    public final NLEPosition LJIILL(String str) {
        return new NLEPosition(NLEMediaPublicJniJNI.NLEStickerController_getSrtInfoStickerInitPosition(this.swigCPtr, this, str), true);
    }

    public final void LJIJ(C1114670f0I c1114670f0I) {
        NLEMediaPublicJniJNI.NLEStickerController_setInfoStickerBufferCallback(this.swigCPtr, this, NLEInfoStickerBufferCallbackWrapper.getCPtr(c1114670f0I), c1114670f0I);
    }

    public NLEStickerController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LJ(String str, boolean z) {
        return NLEMediaPublicJniJNI.NLEStickerController_enableStickerAnimationPreview(this.swigCPtr, this, str, z);
    }

    public final int LJIJJLI(String str, boolean z) {
        return NLEMediaPublicJniJNI.NLEStickerController_setSrtManipulateState(this.swigCPtr, this, str, z);
    }

    public final NLERectF LJI(String str, boolean z) {
        return new NLERectF(NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerBoundingBox(this.swigCPtr, this, str, z), true);
    }

    public final int LJJ(int i, long j) {
        return NLEMediaPublicJniJNI.NLEStickerController_startStickerAnimationPreview(this.swigCPtr, this, j, i);
    }

    public final NLEError LJIILIIL(String str, long j, C1114610f0C c1114610f0C) {
        return NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEStickerController_getNewTextTemplateBoundingBoxWithCallback(this.swigCPtr, this, str, j, NLEInfoStickerGetBoundingBoxCallbackWrapper.getCPtr(c1114610f0C), c1114610f0C));
    }

    public final NLEError LJII(String str, boolean z, long j, C1114660f0H c1114660f0H) {
        return NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEStickerController_getInfoStickerBoundingBoxWithCallback(this.swigCPtr, this, str, z, j, NLEInfoStickerGetBoundingBoxCallbackWrapper.getCPtr(c1114660f0H), c1114660f0H));
    }

    public final int LJIL(String str, float f, float f2, float f3, float f4) {
        return NLEMediaPublicJniJNI.NLEStickerController_setTextTemplateTransform(this.swigCPtr, this, str, f, f2, f3, f4);
    }

    public final int LJIJJ(String str, float f, float f2, float f3, float f4, float f5) {
        return NLEMediaPublicJniJNI.NLEStickerController_setInfoStickerTransform(this.swigCPtr, this, str, f, f2, f3, f4, f5);
    }

    public final int LJJI(String str, float f, float f2, float f3, float f4, float f5) {
        return NLEMediaPublicJniJNI.NLEStickerController_stickerIsPixelTransparent__SWIG_0(this.swigCPtr, this, str, f, f2, f3, f4, f5);
    }
}
