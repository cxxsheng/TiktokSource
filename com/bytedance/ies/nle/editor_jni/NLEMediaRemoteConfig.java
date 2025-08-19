package com.bytedance.ies.nle.editor_jni;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes35.dex */
public class NLEMediaRemoteConfig {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final void LIZJ() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_application_set(this.swigCPtr, this, "NLESceneRenderD");
    }

    public final void LJ() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_getProgressTaskInternalMs_set(this.swigCPtr, this, LivePhotoEditExperiments.DEFAULT);
    }

    public final void LJFF() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_host_set(this.swigCPtr, this, "https://open.bytedanceapi.com");
    }

    public final void LJI() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_requestTimeOutSecond_set(this.swigCPtr, this, 5);
    }

    public final void LJII() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_scene_set(this.swigCPtr, this, "D_forward_to_daily");
    }

    public final void LJIIJ() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_uploader_set(this.swigCPtr, this, "aweme");
    }

    public final void LJIIJJI() {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_user_set(this.swigCPtr, this, "D_forward_to_daily");
    }

    public NLEMediaRemoteConfig() {
        this(NLEMediaRemoteJniJNI.new_NLEMediaRemoteConfig(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaRemoteJniJNI.delete_NLEMediaRemoteConfig(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZ(NLEMediaRemoteConfig nLEMediaRemoteConfig) {
        return nLEMediaRemoteConfig.swigCPtr;
    }

    public final void LIZIZ(String str) {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_accessKey_set(this.swigCPtr, this, str);
    }

    public final void LJIIIIZZ(String str) {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_secretAccessKey_set(this.swigCPtr, this, str);
    }

    public final void LJIIIZ(String str) {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_sessionToken_set(this.swigCPtr, this, str);
    }

    public final void LIZLLL(NLEMediaRemoteCacheStrategy nLEMediaRemoteCacheStrategy) {
        NLEMediaRemoteJniJNI.NLEMediaRemoteConfig_cacheStrategy_set(this.swigCPtr, this, nLEMediaRemoteCacheStrategy.swigValue());
    }

    public NLEMediaRemoteConfig(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
