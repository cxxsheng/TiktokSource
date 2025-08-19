package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEAudioSWEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEAudioSWEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEAudioSWEncodeSettings(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEAudioSWEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEAudioSWEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
