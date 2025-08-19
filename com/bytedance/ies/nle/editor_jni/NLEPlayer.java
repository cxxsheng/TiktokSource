package com.bytedance.ies.nle.editor_jni;

import X.C1098540eaH;
import X.C1099150ebG;

/* loaded from: classes19.dex */
public class NLEPlayer {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZJ();
    }

    public final String LJ() {
        return NLEMediaPublicJniJNI.NLEPlayer_dumpVEModel(this.swigCPtr, this);
    }

    public final String LJFF() {
        return NLEMediaPublicJniJNI.NLEPlayer_dumpVESequence(this.swigCPtr, this);
    }

    public final long LJI() {
        return NLEMediaPublicJniJNI.NLEPlayer_getCurrentPosition(this.swigCPtr, this);
    }

    public final long LJII() {
        return NLEMediaPublicJniJNI.NLEPlayer_getDuration(this.swigCPtr, this);
    }

    public final int LJIIIIZZ() {
        return NLEMediaPublicJniJNI.NLEPlayer_pause(this.swigCPtr, this);
    }

    public final int LJIIIZ() {
        return NLEMediaPublicJniJNI.NLEPlayer_play(this.swigCPtr, this);
    }

    public final int LJIIJ() {
        return NLEMediaPublicJniJNI.NLEPlayer_prepare(this.swigCPtr, this);
    }

    public final int LJIILIIL() {
        return NLEMediaPublicJniJNI.NLEPlayer_releaseEngine__SWIG_1(this.swigCPtr, this);
    }

    public final void LJIILJJIL() {
        NLEMediaPublicJniJNI.NLEPlayer_releasePreviewMagnifierSurface(this.swigCPtr, this);
    }

    public final int LJIILL() {
        return NLEMediaPublicJniJNI.NLEPlayer_releaseResource(this.swigCPtr, this);
    }

    public final int LJJIII() {
        return NLEMediaPublicJniJNI.NLEPlayer_stop(this.swigCPtr, this);
    }

    public final NLEPlayerState LJJII() {
        return NLEPlayerState.swigToEnum(NLEMediaPublicJniJNI.NLEPlayer_state(this.swigCPtr, this));
    }

    public final synchronized void LIZJ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEPlayer(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZLLL() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                return NLEMediaPublicJniJNI.NLEPlayer_destroy(j, this);
            }
            return 0;
        }
    }

    public final int LJIIJJI(long j) {
        return NLEMediaPublicJniJNI.NLEPlayer_refreshCurrentFrame(this.swigCPtr, this, j);
    }

    public final void LJIIL(int i) {
        NLEMediaPublicJniJNI.NLEPlayer_releaseAndroidSurface(this.swigCPtr, this, i);
    }

    public final void LIZ(C1099150ebG c1099150ebG) {
        NLEMediaPublicJniJNI.NLEPlayer_addMessageListener(this.swigCPtr, this, NLEMediaMessageListener.getCPtr(c1099150ebG), c1099150ebG);
    }

    public final void LIZIZ(INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener) {
        NLEMediaPublicJniJNI.NLEPlayer_addNLEResourceDownloadStatusListener(this.swigCPtr, this, INLEResourceDownloadStatusListener.getCPtr(iNLEResourceDownloadStatusListener), iNLEResourceDownloadStatusListener);
    }

    public final void LJIJJ(NLEVEEditorMode nLEVEEditorMode) {
        NLEMediaPublicJniJNI.NLEPlayer_setEditorMode(this.swigCPtr, this, nLEVEEditorMode.swigValue());
    }

    public final void LJJ(Object obj) {
        NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEPlayer_setPreviewMagnifierSurface(this.swigCPtr, this, obj));
    }

    public NLEPlayer(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LJIJJLI(long j, long j2) {
        return NLEMediaPublicJniJNI.NLEPlayer_setPlayRange__SWIG_1(this.swigCPtr, this, j, j2);
    }

    public final int LJIILLIIL(long j, NLESeekFlag nLESeekFlag) {
        return NLEMediaPublicJniJNI.NLEPlayer_seekTime(this.swigCPtr, this, j, nLESeekFlag.swigValue());
    }

    public final void LJIJI(int i, Object obj) {
        NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEPlayer_setAndroidSurface(this.swigCPtr, this, obj, i));
    }

    public final void LJJI(int i, int i2) {
        NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEPlayer_setPreviewMagnifierSurfaceSize(this.swigCPtr, this, i, i2));
    }

    public final void LJJIFFI(int i, int i2) {
        NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEPlayer_setPreviewSurfaceSize(this.swigCPtr, this, i, i2));
    }

    public final int LJIIZILJ(long j, int i, C1098540eaH c1098540eaH) {
        return NLEMediaPublicJniJNI.NLEPlayer_seekWithFrame__SWIG_1(this.swigCPtr, this, j, i, NLEListenerGetImageWrapper.getCPtr(c1098540eaH), c1098540eaH);
    }

    public final int LJIL(long j, long j2, NLESetRangeMode nLESetRangeMode) {
        return NLEMediaPublicJniJNI.NLEPlayer_setPlayRange__SWIG_0(this.swigCPtr, this, j, j2, nLESetRangeMode.swigValue());
    }

    public final int LJIJ(long j, NLESeekFlag nLESeekFlag, float f, float f2) {
        return NLEMediaPublicJniJNI.NLEPlayer_seekWithSpeed(this.swigCPtr, this, j, nLESeekFlag.swigValue(), f, f2);
    }
}
