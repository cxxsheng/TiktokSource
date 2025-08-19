package com.bytedance.minigame.nativegame.pipeline;

import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;

/* loaded from: classes4.dex */
public interface StarkPipelineResult {
    void dispatchBackGroundButtonHide();

    void dispatchBackGroundButtonShow();

    void dispatchPackageDownloadError(String str, String str2);

    void dispatchPackageDownloadProgress(String str, int i, long j, long j2);

    void dispatchPackageDownloadStart();

    void dispatchPackageDownloadSuccess(String str, String str2);

    void dispatchPrepareStartUpAssetsError(String str, LaunchSchedulerListener.UCResult uCResult);

    void dispatchPrepareStartUpAssetsReady(StarkLocations starkLocations);

    void dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType prepareMessageType, StarkLocations starkLocations);

    void dispatchPreparingStartUpAssets();
}
