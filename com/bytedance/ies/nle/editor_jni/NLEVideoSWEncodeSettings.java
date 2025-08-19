package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEVideoSWEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZJ() {
        return NLEMediaJniJNI.NLEVideoSWEncodeSettings_mBps_get(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaJniJNI.NLEVideoSWEncodeSettings_mCrf_get(this.swigCPtr, this);
    }

    public final int LJ() {
        return NLEMediaJniJNI.NLEVideoSWEncodeSettings_mGop_get(this.swigCPtr, this);
    }

    public NLEVideoSWEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEVideoSWEncodeSettings(), true);
    }

    public final NLE_ENCODE_BITRATE_MODE LIZIZ() {
        return NLE_ENCODE_BITRATE_MODE.swigToEnum(NLEMediaJniJNI.NLEVideoSWEncodeSettings_mBitrateMode_get(this.swigCPtr, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVideoSWEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings) {
        return nLEVideoSWEncodeSettings.swigCPtr;
    }

    public final void LJI(int i) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mBps_set(this.swigCPtr, this, i);
    }

    public final void LJII(int i) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mCrf_set(this.swigCPtr, this, i);
    }

    public final void LJIIIIZZ(int i) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mGop_set(this.swigCPtr, this, i);
    }

    public final void LJIIJJI(double d) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mQPOffset_set(this.swigCPtr, this, d);
    }

    public final void LJFF(NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mBitrateMode_set(this.swigCPtr, this, nle_encode_bitrate_mode.swigValue());
    }

    public final void LJIIIZ(NLE_ENCODE_PRESET nle_encode_preset) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mPreset_set(this.swigCPtr, this, nle_encode_preset.swigValue());
    }

    public final void LJIIJ(NLE_ENCODE_PROFILE nle_encode_profile) {
        NLEMediaJniJNI.NLEVideoSWEncodeSettings_mProfile_set(this.swigCPtr, this, nle_encode_profile.swigValue());
    }

    public NLEVideoSWEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
