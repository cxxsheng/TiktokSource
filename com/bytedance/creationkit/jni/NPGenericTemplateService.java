package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPGenericTemplateService {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void release() {
        NLEPresetJNI.NPGenericTemplateService_release(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGenericTemplateService(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static void clearCache(NPGenericClearType nPGenericClearType) {
        NLEPresetJNI.NPGenericTemplateService_clearCache(nPGenericClearType.swigValue());
    }

    public static long getCPtr(NPGenericTemplateService nPGenericTemplateService) {
        if (nPGenericTemplateService == null) {
            return 0L;
        }
        return nPGenericTemplateService.swigCPtr;
    }

    public static boolean isRecommendAlgorithmReady(ArrayList<String> arrayList) {
        return NLEPresetJNI.NPGenericTemplateService_isRecommendAlgorithmReady(arrayList);
    }

    public void cancelTask(long j) {
        NLEPresetJNI.NPGenericTemplateService_cancelTask__SWIG_1(this.swigCPtr, this, j);
    }

    public NPGenericTemplateService(NPGenericTemplateServiceConfig nPGenericTemplateServiceConfig) {
        this(NLEPresetJNI.new_NPGenericTemplateService(NPGenericTemplateServiceConfig.getCPtr(nPGenericTemplateServiceConfig), nPGenericTemplateServiceConfig), true);
    }

    public void cancelTaskByTemplateModel(NPGenericTemplateInfo nPGenericTemplateInfo) {
        NLEPresetJNI.NPGenericTemplateService_cancelTaskByTemplateModel(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public float getTemplateCanvasRatio(NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_getTemplateCanvasRatio(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public boolean isTemplateReady(NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_isTemplateReady(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public boolean isTemplateUseFaceBeauty(NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_isTemplateUseFaceBeauty(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public void pauseTaskByTemplateModel(NPGenericTemplateInfo nPGenericTemplateInfo) {
        NLEPresetJNI.NPGenericTemplateService_pauseTaskByTemplateModel(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public String resourceDraftFolderForTemplate(NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_resourceDraftFolderForTemplate(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public long templateResourceSize(NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_templateResourceSize(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public NPPreset getSummaryFromTemplateInfo(NPGenericTemplateInfo nPGenericTemplateInfo) {
        long jNPGenericTemplateService_getSummaryFromTemplateInfo = NLEPresetJNI.NPGenericTemplateService_getSummaryFromTemplateInfo(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
        if (jNPGenericTemplateService_getSummaryFromTemplateInfo == 0) {
            return null;
        }
        return new NPPreset(jNPGenericTemplateService_getSummaryFromTemplateInfo, true);
    }

    public NPGenericTemplateService(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void fetchRecommendAlgorithm(ArrayList<String> arrayList, NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback) {
        NLEPresetJNI.NPGenericTemplateService_fetchRecommendAlgorithm(arrayList, NPRecommendAlgorithmFetchCallback.getCPtr(nPRecommendAlgorithmFetchCallback), nPRecommendAlgorithmFetchCallback);
    }

    public void cancelTask(long j, boolean z) {
        NLEPresetJNI.NPGenericTemplateService_cancelTask__SWIG_0(this.swigCPtr, this, j, z);
    }

    public ArrayList<TrackChangeInfo> removeGenericTemplate(String str, NPApplyTarget nPApplyTarget) {
        return NLEPresetJNI.NPGenericTemplateService_removeGenericTemplate(this.swigCPtr, this, str, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget);
    }

    public ArrayList<TrackChangeInfo> removeGenericTemplateWithPreprocess(String str, NPApplyTarget nPApplyTarget) {
        return NLEPresetJNI.NPGenericTemplateService_removeGenericTemplateWithPreprocess(this.swigCPtr, this, str, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget);
    }

    public ArrayList<NPDynamicSlotInfo> getMutableSlotInfos(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo) {
        return NLEPresetJNI.NPGenericTemplateService_getMutableSlotInfos__SWIG_1(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo);
    }

    public long fetchPresetByTemplateInfo(NPGenericTemplateInfo nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback) {
        return NLEPresetJNI.NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_2(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback);
    }

    public ArrayList<NPDynamicSlotInfo> getMutableSlotInfos(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, boolean z) {
        return NLEPresetJNI.NPGenericTemplateService_getMutableSlotInfos__SWIG_0(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, z);
    }

    public ArrayList<NPDynamicSlotInfo> getNPDynamicSlotInfoWithLiveInfo(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, String str) {
        return NLEPresetJNI.NPGenericTemplateService_getNPDynamicSlotInfoWithLiveInfo(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, str);
    }

    public long updateMusicBeats(NPGenericTemplateInfo nPGenericTemplateInfo, NPApplyTarget nPApplyTarget, NPPreprocessParams nPPreprocessParams) {
        return NLEPresetJNI.NPGenericTemplateService_updateMusicBeats(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams);
    }

    public void updateMutableSlotInfo(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, NPDynamicSlotInfo nPDynamicSlotInfo) {
        NLEPresetJNI.NPGenericTemplateService_updateMutableSlotInfo__SWIG_1(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPDynamicSlotInfo.getCPtr(nPDynamicSlotInfo), nPDynamicSlotInfo);
    }

    public long fetchGenericTemplate(NPGenericTemplateInfo nPGenericTemplateInfo, ResourcePriorityStrategy resourcePriorityStrategy, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback) {
        return NLEPresetJNI.NPGenericTemplateService_fetchGenericTemplate__SWIG_2(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, resourcePriorityStrategy.swigValue(), NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback);
    }

    public long fetchPresetByTemplateInfo(NPGenericTemplateInfo nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, NPApplyTarget nPApplyTarget) {
        return NLEPresetJNI.NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_1(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget);
    }

    public NPDynamicSlotInfo getNPDynamicSlotInfo(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, String str) {
        long jNPGenericTemplateService_getNPDynamicSlotInfo = NLEPresetJNI.NPGenericTemplateService_getNPDynamicSlotInfo(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, str);
        if (jNPGenericTemplateService_getNPDynamicSlotInfo == 0) {
            return null;
        }
        return new NPDynamicSlotInfo(jNPGenericTemplateService_getNPDynamicSlotInfo, true);
    }

    public long applyGenericTemplate(NPPreset nPPreset, NPApplyTarget nPApplyTarget, ArrayList<NPFollowShootParam> arrayList, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback) {
        return NLEPresetJNI.NPGenericTemplateService_applyGenericTemplate(this.swigCPtr, this, NPPreset.getCPtr(nPPreset), nPPreset, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, arrayList, NPGenericTemplateApplyCallback.getCPtr(nPGenericTemplateApplyCallback), nPGenericTemplateApplyCallback);
    }

    public long fetchGenericTemplate(NPGenericTemplateInfo nPGenericTemplateInfo, ResourcePriorityStrategy resourcePriorityStrategy, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, NPApplyTarget nPApplyTarget) {
        return NLEPresetJNI.NPGenericTemplateService_fetchGenericTemplate__SWIG_1(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, resourcePriorityStrategy.swigValue(), NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget);
    }

    public long fetchPresetByTemplateInfo(NPGenericTemplateInfo nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, NPApplyTarget nPApplyTarget, NPPreprocessParams nPPreprocessParams) {
        return NLEPresetJNI.NPGenericTemplateService_fetchPresetByTemplateInfo__SWIG_0(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams);
    }

    public boolean isTemplateNeedPreprocess(NPGenericTemplateInfo nPGenericTemplateInfo, NPApplyTarget nPApplyTarget, ArrayList<NPFollowShootParam> arrayList, String str) {
        return NLEPresetJNI.NPGenericTemplateService_isTemplateNeedPreprocess(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, arrayList, str);
    }

    public void updateMutableSlotInfo(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, NPDynamicSlotInfo nPDynamicSlotInfo, boolean z) {
        NLEPresetJNI.NPGenericTemplateService_updateMutableSlotInfo__SWIG_0(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPDynamicSlotInfo.getCPtr(nPDynamicSlotInfo), nPDynamicSlotInfo, z);
    }

    public long applyGenericTemplateWithPreprocess(NPGenericTemplateInfo nPGenericTemplateInfo, NPApplyTarget nPApplyTarget, NPPreprocessParams nPPreprocessParams, ArrayList<NPFollowShootParam> arrayList, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback) {
        return NLEPresetJNI.NPGenericTemplateService_applyGenericTemplateWithPreprocess(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams, arrayList, NPGenericTemplateApplyCallback.getCPtr(nPGenericTemplateApplyCallback), nPGenericTemplateApplyCallback);
    }

    public long fetchGenericTemplate(NPGenericTemplateInfo nPGenericTemplateInfo, ResourcePriorityStrategy resourcePriorityStrategy, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback, NPApplyTarget nPApplyTarget, NPPreprocessParams nPPreprocessParams) {
        return NLEPresetJNI.NPGenericTemplateService_fetchGenericTemplate__SWIG_0(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, resourcePriorityStrategy.swigValue(), NPGenericTemplatePresetProcessCallback.getCPtr(nPGenericTemplatePresetProcessCallback), nPGenericTemplatePresetProcessCallback, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams);
    }

    public long updateMutableSlotInfoWithPreProcess(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList<NPDynamicSlotInfo> arrayList, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, NPPreprocessParams nPPreprocessParams) {
        return NLEPresetJNI.NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_2(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, arrayList, NPGenericTemplatePreProcessCallback.getCPtr(nPGenericTemplatePreProcessCallback), nPGenericTemplatePreProcessCallback, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams);
    }

    public long preprocessGenericTemplate(NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList<NPMaterial> arrayList, ArrayList<NPFollowShootParam> arrayList2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback, String str, boolean z) {
        return NLEPresetJNI.NPGenericTemplateService_preprocessGenericTemplate(this.swigCPtr, this, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, arrayList, arrayList2, NPGenericTemplatePreprocessMaterialCallback.getCPtr(nPGenericTemplatePreprocessMaterialCallback), nPGenericTemplatePreprocessMaterialCallback, str, z);
    }

    public long updateMutableSlotInfoWithPreProcess(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList<NPDynamicSlotInfo> arrayList, NPPreprocessParams nPPreprocessParams, boolean z, boolean z2) {
        return NLEPresetJNI.NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_0(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, arrayList, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams, z, z2);
    }

    public long updateMutableSlotInfoWithPreProcess(NPApplyTarget nPApplyTarget, NPGenericTemplateInfo nPGenericTemplateInfo, ArrayList<NPDynamicSlotInfo> arrayList, NPGenericTemplatePreProcessCallback nPGenericTemplatePreProcessCallback, NPPreprocessParams nPPreprocessParams, boolean z) {
        return NLEPresetJNI.NPGenericTemplateService_updateMutableSlotInfoWithPreProcess__SWIG_1(this.swigCPtr, this, NPApplyTarget.getCPtr(nPApplyTarget), nPApplyTarget, NPGenericTemplateInfo.getCPtr(nPGenericTemplateInfo), nPGenericTemplateInfo, arrayList, NPGenericTemplatePreProcessCallback.getCPtr(nPGenericTemplatePreProcessCallback), nPGenericTemplatePreProcessCallback, NPPreprocessParams.getCPtr(nPPreprocessParams), nPPreprocessParams, z);
    }
}
