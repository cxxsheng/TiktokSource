package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMVInfoController {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZ();
    }

    public final long LIZIZ() {
        return NLEMediaPublicJniJNI.NLEMVInfoController_getMVDuration(this.swigCPtr, this);
    }

    public final NLEMVInfoBean LIZJ() {
        return new NLEMVInfoBean(NLEMediaPublicJniJNI.NLEMVInfoController_getMVInfo(this.swigCPtr, this), true);
    }

    public final NLEMVAudioInfo LIZLLL() {
        return new NLEMVAudioInfo(NLEMediaPublicJniJNI.NLEMVInfoController_getMVOriginalBackgroundAudio(this.swigCPtr, this), true);
    }

    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEMVInfoController(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NLEMVInfoController(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
