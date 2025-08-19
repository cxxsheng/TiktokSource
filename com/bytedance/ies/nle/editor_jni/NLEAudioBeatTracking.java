package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEAudioBeatTracking {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEAudioBeatTracking() {
        this(NLEMediaPublicJniJNI.new_NLEAudioBeatTracking(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NLEAudioBeatTracking(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEAudioBeatTracking(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
