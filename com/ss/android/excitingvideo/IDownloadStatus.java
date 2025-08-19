package com.ss.android.excitingvideo;

import com.ss.android.excitingvideo.model.AdDownloadInfo;

/* loaded from: classes40.dex */
public interface IDownloadStatus {
    void onDownloadStart();

    void onDownloading(AdDownloadInfo adDownloadInfo);

    void onFail(AdDownloadInfo adDownloadInfo);

    void onFinish(AdDownloadInfo adDownloadInfo);

    void onIdle();

    void onInstalled(AdDownloadInfo adDownloadInfo);

    void onPause(AdDownloadInfo adDownloadInfo);
}
