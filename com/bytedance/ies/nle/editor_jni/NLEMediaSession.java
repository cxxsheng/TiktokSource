package com.bytedance.ies.nle.editor_jni;

import java.util.HashMap;

/* loaded from: classes19.dex */
public class NLEMediaSession {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void finalize() {
        LIZ();
    }

    public final synchronized void LIZ() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZ) {
                this.LIZ = false;
                NLEMediaPublicJniJNI.delete_NLEMediaSession(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public final NLEAlgorithmController LIZIZ() {
        long jNLEMediaSession_getAlgorithmApi = NLEMediaPublicJniJNI.NLEMediaSession_getAlgorithmApi(this.swigCPtr, this);
        if (jNLEMediaSession_getAlgorithmApi == 0) {
            return null;
        }
        return new NLEAlgorithmController(jNLEMediaSession_getAlgorithmApi, true);
    }

    public final NLEBrushRuntimeController LIZJ() {
        long jNLEMediaSession_getBrushApi = NLEMediaPublicJniJNI.NLEMediaSession_getBrushApi(this.swigCPtr, this);
        if (jNLEMediaSession_getBrushApi == 0) {
            return null;
        }
        return new NLEBrushRuntimeController(jNLEMediaSession_getBrushApi, true);
    }

    public final NLEEffectRuntimeController LIZLLL() {
        long jNLEMediaSession_getEffectApi = NLEMediaPublicJniJNI.NLEMediaSession_getEffectApi(this.swigCPtr, this);
        if (jNLEMediaSession_getEffectApi == 0) {
            return null;
        }
        return new NLEEffectRuntimeController(jNLEMediaSession_getEffectApi, true);
    }

    public final NLEExporterController LJFF() {
        long jNLEMediaSession_getExporterApi = NLEMediaPublicJniJNI.NLEMediaSession_getExporterApi(this.swigCPtr, this);
        if (jNLEMediaSession_getExporterApi == 0) {
            return null;
        }
        return new NLEExporterController(jNLEMediaSession_getExporterApi, true);
    }

    public final NLEFilterRuntimeController LJI() {
        long jNLEMediaSession_getFilterApi = NLEMediaPublicJniJNI.NLEMediaSession_getFilterApi(this.swigCPtr, this);
        if (jNLEMediaSession_getFilterApi == 0) {
            return null;
        }
        return new NLEFilterRuntimeController(jNLEMediaSession_getFilterApi, true);
    }

    public final NLEMVInfoController LJII() {
        long jNLEMediaSession_getMVApi = NLEMediaPublicJniJNI.NLEMediaSession_getMVApi(this.swigCPtr, this);
        if (jNLEMediaSession_getMVApi == 0) {
            return null;
        }
        return new NLEMVInfoController(jNLEMediaSession_getMVApi, true);
    }

    public final NLEMattingRuntimeController LJIIIIZZ() {
        long jNLEMediaSession_getMattingApi = NLEMediaPublicJniJNI.NLEMediaSession_getMattingApi(this.swigCPtr, this);
        if (jNLEMediaSession_getMattingApi == 0) {
            return null;
        }
        return new NLEMattingRuntimeController(jNLEMediaSession_getMattingApi, true);
    }

    public final NLEMediaConfig LJIIIZ() {
        long jNLEMediaSession_getMediaConfig = NLEMediaPublicJniJNI.NLEMediaSession_getMediaConfig(this.swigCPtr, this);
        if (jNLEMediaSession_getMediaConfig == 0) {
            return null;
        }
        return new NLEMediaConfig(jNLEMediaSession_getMediaConfig, true);
    }

    public final NLEMediaRuntimeController LJIIJ() {
        long jNLEMediaSession_getMediaRuntimeApi = NLEMediaPublicJniJNI.NLEMediaSession_getMediaRuntimeApi(this.swigCPtr, this);
        if (jNLEMediaSession_getMediaRuntimeApi == 0) {
            return null;
        }
        return new NLEMediaRuntimeController(jNLEMediaSession_getMediaRuntimeApi, true);
    }

    public final NLEMediaSettingsController LJIIJJI() {
        long jNLEMediaSession_getMediaSettingApi = NLEMediaPublicJniJNI.NLEMediaSession_getMediaSettingApi(this.swigCPtr, this);
        if (jNLEMediaSession_getMediaSettingApi == 0) {
            return null;
        }
        return new NLEMediaSettingsController(jNLEMediaSession_getMediaSettingApi, true);
    }

    public final NLEMetricsRuntimeController LJIIL() {
        long jNLEMediaSession_getMetricsApi = NLEMediaPublicJniJNI.NLEMediaSession_getMetricsApi(this.swigCPtr, this);
        if (jNLEMediaSession_getMetricsApi == 0) {
            return null;
        }
        return new NLEMetricsRuntimeController(jNLEMediaSession_getMetricsApi, true);
    }

    public final NLEPlayer LJIILIIL() {
        long jNLEMediaSession_getPlayerApi = NLEMediaPublicJniJNI.NLEMediaSession_getPlayerApi(this.swigCPtr, this);
        if (jNLEMediaSession_getPlayerApi == 0) {
            return null;
        }
        return new NLEPlayer(jNLEMediaSession_getPlayerApi, true);
    }

    public final NLEStickerController LJIILJJIL() {
        long jNLEMediaSession_getStickerApi = NLEMediaPublicJniJNI.NLEMediaSession_getStickerApi(this.swigCPtr, this);
        if (jNLEMediaSession_getStickerApi == 0) {
            return null;
        }
        return new NLEStickerController(jNLEMediaSession_getStickerApi, true);
    }

    public final HashMap<String, NLEEventTrace> LJ(String str) {
        return NLEMediaPublicJniJNI.NLEMediaSession_getEventTraceByScene(this.swigCPtr, this, str);
    }

    public final void LJIILL(NLEModel nLEModel) {
        NLEMediaPublicJniJNI.NLEMediaSession_setDataSource(this.swigCPtr, this, NLEModel.LJJJJL(nLEModel), nLEModel);
    }

    public NLEMediaSession(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
