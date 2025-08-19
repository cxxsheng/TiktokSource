package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPBaseParams getbaseParams() {
        return new NPBaseParams(NLEPresetJNI.NPConfig_getbaseParams(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NPAIGCParams getAIGCParams() {
        long jNPConfig_getAIGCParams = NLEPresetJNI.NPConfig_getAIGCParams(this.swigCPtr, this);
        if (jNPConfig_getAIGCParams == 0) {
            return null;
        }
        return new NPAIGCParams(jNPConfig_getAIGCParams, true);
    }

    public NPMediaAIAutoFillFrameParams getAiAutoFillFrameParams() {
        long jNPConfig_getAiAutoFillFrameParams = NLEPresetJNI.NPConfig_getAiAutoFillFrameParams(this.swigCPtr, this);
        if (jNPConfig_getAiAutoFillFrameParams == 0) {
            return null;
        }
        return new NPMediaAIAutoFillFrameParams(jNPConfig_getAiAutoFillFrameParams, true);
    }

    public NPAlgorithmParams getAlgoParams() {
        long jNPConfig_getAlgoParams = NLEPresetJNI.NPConfig_getAlgoParams(this.swigCPtr, this);
        if (jNPConfig_getAlgoParams == 0) {
            return null;
        }
        return new NPAlgorithmParams(jNPConfig_getAlgoParams, true);
    }

    public NPArtistParams getArtistParams() {
        long jNPConfig_getArtistParams = NLEPresetJNI.NPConfig_getArtistParams(this.swigCPtr, this);
        if (jNPConfig_getArtistParams == 0) {
            return null;
        }
        return new NPArtistParams(jNPConfig_getArtistParams, true);
    }

    public NPBeautyVimoParams getBeautyVimoParams() {
        long jNPConfig_getBeautyVimoParams = NLEPresetJNI.NPConfig_getBeautyVimoParams(this.swigCPtr, this);
        if (jNPConfig_getBeautyVimoParams == 0) {
            return null;
        }
        return new NPBeautyVimoParams(jNPConfig_getBeautyVimoParams, true);
    }

    public NPGameplayParams getGameplayParams() {
        long jNPConfig_getGameplayParams = NLEPresetJNI.NPConfig_getGameplayParams(this.swigCPtr, this);
        if (jNPConfig_getGameplayParams == 0) {
            return null;
        }
        return new NPGameplayParams(jNPConfig_getGameplayParams, true);
    }

    public NPLokiParams getLokiParams() {
        long jNPConfig_getLokiParams = NLEPresetJNI.NPConfig_getLokiParams(this.swigCPtr, this);
        if (jNPConfig_getLokiParams == 0) {
            return null;
        }
        return new NPLokiParams(jNPConfig_getLokiParams, true);
    }

    public NPMaterialParams getMaterialParams() {
        long jNPConfig_getMaterialParams = NLEPresetJNI.NPConfig_getMaterialParams(this.swigCPtr, this);
        if (jNPConfig_getMaterialParams == 0) {
            return null;
        }
        return new NPMaterialParams(jNPConfig_getMaterialParams, true);
    }

    public NPMattingParams getMattingParams() {
        long jNPConfig_getMattingParams = NLEPresetJNI.NPConfig_getMattingParams(this.swigCPtr, this);
        if (jNPConfig_getMattingParams == 0) {
            return null;
        }
        return new NPMattingParams(jNPConfig_getMattingParams, true);
    }

    public NPMediaParams getMediaParams() {
        long jNPConfig_getMediaParams = NLEPresetJNI.NPConfig_getMediaParams(this.swigCPtr, this);
        if (jNPConfig_getMediaParams == 0) {
            return null;
        }
        return new NPMediaParams(jNPConfig_getMediaParams, true);
    }

    public NPMediaReverseParams getMediaReverseParams() {
        long jNPConfig_getMediaReverseParams = NLEPresetJNI.NPConfig_getMediaReverseParams(this.swigCPtr, this);
        if (jNPConfig_getMediaReverseParams == 0) {
            return null;
        }
        return new NPMediaReverseParams(jNPConfig_getMediaReverseParams, true);
    }

    public NPMusicParams getMusicParams() {
        long jNPConfig_getMusicParams = NLEPresetJNI.NPConfig_getMusicParams(this.swigCPtr, this);
        if (jNPConfig_getMusicParams == 0) {
            return null;
        }
        return new NPMusicParams(jNPConfig_getMusicParams, true);
    }

    public NPTemplateParams getTemplateParams() {
        long jNPConfig_getTemplateParams = NLEPresetJNI.NPConfig_getTemplateParams(this.swigCPtr, this);
        if (jNPConfig_getTemplateParams == 0) {
            return null;
        }
        return new NPTemplateParams(jNPConfig_getTemplateParams, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPConfig nPConfig) {
        if (nPConfig == null) {
            return 0L;
        }
        return nPConfig.swigCPtr;
    }

    public NPConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPConfig(NPInjectParams nPInjectParams, NPConfigType nPConfigType) {
        this(NLEPresetJNI.new_NPConfig(NPInjectParams.getCPtr(nPInjectParams), nPInjectParams, nPConfigType.swigValue()), true);
    }
}
