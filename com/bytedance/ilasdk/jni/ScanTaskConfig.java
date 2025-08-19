package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ScanTaskConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getParse_asset_location_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_parse_asset_location__get(this.swigCPtr, this);
    }

    public boolean getSave_db_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_save_db__get(this.swigCPtr, this);
    }

    public boolean getSkip_scan_asset_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_skip_scan_asset__get(this.swigCPtr, this);
    }

    public boolean getStrategy_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_strategy__get(this.swigCPtr, this);
    }

    public boolean getSync_asset_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_sync_asset__get(this.swigCPtr, this);
    }

    public String getTask_id_() {
        return ILAMaterialSDKJNI.ScanTaskConfig_task_id__get(this.swigCPtr, this);
    }

    public ScanTaskConfig() {
        this(ILAMaterialSDKJNI.new_ScanTaskConfig__SWIG_1(), true);
    }

    public ScanPriority getPriority_() {
        return ScanPriority.swigToEnum(ILAMaterialSDKJNI.ScanTaskConfig_priority__get(this.swigCPtr, this));
    }

    public ScanScene getScene_() {
        return ScanScene.swigToEnum(ILAMaterialSDKJNI.ScanTaskConfig_scene__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanTaskConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringSet getCur_asset_ids_() {
        long jScanTaskConfig_cur_asset_ids__get = ILAMaterialSDKJNI.ScanTaskConfig_cur_asset_ids__get(this.swigCPtr, this);
        if (jScanTaskConfig_cur_asset_ids__get == 0) {
            return null;
        }
        return new StringSet(jScanTaskConfig_cur_asset_ids__get, false);
    }

    public ExtraFrameDelegate getExtra_frame_() {
        long jScanTaskConfig_extra_frame__get = ILAMaterialSDKJNI.ScanTaskConfig_extra_frame__get(this.swigCPtr, this);
        if (jScanTaskConfig_extra_frame__get == 0) {
            return null;
        }
        return new ExtraFrameDelegate(jScanTaskConfig_extra_frame__get, true);
    }

    public ShortSet getModel_type_() {
        long jScanTaskConfig_model_type__get = ILAMaterialSDKJNI.ScanTaskConfig_model_type__get(this.swigCPtr, this);
        if (jScanTaskConfig_model_type__get == 0) {
            return null;
        }
        return new ShortSet(jScanTaskConfig_model_type__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanTaskConfig scanTaskConfig) {
        if (scanTaskConfig == null) {
            return 0L;
        }
        return scanTaskConfig.swigCPtr;
    }

    public void setParse_asset_location_(boolean z) {
        ILAMaterialSDKJNI.ScanTaskConfig_parse_asset_location__set(this.swigCPtr, this, z);
    }

    public void setSave_db_(boolean z) {
        ILAMaterialSDKJNI.ScanTaskConfig_save_db__set(this.swigCPtr, this, z);
    }

    public void setSkip_scan_asset_(boolean z) {
        ILAMaterialSDKJNI.ScanTaskConfig_skip_scan_asset__set(this.swigCPtr, this, z);
    }

    public void setStrategy_(boolean z) {
        ILAMaterialSDKJNI.ScanTaskConfig_strategy__set(this.swigCPtr, this, z);
    }

    public void setSync_asset_(boolean z) {
        ILAMaterialSDKJNI.ScanTaskConfig_sync_asset__set(this.swigCPtr, this, z);
    }

    public void setTask_id_(String str) {
        ILAMaterialSDKJNI.ScanTaskConfig_task_id__set(this.swigCPtr, this, str);
    }

    public void setCur_asset_ids_(StringSet stringSet) {
        ILAMaterialSDKJNI.ScanTaskConfig_cur_asset_ids__set(this.swigCPtr, this, StringSet.getCPtr(stringSet), stringSet);
    }

    public void setExtra_frame_(ExtraFrameDelegate extraFrameDelegate) {
        ILAMaterialSDKJNI.ScanTaskConfig_extra_frame__set(this.swigCPtr, this, ExtraFrameDelegate.getCPtr(extraFrameDelegate), extraFrameDelegate);
    }

    public void setModel_type_(ShortSet shortSet) {
        ILAMaterialSDKJNI.ScanTaskConfig_model_type__set(this.swigCPtr, this, ShortSet.getCPtr(shortSet), shortSet);
    }

    public void setPriority_(ScanPriority scanPriority) {
        ILAMaterialSDKJNI.ScanTaskConfig_priority__set(this.swigCPtr, this, scanPriority.swigValue());
    }

    public void setScene_(ScanScene scanScene) {
        ILAMaterialSDKJNI.ScanTaskConfig_scene__set(this.swigCPtr, this, scanScene.swigValue());
    }

    public ScanTaskConfig(ScanScene scanScene) {
        this(ILAMaterialSDKJNI.new_ScanTaskConfig__SWIG_0(scanScene.swigValue()), true);
    }

    public ScanTaskConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
