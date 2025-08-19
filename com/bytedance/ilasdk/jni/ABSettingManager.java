package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ABSettingManager {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static void ReleaseInstance() {
        ILAMaterialSDKJNI.ABSettingManager_ReleaseInstance();
    }

    public boolean AlignSmallestResolution() {
        return ILAMaterialSDKJNI.ABSettingManager_AlignSmallestResolution(this.swigCPtr, this);
    }

    public boolean AllTaskPauseReleaseBach() {
        return ILAMaterialSDKJNI.ABSettingManager_AllTaskPauseReleaseBach(this.swigCPtr, this);
    }

    public boolean BeginScanOptimize() {
        return ILAMaterialSDKJNI.ABSettingManager_BeginScanOptimize(this.swigCPtr, this);
    }

    public boolean BugFixAssetScan() {
        return ILAMaterialSDKJNI.ABSettingManager_BugFixAssetScan(this.swigCPtr, this);
    }

    public boolean EnableABReversal() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableABReversal(this.swigCPtr, this);
    }

    public boolean EnableAndroidNewDecoder() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableAndroidNewDecoder(this.swigCPtr, this);
    }

    public boolean EnableC1500() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableC1500(this.swigCPtr, this);
    }

    public boolean EnableClip12830M() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableClip12830M(this.swigCPtr, this);
    }

    public boolean EnableDownloadModelScene() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableDownloadModelScene(this.swigCPtr, this);
    }

    public boolean EnableFaceCluster() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableFaceCluster(this.swigCPtr, this);
    }

    public boolean EnableFindResourceOptimize() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableFindResourceOptimize(this.swigCPtr, this);
    }

    public boolean EnableRERunFace() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableRERunFace(this.swigCPtr, this);
    }

    public boolean EnableRequestSplitTextServerFailedReturnEmptySearchResult() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableRequestSplitTextServerFailedReturnEmptySearchResult(this.swigCPtr, this);
    }

    public boolean EnableSearchAoi() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableSearchAoi(this.swigCPtr, this);
    }

    public boolean EnableTopicFollowCode() {
        return ILAMaterialSDKJNI.ABSettingManager_EnableTopicFollowCode(this.swigCPtr, this);
    }

    public int ExtractMaxFaceLimit() {
        return ILAMaterialSDKJNI.ABSettingManager_ExtractMaxFaceLimit(this.swigCPtr, this);
    }

    public int FaceClusterMaxLimit() {
        return ILAMaterialSDKJNI.ABSettingManager_FaceClusterMaxLimit(this.swigCPtr, this);
    }

    public String GetAICreationFaceJsonSettingString() {
        return ILAMaterialSDKJNI.ABSettingManager_GetAICreationFaceJsonSettingString(this.swigCPtr, this);
    }

    public String GetAIPhotoFaceJsonSettingString() {
        return ILAMaterialSDKJNI.ABSettingManager_GetAIPhotoFaceJsonSettingString(this.swigCPtr, this);
    }

    public String GetFaceClusterFilterJsonString() {
        return ILAMaterialSDKJNI.ABSettingManager_GetFaceClusterFilterJsonString(this.swigCPtr, this);
    }

    public boolean IgnoreCopyVideoToSandBox() {
        return ILAMaterialSDKJNI.ABSettingManager_IgnoreCopyVideoToSandBox(this.swigCPtr, this);
    }

    public int LongitudeLimitSize() {
        return ILAMaterialSDKJNI.ABSettingManager_LongitudeLimitSize(this.swigCPtr, this);
    }

    public boolean PastMemoryV2() {
        return ILAMaterialSDKJNI.ABSettingManager_PastMemoryV2(this.swigCPtr, this);
    }

    public int ScanLimitSize() {
        return ILAMaterialSDKJNI.ABSettingManager_ScanLimitSize(this.swigCPtr, this);
    }

    public boolean ThreadPoolInitOption() {
        return ILAMaterialSDKJNI.ABSettingManager_ThreadPoolInitOption(this.swigCPtr, this);
    }

    public boolean ThreadPoolPriorityOpt() {
        return ILAMaterialSDKJNI.ABSettingManager_ThreadPoolPriorityOpt(this.swigCPtr, this);
    }

    public static ABSettingManager instance() {
        return new ABSettingManager(ILAMaterialSDKJNI.ABSettingManager_instance(), false);
    }

    public StringScanTagVectorMap GetSearchFirstTagMapping() {
        return new StringScanTagVectorMap(ILAMaterialSDKJNI.ABSettingManager_GetSearchFirstTagMapping(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (!this.swigCMemOwn) {
                this.swigCPtr = 0L;
            } else {
                this.swigCMemOwn = false;
                throw new UnsupportedOperationException("C++ destructor does not have public access");
            }
        }
    }

    public static long getCPtr(ABSettingManager aBSettingManager) {
        if (aBSettingManager == null) {
            return 0L;
        }
        return aBSettingManager.swigCPtr;
    }

    public void Delegate(ABSettingDelegate aBSettingDelegate) {
        ILAMaterialSDKJNI.ABSettingManager_Delegate(this.swigCPtr, this, ABSettingDelegate.getCPtr(aBSettingDelegate), aBSettingDelegate);
    }

    public void GetSetting(ValueWrapper valueWrapper) {
        ILAMaterialSDKJNI.ABSettingManager_GetSetting(this.swigCPtr, this, ValueWrapper.getCPtr(valueWrapper), valueWrapper);
    }

    public static long swigRelease(ABSettingManager aBSettingManager) {
        if (aBSettingManager != null) {
            if (aBSettingManager.swigCMemOwn) {
                long j = aBSettingManager.swigCPtr;
                aBSettingManager.swigCMemOwn = false;
                aBSettingManager.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ABSettingManager(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
