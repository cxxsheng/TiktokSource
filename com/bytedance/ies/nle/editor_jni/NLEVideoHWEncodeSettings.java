package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEVideoHWEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final long LIZIZ() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mBitrate_get(this.swigCPtr, this);
    }

    public final float LIZJ() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mFullHd_bitrate_ratio_get(this.swigCPtr, this);
    }

    public final int LIZLLL() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mGop_get(this.swigCPtr, this);
    }

    public final float LJ() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mH_fps_bitrate_ratio_get(this.swigCPtr, this);
    }

    public final float LJFF() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mHp_bitrate_ratio_get(this.swigCPtr, this);
    }

    public final float LJII() {
        return NLEMediaJniJNI.NLEVideoHWEncodeSettings_mSd_bitrate_ratio_get(this.swigCPtr, this);
    }

    public NLEVideoHWEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEVideoHWEncodeSettings(), true);
    }

    public final NLE_ENCODE_PROFILE LJI() {
        return NLE_ENCODE_PROFILE.swigToEnum(NLEMediaJniJNI.NLEVideoHWEncodeSettings_mProfile_get(this.swigCPtr, this));
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVideoHWEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings) {
        return nLEVideoHWEncodeSettings.swigCPtr;
    }

    public final void LJIIIIZZ(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_m2K_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIIIZ(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_m4K_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIIJ(long j) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mBitrate_set(this.swigCPtr, this, j);
    }

    public final void LJIIJJI(int i) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mCodecType_set(this.swigCPtr, this, i);
    }

    public final void LJIIL(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mFullHd_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIILIIL(int i) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mGop_set(this.swigCPtr, this, i);
    }

    public final void LJIILJJIL(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mH_fps_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIILL(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mHp_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIIZILJ(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mSd_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIJ(float f) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_transition_bitrate_ratio_set(this.swigCPtr, this, f);
    }

    public final void LJIILLIIL(NLE_ENCODE_PROFILE nle_encode_profile) {
        NLEMediaJniJNI.NLEVideoHWEncodeSettings_mProfile_set(this.swigCPtr, this, nle_encode_profile.swigValue());
    }

    public NLEVideoHWEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
