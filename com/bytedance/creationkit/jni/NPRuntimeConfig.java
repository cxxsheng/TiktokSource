package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPRuntimeConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getAllResourceNeedDownload() {
        return NLEPresetJNI.NPRuntimeConfig_getAllResourceNeedDownload(this.swigCPtr, this);
    }

    public boolean getCenterPortraitOfMattingSaliency() {
        return NLEPresetJNI.NPRuntimeConfig_getCenterPortraitOfMattingSaliency(this.swigCPtr, this);
    }

    public boolean getVEFeatureDatabaseEnabled() {
        return NLEPresetJNI.NPRuntimeConfig_getVEFeatureDatabaseEnabled(this.swigCPtr, this);
    }

    public boolean get_veabtest_editor_effect_to_segment() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_editor_effect_to_segment(this.swigCPtr, this);
    }

    public long get_veabtest_hot_function_opt() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_hot_function_opt(this.swigCPtr, this);
    }

    public boolean get_veabtest_native_opt_for_saliency_matting() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_native_opt_for_saliency_matting(this.swigCPtr, this);
    }

    public boolean get_veabtest_preset_preprocess_flow_opt() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_preset_preprocess_flow_opt(this.swigCPtr, this);
    }

    public boolean get_veabtest_preset_preprocess_flow_opt2() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_preset_preprocess_flow_opt2(this.swigCPtr, this);
    }

    public long get_veabtest_template_cache_expireSeconds() {
        return NLEPresetJNI.NPRuntimeConfig_get_veabtest_template_cache_expireSeconds(this.swigCPtr, this);
    }

    public static NPRuntimeConfig getInstance() {
        return new NPRuntimeConfig(NLEPresetJNI.NPRuntimeConfig_getInstance(), false);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPRuntimeConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPRuntimeConfig nPRuntimeConfig) {
        if (nPRuntimeConfig == null) {
            return 0L;
        }
        return nPRuntimeConfig.swigCPtr;
    }

    public void enableVEFeatureDatabase(boolean z) {
        NLEPresetJNI.NPRuntimeConfig_enableVEFeatureDatabase(this.swigCPtr, this, z);
    }

    public void setAllResourceNeedDownload(boolean z) {
        NLEPresetJNI.NPRuntimeConfig_setAllResourceNeedDownload(this.swigCPtr, this, z);
    }

    public void updateCenterPortraitOfMattingSaliency(boolean z) {
        NLEPresetJNI.NPRuntimeConfig_updateCenterPortraitOfMattingSaliency(this.swigCPtr, this, z);
    }

    public NPRuntimeConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
