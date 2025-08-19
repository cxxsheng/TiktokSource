package com.bytedance.ies.nle.editor_jni;

import X.C1098530eaG;
import X.C1114710f0M;
import X.C430280GnH;
import java.util.ArrayList;
import kotlin.Pair;

/* loaded from: classes19.dex */
public class NLEMediaRuntimeController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZLLL();
    }

    public final int LIZIZ() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_cancelGetVideoFrames(this.swigCPtr, this);
    }

    public final void LIZJ() {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_clearAndroidImageHolder(this.swigCPtr, this);
    }

    public final Pair<Integer, Integer> LJIIJ() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getCanvasSize(this.swigCPtr, this);
    }

    public final Pair<Integer, Integer> LJIILL() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getInitSize__SWIG_0(this.swigCPtr, this);
    }

    public final float LJIJI() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getPlayFps(this.swigCPtr, this);
    }

    public final String LJIJJ() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getPreviewFrameRateStat(this.swigCPtr, this);
    }

    public final String LJIJJLI() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getUniqueKey(this.swigCPtr, this);
    }

    public final int LJIL() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getVEColorSpace(this.swigCPtr, this);
    }

    public final Pair<Integer, Integer> LJJ() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getVideoResolution(this.swigCPtr, this);
    }

    public final boolean LJJI() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_isUseFilterProcess(this.swigCPtr, this);
    }

    public final void LJJII() {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_resetFirstFrame(this.swigCPtr, this);
    }

    public final int LJJJJLI() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_unlockSeekVideoClip(this.swigCPtr, this);
    }

    public final int LJJIJL() {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setForceAlgorithmEnableCount(this.swigCPtr, this, 2, false);
    }

    public final synchronized void LIZLLL() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEMediaRuntimeController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LJ(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_enableEffectAlgoResultCache(this.swigCPtr, this, z);
    }

    public final int LJI(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_enableSuperResolution(this.swigCPtr, this, z);
    }

    public final int LJII(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_enableWatermarkMetadata(this.swigCPtr, this, z);
    }

    public final int LJIIIIZZ(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_endSeekStuckMetric(this.swigCPtr, this, str);
    }

    public final int LJIIL(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getEffectHandle__SWIG_1(this.swigCPtr, this, z);
    }

    public final String LJIJ(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getMetadata(this.swigCPtr, this, str);
    }

    public final int LJJIFFI(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_lockSeekVideoClip(this.swigCPtr, this, str);
    }

    public final void LJJIIJZLJL(int i) {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_setBackgroundColor(this.swigCPtr, this, i);
    }

    public final int LJJIIZ(boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setBlockPipelineFlag(this.swigCPtr, this, z);
    }

    public final int LJJIJLIJ(float f) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setHeightWidthRatio(this.swigCPtr, this, f);
    }

    public final int LJJIZ(long j) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPassEffectAlgorithmInterval(this.swigCPtr, this, j);
    }

    public final int LJJJIL(Object obj) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPreviewSurfaceImage(this.swigCPtr, this, obj, true);
    }

    public final int LJJJJ(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPreviewSurfaceTexDesc__SWIG_1(this.swigCPtr, this, str);
    }

    public final int LJJJJIZL(int i) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setRenderCacheLevel(this.swigCPtr, this, i);
    }

    public final int LJJJJL(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_startSeekStuckMetric(this.swigCPtr, this, str);
    }

    public final String LJIIZILJ(String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getKeyFrameParam(this.swigCPtr, this, str, 0L);
    }

    public final int LJJIIZI(long j) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setCanvasMinDuration(this.swigCPtr, this, j, true);
    }

    public final void LJJIJIL(C1114710f0M c1114710f0M) {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_setEncoderListener(this.swigCPtr, this, NLEEncodeListenerWrapper.getCPtr(c1114710f0M), c1114710f0M);
    }

    public final NLEError LJJJ(NLEPlayerPreviewMode nLEPlayerPreviewMode) {
        return NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPreviewFillMode(this.swigCPtr, this, nLEPlayerPreviewMode.swigValue()));
    }

    public final int LJJJJJL(C430280GnH c430280GnH) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setSeekStuckInfoCallback(this.swigCPtr, this, NLESeekStuckInfoCallbackWrapper.getCPtr(c430280GnH), c430280GnH);
    }

    public NLEMediaRuntimeController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LIZ(String str, String str2) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_addMetadata(this.swigCPtr, this, str, str2);
    }

    public final int LJFF(int i, boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_enableRenderNodeCache(this.swigCPtr, this, z, i);
    }

    public final int LJIIIZ(String str, boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_exportResource__SWIG_1(this.swigCPtr, this, str, z);
    }

    public final String LJIILIIL(String str, String str2) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getFileInfo(this.swigCPtr, this, str, str2);
    }

    public final Pair<Integer, Integer> LJIILLIIL(int i, int i2) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getInitSize__SWIG_1(this.swigCPtr, this, i, i2);
    }

    public final void LJJIJ(int i, int i2) {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_setCanvasSize(this.swigCPtr, this, i, i2);
    }

    public final int LJJIL(long j, long j2) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setMaxWidthAndHeight(this.swigCPtr, this, j, j2);
    }

    public final int LJIIJJI(long j, Object obj) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getDisplayImage(this.swigCPtr, this, obj, j, "");
    }

    public final int LJJJJLL(String str, NLESegmentBrushSticker nLESegmentBrushSticker) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_updateSticker(this.swigCPtr, this, str, NLESegmentSticker.LIZJ(nLESegmentBrushSticker), nLESegmentBrushSticker);
    }

    public final int LJJJI(double d, double d2, double d3) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPreviewMagnifierTransform(this.swigCPtr, this, d, d2, d3);
    }

    public final int LJJJJI(double d, double d2, double d3) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setPreviewTransform(this.swigCPtr, this, d, d2, d3);
    }

    public final int LJJJJJ(String str, String str2, boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_setRenderCacheText__SWIG_1(this.swigCPtr, this, str, str2, z);
    }

    public final int LJJIIJ(int i, int i2, String str) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_sendEffectMsg__SWIG_0(this.swigCPtr, this, 41, i, i2, str);
    }

    public final void LJJIJIIJI(int i, int i2, int i3, int i4) {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_setDisplayPos(this.swigCPtr, this, i, i2, i3, i4);
    }

    public final void LJJIJIIJIL(float f, float f2, float f3, int i, int i2) {
        NLEMediaPublicJniJNI.NLEMediaRuntimeController_setDisplayState(this.swigCPtr, this, f, f2, f3, i, i2);
    }

    public final int LJJIII(int i, int i2, int i3, String str, boolean z) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_sendEffectMsg__SWIG_1(this.swigCPtr, this, i, z, i2, i3, str);
    }

    public final int LJIILJJIL(ArrayList arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, boolean z, C1098530eaG c1098530eaG) {
        return NLEMediaPublicJniJNI.NLEMediaRuntimeController_getImages__SWIG_1(this.swigCPtr, this, arrayList, i, i2, nle_get_frame_flags.swigValue(), z, NLEListenerGetImageWrapper.getCPtr(c1098530eaG), c1098530eaG);
    }
}
