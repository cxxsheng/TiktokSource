package com.ss.android.download.api.download.extend;

import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public interface DownloadCompletedListener {
    void onCanceled(DownloadInfo downloadInfo);

    void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str);

    void onDownloadFinished(DownloadInfo downloadInfo, String str);

    void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig);

    void onInstalled(DownloadInfo downloadInfo, String str);
}
