package com.bytedance.ies.nle.editor_jni;

import X.C1114470ezy;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEAlgorithmController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZLLL();
    }

    public final int LJ() {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_genRandomSolve(this.swigCPtr, this);
    }

    public final int LJFF() {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_genSmartCutting(this.swigCPtr, this);
    }

    public final ArrayList<NLEClipAlgorithmParam> LJI() {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_getAllVideoRangeData(this.swigCPtr, this);
    }

    public final void LJIIIIZZ() {
        NLEMediaPublicJniJNI.NLEAlgorithmController_reInitSmartAlgorithmIfPossible(this.swigCPtr, this);
    }

    public final synchronized void LIZLLL() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEAlgorithmController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final int LIZIZ(int i) {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_cancelGenVideoFrame(this.swigCPtr, this, i);
    }

    public final int LIZJ(String str) {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_checkScoresFile(this.swigCPtr, this, str);
    }

    public final int LJIIIZ(String str) {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_setInterimScoresToFile(this.swigCPtr, this, str);
    }

    public NLEAlgorithmController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public final int LIZ(int i, C1114470ezy c1114470ezy) {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_beginGenVideoFrames(this.swigCPtr, this, i, NLEAlgorithmCallbackWrapper.getCPtr(c1114470ezy), c1114470ezy);
    }

    public final int LJII(long j, long j2, NLEAlgorithmPath nLEAlgorithmPath) {
        return NLEMediaPublicJniJNI.NLEAlgorithmController_initSmartAlgorithm(this.swigCPtr, this, j, j2, NLEAlgorithmPath.LIZIZ(nLEAlgorithmPath), nLEAlgorithmPath);
    }
}
