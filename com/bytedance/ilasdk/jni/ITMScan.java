package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ITMScan {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int BeginScan() {
        return ILAMaterialSDKJNI.ITMScan_BeginScan(this.swigCPtr, this);
    }

    public int CancelAllTask() {
        return ILAMaterialSDKJNI.ITMScan_CancelAllTask(this.swigCPtr, this);
    }

    public void DownloadCommonModels() {
        ILAMaterialSDKJNI.ITMScan_DownloadCommonModels(this.swigCPtr, this);
    }

    public void DownloadModels() {
        ILAMaterialSDKJNI.ITMScan_DownloadModels__SWIG_0(this.swigCPtr, this);
    }

    public void HandleMemoryWaring() {
        ILAMaterialSDKJNI.ITMScan_HandleMemoryWaring(this.swigCPtr, this);
    }

    public int PauseAllTask() {
        return ILAMaterialSDKJNI.ITMScan_PauseAllTask(this.swigCPtr, this);
    }

    public int QueryScanAssetsNum() {
        return ILAMaterialSDKJNI.ITMScan_QueryScanAssetsNum(this.swigCPtr, this);
    }

    public double QueryScanCoverage() {
        return ILAMaterialSDKJNI.ITMScan_QueryScanCoverage(this.swigCPtr, this);
    }

    public void ReInitBachSystem() {
        ILAMaterialSDKJNI.ITMScan_ReInitBachSystem(this.swigCPtr, this);
    }

    public int ResumeAllTask() {
        return ILAMaterialSDKJNI.ITMScan_ResumeAllTask(this.swigCPtr, this);
    }

    public boolean TriggerFaceCluster() {
        return ILAMaterialSDKJNI.ITMScan_TriggerFaceCluster(this.swigCPtr, this);
    }

    public IntVectorStringMap QuerySimilariCluster() {
        return new IntVectorStringMap(ILAMaterialSDKJNI.ITMScan_QuerySimilariCluster(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ITMScan(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ITMScan iTMScan) {
        if (iTMScan == null) {
            return 0L;
        }
        return iTMScan.swigCPtr;
    }

    public int CancelTask(String str) {
        return ILAMaterialSDKJNI.ITMScan_CancelTask(this.swigCPtr, this, str);
    }

    public int PauseTask(String str) {
        return ILAMaterialSDKJNI.ITMScan_PauseTask(this.swigCPtr, this, str);
    }

    public void ReportScanCountDistinguishModelByScene(int i) {
        ILAMaterialSDKJNI.ITMScan_ReportScanCountDistinguishModelByScene(this.swigCPtr, this, i);
    }

    public int ResumeTask(String str) {
        return ILAMaterialSDKJNI.ITMScan_ResumeTask(this.swigCPtr, this, str);
    }

    public void UpdateScanAssetTotal(int i) {
        ILAMaterialSDKJNI.ITMScan_UpdateScanAssetTotal(this.swigCPtr, this, i);
    }

    public boolean CachedModels(ModelTypeSet modelTypeSet) {
        return ILAMaterialSDKJNI.ITMScan_CachedModels(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet);
    }

    public int DeleteAsset(StringVector stringVector) {
        return ILAMaterialSDKJNI.ITMScan_DeleteAsset(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void ILAUpdateDecodeAsset(ITMDecodeAssetDelegate iTMDecodeAssetDelegate) {
        ILAMaterialSDKJNI.ITMScan_ILAUpdateDecodeAsset(this.swigCPtr, this, ITMDecodeAssetDelegate.getCPtr(iTMDecodeAssetDelegate), iTMDecodeAssetDelegate);
    }

    public void InitAlgorithm(ModelTypeSet modelTypeSet) {
        ILAMaterialSDKJNI.ITMScan_InitAlgorithm(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet);
    }

    public String QueryModelVersion(ModelType modelType) {
        return ILAMaterialSDKJNI.ITMScan_QueryModelVersion(this.swigCPtr, this, modelType.swigValue());
    }

    public double QuerySpecifyAlgorithmCoverage(ModelTypeSet modelTypeSet) {
        return ILAMaterialSDKJNI.ITMScan_QuerySpecifyAlgorithmCoverage(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet);
    }

    public double QueryUnrecognizedRatio(TagType tagType) {
        return ILAMaterialSDKJNI.ITMScan_QueryUnrecognizedRatio(this.swigCPtr, this, tagType.swigValue());
    }

    public void ReleaseAlgorithm(ModelTypeSet modelTypeSet) {
        ILAMaterialSDKJNI.ITMScan_ReleaseAlgorithm(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet);
    }

    public void SyncData(StringSet stringSet) {
        ILAMaterialSDKJNI.ITMScan_SyncData(this.swigCPtr, this, StringSet.getCPtr(stringSet), stringSet);
    }

    public int UpdateAsset(AssetVector assetVector) {
        return ILAMaterialSDKJNI.ITMScan_UpdateAsset(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector);
    }

    public void UpdateDecodeAsset(ITMDecodeAssetDelegate iTMDecodeAssetDelegate) {
        ILAMaterialSDKJNI.ITMScan_UpdateDecodeAsset(this.swigCPtr, this, ITMDecodeAssetDelegate.getCPtr(iTMDecodeAssetDelegate), iTMDecodeAssetDelegate);
    }

    public void UpdateLogLevel(LogSeverity logSeverity) {
        ILAMaterialSDKJNI.ITMScan_UpdateLogLevel(this.swigCPtr, this, logSeverity.swigValue());
    }

    public void UpdateThresholdValue(DeviceInfo deviceInfo) {
        ILAMaterialSDKJNI.ITMScan_UpdateThresholdValue(this.swigCPtr, this, DeviceInfo.getCPtr(deviceInfo), deviceInfo);
    }

    public StringAssetMap QueryAsset(StringVector stringVector) {
        return new StringAssetMap(ILAMaterialSDKJNI.ITMScan_QueryAsset(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector), true);
    }

    public StringScanResultVectorMap QueryScanResult(StringVector stringVector) {
        return new StringScanResultVectorMap(ILAMaterialSDKJNI.ITMScan_QueryScanResult__SWIG_1(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector), true);
    }

    public TagVector QueryTag(TagType tagType) {
        return new TagVector(ILAMaterialSDKJNI.ITMScan_QueryTag__SWIG_1(this.swigCPtr, this, tagType.swigValue()), true);
    }

    public ITMScan(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public String AddScanTask(AssetVector assetVector, ScanTaskConfig scanTaskConfig) {
        return ILAMaterialSDKJNI.ITMScan_AddScanTask(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector, ScanTaskConfig.getCPtr(scanTaskConfig), scanTaskConfig);
    }

    public void DownloadModels(ModelTypeSet modelTypeSet, CommonCallbackDelegate commonCallbackDelegate) {
        ILAMaterialSDKJNI.ITMScan_DownloadModels__SWIG_1(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet, CommonCallbackDelegate.getCPtr(commonCallbackDelegate), commonCallbackDelegate);
    }

    public StringVector FilterSimilarity(StringVector stringVector, float f) {
        return new StringVector(ILAMaterialSDKJNI.ITMScan_FilterSimilarity(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector, f), true);
    }

    public StringVector QueryAssetIdsByTagId(String str, TagType tagType) {
        return new StringVector(ILAMaterialSDKJNI.ITMScan_QueryAssetIdsByTagId(this.swigCPtr, this, str, tagType.swigValue()), true);
    }

    public StringScanResultVectorMap QueryScanResult(StringVector stringVector, long j) {
        return new StringScanResultVectorMap(ILAMaterialSDKJNI.ITMScan_QueryScanResult__SWIG_0(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector, j), true);
    }

    public TagVector QueryTag(TagType tagType, int i) {
        return new TagVector(ILAMaterialSDKJNI.ITMScan_QueryTag__SWIG_0(this.swigCPtr, this, tagType.swigValue(), i), true);
    }

    public StringScanTagVectorMap QueryTag(StringVector stringVector, TagType tagType) {
        return new StringScanTagVectorMap(ILAMaterialSDKJNI.ITMScan_QueryTag__SWIG_2(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector, tagType.swigValue()), true);
    }

    public String BeautifyRecognize(AssetVector assetVector, ScanTaskConfig scanTaskConfig, StringStringMap stringStringMap, ScanBeautifyDelegate scanBeautifyDelegate) {
        return ILAMaterialSDKJNI.ITMScan_BeautifyRecognize(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector, ScanTaskConfig.getCPtr(scanTaskConfig), scanTaskConfig, StringStringMap.getCPtr(stringStringMap), stringStringMap, ScanBeautifyDelegate.getCPtr(scanBeautifyDelegate), scanBeautifyDelegate);
    }

    public String CVRecognize(AssetVector assetVector, ScanTaskConfig scanTaskConfig, ScanProgressDelegate scanProgressDelegate, ScanFinishDelegate scanFinishDelegate) {
        return ILAMaterialSDKJNI.ITMScan_CVRecognize(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector, ScanTaskConfig.getCPtr(scanTaskConfig), scanTaskConfig, ScanProgressDelegate.getCPtr(scanProgressDelegate), scanProgressDelegate, ScanFinishDelegate.getCPtr(scanFinishDelegate), scanFinishDelegate);
    }
}
