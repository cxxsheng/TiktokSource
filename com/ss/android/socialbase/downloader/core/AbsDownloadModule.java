package com.ss.android.socialbase.downloader.core;

import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public abstract class AbsDownloadModule implements IDownloadModule {
    public DownloadCommonParams mCommonParams;
    public IDownloadCache mDownloadCache;
    public DownloadInfo mDownloadInfo;
    public DownloadTask mDownloadTask;
    public DownloadSetting mSetting;
    public DownloadStatusHandler mStatusHandler;

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void setThrottleNetSpeed(long j, int i) {
    }

    public boolean checkTaskFinishByUser() {
        if (this.mCommonParams.mDownloadInfo.getStatus() == -2) {
            DownloadCommonParams downloadCommonParams = this.mCommonParams;
            RunStatus runStatus = downloadCommonParams.mRunStatus;
            RunStatus runStatus2 = RunStatus.RUN_STATUS_PAUSE;
            if (runStatus != runStatus2) {
                downloadCommonParams.mRunStatus = runStatus2;
            }
            return true;
        }
        if (this.mCommonParams.mDownloadInfo.getStatus() == -4) {
            DownloadCommonParams downloadCommonParams2 = this.mCommonParams;
            RunStatus runStatus3 = downloadCommonParams2.mRunStatus;
            RunStatus runStatus4 = RunStatus.RUN_STATUS_CANCELED;
            if (runStatus3 != runStatus4) {
                downloadCommonParams2.mRunStatus = runStatus4;
            }
            return true;
        }
        RunStatus runStatus5 = this.mCommonParams.mRunStatus;
        if (runStatus5 == RunStatus.RUN_STATUS_CANCELED || runStatus5 == RunStatus.RUN_STATUS_PAUSE) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        this.mCommonParams = downloadCommonParams;
        this.mDownloadCache = downloadCommonParams.mDownloadCache;
        this.mDownloadTask = downloadCommonParams.mDownloadTask;
        this.mDownloadInfo = downloadCommonParams.mDownloadInfo;
        this.mSetting = downloadCommonParams.mSetting;
        this.mStatusHandler = downloadCommonParams.mStatusHandler;
        return this;
    }
}
