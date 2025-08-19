package com.ss.android.socialbase.downloader.core.module;

import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;

/* loaded from: classes35.dex */
public class DownloadCheckHasAnotherSameTaskModule extends AbsDownloadModule {
    private void checkHasAnotherSameTask() throws BaseException {
        int id = this.mDownloadInfo.getId();
        int downloadId = DownloadComponentManager.getDownloadId(this.mDownloadInfo);
        DownloadInfo downloadInfo = this.mDownloadCache.getDownloadInfo(downloadId);
        if (downloadInfo != null && downloadInfo.getId() != id && downloadInfo.equalsTask(this.mDownloadInfo)) {
            if (!DownloadComponentManager.getDownloadEngine().isDownloading(downloadInfo.getId())) {
                DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
                this.mDownloadCache.removeDownloadTaskData(downloadId);
                if (!downloadInfo.isFileDataValid()) {
                    return;
                }
                this.mDownloadInfo.copyFromCacheData(downloadInfo, false);
                this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
                throw new BaseException(1089, "retry task because id generator changed");
            }
            this.mDownloadCache.removeDownloadTaskData(id);
            throw new BaseException(1025, "another same task is downloading");
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (downloadCommonParams.mDownloadInfo.isFastDownload()) {
            return null;
        }
        super.init(downloadCommonParams);
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCheckHasAnotherSameTaskModule", this.mDownloadInfo, "proceed", "Run");
        }
        checkHasAnotherSameTask();
        iDownloadModuleChain.proceed();
    }
}
