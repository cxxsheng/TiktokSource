package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes11.dex */
public class NLEAudioCompileEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZJ() {
        NLEMediaJniJNI.NLEAudioCompileEncodeSettings_channelCount_set(this.swigCPtr, this, 2);
    }

    public final void LIZLLL() {
        NLEMediaJniJNI.NLEAudioCompileEncodeSettings_sampleRate_set(this.swigCPtr, this, 16000);
    }

    public NLEAudioCompileEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEAudioCompileEncodeSettings(), true);
    }

    public final void LIZIZ() {
        NLEMediaJniJNI.NLEAudioCompileEncodeSettings_audioBps_set(this.swigCPtr, this, 128000);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEAudioCompileEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings) {
        return nLEAudioCompileEncodeSettings.swigCPtr;
    }

    public NLEAudioCompileEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
