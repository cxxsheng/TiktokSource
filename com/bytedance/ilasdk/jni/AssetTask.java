package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AssetTask {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean AssetCvFinish() {
        return ILASDKDouyinJNI.AssetTask_AssetCvFinish(this.swigCPtr, this);
    }

    public long getCur_frame_index_() {
        return ILASDKDouyinJNI.AssetTask_cur_frame_index__get(this.swigCPtr, this);
    }

    public int getCv_height_() {
        return ILASDKDouyinJNI.AssetTask_cv_height__get(this.swigCPtr, this);
    }

    public int getCv_width_() {
        return ILASDKDouyinJNI.AssetTask_cv_width__get(this.swigCPtr, this);
    }

    public boolean getHas_scan_() {
        return ILASDKDouyinJNI.AssetTask_has_scan__get(this.swigCPtr, this);
    }

    public boolean getHas_scan_frame_() {
        return ILASDKDouyinJNI.AssetTask_has_scan_frame__get(this.swigCPtr, this);
    }

    public boolean getSaveDB_() {
        return ILASDKDouyinJNI.AssetTask_saveDB__get(this.swigCPtr, this);
    }

    public int getScan_scene_() {
        return ILASDKDouyinJNI.AssetTask_scan_scene__get(this.swigCPtr, this);
    }

    public boolean getStrategy_() {
        return ILASDKDouyinJNI.AssetTask_strategy__get(this.swigCPtr, this);
    }

    public String getTask_id_() {
        return ILASDKDouyinJNI.AssetTask_task_id__get(this.swigCPtr, this);
    }

    public AssetTask() {
        this(ILASDKDouyinJNI.new_AssetTask__SWIG_0(), true);
    }

    public ILASDKError getError_code_() {
        return ILASDKError.swigToEnum(ILASDKDouyinJNI.AssetTask_error_code__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AssetTask(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public LongVector getAll_frame_list_() {
        long jAssetTask_all_frame_list__get = ILASDKDouyinJNI.AssetTask_all_frame_list__get(this.swigCPtr, this);
        if (jAssetTask_all_frame_list__get == 0) {
            return null;
        }
        return new LongVector(jAssetTask_all_frame_list__get, false);
    }

    public Asset getAsset_() {
        long jAssetTask_asset__get = ILASDKDouyinJNI.AssetTask_asset__get(this.swigCPtr, this);
        if (jAssetTask_asset__get == 0) {
            return null;
        }
        return new Asset(jAssetTask_asset__get, true);
    }

    public LongVector getExtra_frame_list_() {
        long jAssetTask_extra_frame_list__get = ILASDKDouyinJNI.AssetTask_extra_frame_list__get(this.swigCPtr, this);
        if (jAssetTask_extra_frame_list__get == 0) {
            return null;
        }
        return new LongVector(jAssetTask_extra_frame_list__get, false);
    }

    public LongVector getFrame_list_() {
        long jAssetTask_frame_list__get = ILASDKDouyinJNI.AssetTask_frame_list__get(this.swigCPtr, this);
        if (jAssetTask_frame_list__get == 0) {
            return null;
        }
        return new LongVector(jAssetTask_frame_list__get, false);
    }

    public ShortSet getModel_types_() {
        long jAssetTask_model_types__get = ILASDKDouyinJNI.AssetTask_model_types__get(this.swigCPtr, this);
        if (jAssetTask_model_types__get == 0) {
            return null;
        }
        return new ShortSet(jAssetTask_model_types__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AssetTask assetTask) {
        if (assetTask == null) {
            return 0L;
        }
        return assetTask.swigCPtr;
    }

    public void setCur_frame_index_(long j) {
        ILASDKDouyinJNI.AssetTask_cur_frame_index__set(this.swigCPtr, this, j);
    }

    public void setCv_height_(int i) {
        ILASDKDouyinJNI.AssetTask_cv_height__set(this.swigCPtr, this, i);
    }

    public void setCv_width_(int i) {
        ILASDKDouyinJNI.AssetTask_cv_width__set(this.swigCPtr, this, i);
    }

    public void setHas_scan_(boolean z) {
        ILASDKDouyinJNI.AssetTask_has_scan__set(this.swigCPtr, this, z);
    }

    public void setHas_scan_frame_(boolean z) {
        ILASDKDouyinJNI.AssetTask_has_scan_frame__set(this.swigCPtr, this, z);
    }

    public void setSaveDB_(boolean z) {
        ILASDKDouyinJNI.AssetTask_saveDB__set(this.swigCPtr, this, z);
    }

    public void setScan_scene_(int i) {
        ILASDKDouyinJNI.AssetTask_scan_scene__set(this.swigCPtr, this, i);
    }

    public void setStrategy_(boolean z) {
        ILASDKDouyinJNI.AssetTask_strategy__set(this.swigCPtr, this, z);
    }

    public void setTask_id_(String str) {
        ILASDKDouyinJNI.AssetTask_task_id__set(this.swigCPtr, this, str);
    }

    public void setAll_frame_list_(LongVector longVector) {
        ILASDKDouyinJNI.AssetTask_all_frame_list__set(this.swigCPtr, this, LongVector.getCPtr(longVector), longVector);
    }

    public void setAsset_(Asset asset) {
        ILASDKDouyinJNI.AssetTask_asset__set(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    public void setError_code_(ILASDKError iLASDKError) {
        ILASDKDouyinJNI.AssetTask_error_code__set(this.swigCPtr, this, iLASDKError.swigValue());
    }

    public void setExtra_frame_list_(LongVector longVector) {
        ILASDKDouyinJNI.AssetTask_extra_frame_list__set(this.swigCPtr, this, LongVector.getCPtr(longVector), longVector);
    }

    public void setFrame_list_(LongVector longVector) {
        ILASDKDouyinJNI.AssetTask_frame_list__set(this.swigCPtr, this, LongVector.getCPtr(longVector), longVector);
    }

    public void setModel_types_(ShortSet shortSet) {
        ILASDKDouyinJNI.AssetTask_model_types__set(this.swigCPtr, this, ShortSet.getCPtr(shortSet), shortSet);
    }

    public AssetTask(Asset asset) {
        this(ILASDKDouyinJNI.new_AssetTask__SWIG_1(Asset.getCPtr(asset), asset), true);
    }

    public AssetTask(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
