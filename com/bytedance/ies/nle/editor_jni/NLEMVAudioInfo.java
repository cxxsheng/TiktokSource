package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMVAudioInfo {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final String LIZ() {
        return NLEMediaJniJNI.NLEMVAudioInfo_path_get(this.swigCPtr, this);
    }

    public final long LIZIZ() {
        return NLEMediaJniJNI.NLEMVAudioInfo_trimIn_get(this.swigCPtr, this);
    }

    public final long LIZJ() {
        return NLEMediaJniJNI.NLEMVAudioInfo_trimOut_get(this.swigCPtr, this);
    }

    public NLEMVAudioInfo() {
        this(NLEMediaJniJNI.new_NLEMVAudioInfo(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEMVAudioInfo(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEMVAudioInfo(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
