package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEAudioHWEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEAudioHWEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEAudioHWEncodeSettings(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEAudioHWEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEAudioHWEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
