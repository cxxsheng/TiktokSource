package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes19.dex */
public class NLEMediaConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final boolean LIZIZ() {
        return NLEMediaJniJNI.NLEMediaConfig_enableCatchExceptionInCallback_get(this.swigCPtr, this);
    }

    public final boolean LIZJ() {
        return NLEMediaJniJNI.NLEMediaConfig_enableReleaseSurfaceLock_get(this.swigCPtr, this);
    }

    public final boolean LIZLLL() {
        return NLEMediaJniJNI.NLEMediaConfig_enableSetdataSourceAndGetDurationLock_get(this.swigCPtr, this);
    }

    public final boolean LJ() {
        return NLEMediaJniJNI.NLEMediaConfig_lockSetDataSourceAndDestroy_get(this.swigCPtr, this);
    }

    public final void LJIIJJI() {
        NLEMediaJniJNI.NLEMediaConfig_enableImageTemplateConfig_set(this.swigCPtr, this, true);
    }

    public final void LJIILIIL() {
        NLEMediaJniJNI.NLEMediaConfig_enableReleaseSurfaceLock_set(this.swigCPtr, this, true);
    }

    public final void LJIILL() {
        NLEMediaJniJNI.NLEMediaConfig_usingDefaultFpsToMinus1_set(this.swigCPtr, this, false);
    }

    public NLEMediaConfig() {
        this(NLEMediaJniJNI.new_NLEMediaConfig(), true);
    }

    public final NLEMediaABConfig LJFF() {
        long jNLEMediaConfig_nleMediaAbConfig_get = NLEMediaJniJNI.NLEMediaConfig_nleMediaAbConfig_get(this.swigCPtr, this);
        if (jNLEMediaConfig_nleMediaAbConfig_get == 0) {
            return null;
        }
        return new NLEMediaABConfig(jNLEMediaConfig_nleMediaAbConfig_get, true);
    }

    public final NLEVEGlobalConfig LJI() {
        long jNLEMediaConfig_nleVEGlobalConfig_get = NLEMediaJniJNI.NLEMediaConfig_nleVEGlobalConfig_get(this.swigCPtr, this);
        if (jNLEMediaConfig_nleVEGlobalConfig_get == 0) {
            return null;
        }
        return new NLEVEGlobalConfig(jNLEMediaConfig_nleVEGlobalConfig_get, true);
    }

    public final NLEVEUserConfig LJII() {
        long jNLEMediaConfig_nleVEUserConfig_get = NLEMediaJniJNI.NLEMediaConfig_nleVEUserConfig_get(this.swigCPtr, this);
        if (jNLEMediaConfig_nleVEUserConfig_get == 0) {
            return null;
        }
        return new NLEVEUserConfig(jNLEMediaConfig_nleVEUserConfig_get, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEMediaConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEMediaConfig nLEMediaConfig) {
        if (nLEMediaConfig == null) {
            return 0L;
        }
        return nLEMediaConfig.swigCPtr;
    }

    public final void LJIIIIZZ(boolean z) {
        NLEMediaJniJNI.NLEMediaConfig_enableCoexistGlobalEffect_set(this.swigCPtr, this, z);
    }

    public final void LJIIIZ(boolean z) {
        NLEMediaJniJNI.NLEMediaConfig_enableDestroyingCheck_set(this.swigCPtr, this, z);
    }

    public final void LJIIJ(boolean z) {
        NLEMediaJniJNI.NLEMediaConfig_enableGetStateLock_set(this.swigCPtr, this, z);
    }

    public final void LJIIL(boolean z) {
        NLEMediaJniJNI.NLEMediaConfig_enableOptSmallImagePreview_set(this.swigCPtr, this, z);
    }

    public final void LJIILJJIL(boolean z) {
        NLEMediaJniJNI.NLEMediaConfig_enableSetdataSourceAndGetDurationLock_set(this.swigCPtr, this, z);
    }

    public final void LJIILLIIL(String str) {
        NLEMediaJniJNI.NLEMediaConfig_vqScoreOmniModelPath_set(this.swigCPtr, this, str);
    }

    public final void LJIIZILJ(String str) {
        NLEMediaJniJNI.NLEMediaConfig_workSpace_set(this.swigCPtr, this, str);
    }

    public NLEMediaConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
