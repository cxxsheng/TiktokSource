package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class BaseConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean UseNewFaceModel() {
        return ILAMaterialSDKJNI.BaseConfig_UseNewFaceModel(this.swigCPtr, this);
    }

    public String getApp_id_() {
        return ILAMaterialSDKJNI.BaseConfig_app_id__get(this.swigCPtr, this);
    }

    public String getApp_name_() {
        return ILAMaterialSDKJNI.BaseConfig_app_name__get(this.swigCPtr, this);
    }

    public String getApp_version_() {
        return ILAMaterialSDKJNI.BaseConfig_app_version__get(this.swigCPtr, this);
    }

    public boolean getAuto_trigger_scan_() {
        return ILAMaterialSDKJNI.BaseConfig_auto_trigger_scan__get(this.swigCPtr, this);
    }

    public int getCv_thread_num_() {
        return ILAMaterialSDKJNI.BaseConfig_cv_thread_num__get(this.swigCPtr, this);
    }

    public String getDb_path_() {
        return ILAMaterialSDKJNI.BaseConfig_db_path__get(this.swigCPtr, this);
    }

    public int getDecode_queue_length_() {
        return ILAMaterialSDKJNI.BaseConfig_decode_queue_length__get(this.swigCPtr, this);
    }

    public String getDevice_id_() {
        return ILAMaterialSDKJNI.BaseConfig_device_id__get(this.swigCPtr, this);
    }

    public String getDevice_name_() {
        return ILAMaterialSDKJNI.BaseConfig_device_name__get(this.swigCPtr, this);
    }

    public String getDevice_type_() {
        return ILAMaterialSDKJNI.BaseConfig_device_type__get(this.swigCPtr, this);
    }

    public boolean getEnable_strategy_() {
        return ILAMaterialSDKJNI.BaseConfig_enable_strategy__get(this.swigCPtr, this);
    }

    public int getFrame_height_() {
        return ILAMaterialSDKJNI.BaseConfig_frame_height__get(this.swigCPtr, this);
    }

    public int getFrame_width_() {
        return ILAMaterialSDKJNI.BaseConfig_frame_width__get(this.swigCPtr, this);
    }

    public boolean getIs_rough() {
        return ILAMaterialSDKJNI.BaseConfig_is_rough_get(this.swigCPtr, this);
    }

    public String getModel_cache_dir_() {
        return ILAMaterialSDKJNI.BaseConfig_model_cache_dir__get(this.swigCPtr, this);
    }

    public String getPlatform_() {
        return ILAMaterialSDKJNI.BaseConfig_platform__get(this.swigCPtr, this);
    }

    public String getSearch_model_path_() {
        return ILAMaterialSDKJNI.BaseConfig_search_model_path__get(this.swigCPtr, this);
    }

    public float getSimilarity_threshold_() {
        return ILAMaterialSDKJNI.BaseConfig_similarity_threshold__get(this.swigCPtr, this);
    }

    public int getVideo_max_frame_() {
        return ILAMaterialSDKJNI.BaseConfig_video_max_frame__get(this.swigCPtr, this);
    }

    public ShortSet all_model_type() {
        return new ShortSet(ILAMaterialSDKJNI.BaseConfig_all_model_type(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_BaseConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ModelVector getFace_model_() {
        long jBaseConfig_face_model__get = ILAMaterialSDKJNI.BaseConfig_face_model__get(this.swigCPtr, this);
        if (jBaseConfig_face_model__get == 0) {
            return null;
        }
        return new ModelVector(jBaseConfig_face_model__get, false);
    }

    public ModelNameInfoVector getModel_name_() {
        long jBaseConfig_model_name__get = ILAMaterialSDKJNI.BaseConfig_model_name__get(this.swigCPtr, this);
        if (jBaseConfig_model_name__get == 0) {
            return null;
        }
        return new ModelNameInfoVector(jBaseConfig_model_name__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(BaseConfig baseConfig) {
        if (baseConfig == null) {
            return 0L;
        }
        return baseConfig.swigCPtr;
    }

    public void setApp_id_(String str) {
        ILAMaterialSDKJNI.BaseConfig_app_id__set(this.swigCPtr, this, str);
    }

    public void setApp_name_(String str) {
        ILAMaterialSDKJNI.BaseConfig_app_name__set(this.swigCPtr, this, str);
    }

    public void setApp_version_(String str) {
        ILAMaterialSDKJNI.BaseConfig_app_version__set(this.swigCPtr, this, str);
    }

    public void setAuto_trigger_scan_(boolean z) {
        ILAMaterialSDKJNI.BaseConfig_auto_trigger_scan__set(this.swigCPtr, this, z);
    }

    public void setCv_thread_num_(int i) {
        ILAMaterialSDKJNI.BaseConfig_cv_thread_num__set(this.swigCPtr, this, i);
    }

    public void setDb_path_(String str) {
        ILAMaterialSDKJNI.BaseConfig_db_path__set(this.swigCPtr, this, str);
    }

    public void setDecode_queue_length_(int i) {
        ILAMaterialSDKJNI.BaseConfig_decode_queue_length__set(this.swigCPtr, this, i);
    }

    public void setDevice_id_(String str) {
        ILAMaterialSDKJNI.BaseConfig_device_id__set(this.swigCPtr, this, str);
    }

    public void setDevice_name_(String str) {
        ILAMaterialSDKJNI.BaseConfig_device_name__set(this.swigCPtr, this, str);
    }

    public void setDevice_type_(String str) {
        ILAMaterialSDKJNI.BaseConfig_device_type__set(this.swigCPtr, this, str);
    }

    public void setEnable_strategy_(boolean z) {
        ILAMaterialSDKJNI.BaseConfig_enable_strategy__set(this.swigCPtr, this, z);
    }

    public void setFrame_height_(int i) {
        ILAMaterialSDKJNI.BaseConfig_frame_height__set(this.swigCPtr, this, i);
    }

    public void setFrame_width_(int i) {
        ILAMaterialSDKJNI.BaseConfig_frame_width__set(this.swigCPtr, this, i);
    }

    public void setIs_rough(boolean z) {
        ILAMaterialSDKJNI.BaseConfig_is_rough_set(this.swigCPtr, this, z);
    }

    public void setModel_cache_dir_(String str) {
        ILAMaterialSDKJNI.BaseConfig_model_cache_dir__set(this.swigCPtr, this, str);
    }

    public void setPlatform_(String str) {
        ILAMaterialSDKJNI.BaseConfig_platform__set(this.swigCPtr, this, str);
    }

    public void setSearch_model_path_(String str) {
        ILAMaterialSDKJNI.BaseConfig_search_model_path__set(this.swigCPtr, this, str);
    }

    public void setSimilarity_threshold_(float f) {
        ILAMaterialSDKJNI.BaseConfig_similarity_threshold__set(this.swigCPtr, this, f);
    }

    public void setVideo_max_frame_(int i) {
        ILAMaterialSDKJNI.BaseConfig_video_max_frame__set(this.swigCPtr, this, i);
    }

    public BaseConfig(String str) {
        this(ILAMaterialSDKJNI.new_BaseConfig(str), true);
    }

    public void setFace_model_(ModelVector modelVector) {
        ILAMaterialSDKJNI.BaseConfig_face_model__set(this.swigCPtr, this, ModelVector.getCPtr(modelVector), modelVector);
    }

    public void setModel_name_(ModelNameInfoVector modelNameInfoVector) {
        ILAMaterialSDKJNI.BaseConfig_model_name__set(this.swigCPtr, this, ModelNameInfoVector.getCPtr(modelNameInfoVector), modelNameInfoVector);
    }

    public BaseConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
