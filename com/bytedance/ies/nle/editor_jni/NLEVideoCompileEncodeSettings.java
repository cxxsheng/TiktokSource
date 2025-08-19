package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes49.dex */
public class NLEVideoCompileEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final boolean LIZLLL() {
        return NLEMediaJniJNI.NLEVideoCompileEncodeSettings_useHWEncoder_get(this.swigCPtr, this);
    }

    public NLEVideoCompileEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEVideoCompileEncodeSettings(), true);
    }

    public final NLEVideoHWEncodeSettings LIZIZ() {
        long jNLEVideoCompileEncodeSettings_mHWEncodeSetting_get = NLEMediaJniJNI.NLEVideoCompileEncodeSettings_mHWEncodeSetting_get(this.swigCPtr, this);
        if (jNLEVideoCompileEncodeSettings_mHWEncodeSetting_get == 0) {
            return null;
        }
        return new NLEVideoHWEncodeSettings(jNLEVideoCompileEncodeSettings_mHWEncodeSetting_get, true);
    }

    public final NLEVideoSWEncodeSettings LIZJ() {
        long jNLEVideoCompileEncodeSettings_mSWEncodeSetting_get = NLEMediaJniJNI.NLEVideoCompileEncodeSettings_mSWEncodeSetting_get(this.swigCPtr, this);
        if (jNLEVideoCompileEncodeSettings_mSWEncodeSetting_get == 0) {
            return null;
        }
        return new NLEVideoSWEncodeSettings(jNLEVideoCompileEncodeSettings_mSWEncodeSetting_get, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVideoCompileEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings) {
        if (nLEVideoCompileEncodeSettings == null) {
            return 0L;
        }
        return nLEVideoCompileEncodeSettings.swigCPtr;
    }

    public final void LJ(boolean z) {
        NLEMediaJniJNI.NLEVideoCompileEncodeSettings_enableHwBufferEncode_set(this.swigCPtr, this, z);
    }

    public final void LJFF(boolean z) {
        NLEMediaJniJNI.NLEVideoCompileEncodeSettings_isSupportHWEncoder_set(this.swigCPtr, this, z);
    }

    public final void LJIIIIZZ(boolean z) {
        NLEMediaJniJNI.NLEVideoCompileEncodeSettings_useHWEncoder_set(this.swigCPtr, this, z);
    }

    public final void LJI(NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings) {
        NLEMediaJniJNI.NLEVideoCompileEncodeSettings_mHWEncodeSetting_set(this.swigCPtr, this, NLEVideoHWEncodeSettings.LIZ(nLEVideoHWEncodeSettings), nLEVideoHWEncodeSettings);
    }

    public final void LJII(NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings) {
        NLEMediaJniJNI.NLEVideoCompileEncodeSettings_mSWEncodeSetting_set(this.swigCPtr, this, NLEVideoSWEncodeSettings.LIZ(nLEVideoSWEncodeSettings), nLEVideoSWEncodeSettings);
    }

    public NLEVideoCompileEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
