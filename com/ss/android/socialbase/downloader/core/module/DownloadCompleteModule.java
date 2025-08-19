package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.depend.ITempFileSaveCompleteCallback;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.File;

/* loaded from: classes35.dex */
public class DownloadCompleteModule extends AbsDownloadModule {
    public BaseException mException;
    public String mMd5;

    private boolean isFinishStatus() {
        RunStatus runStatus;
        if (!checkTaskFinishByUser() && (runStatus = this.mCommonParams.mRunStatus) != RunStatus.RUN_STATUS_INTERCEPT && runStatus != RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER && runStatus != RunStatus.RUN_STATUS_END_RIGHT_NOW && runStatus != RunStatus.RUN_STATUS_END_FOR_FILE_EXIST) {
            return false;
        }
        return true;
    }

    private void checkCompleted() throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCompleteModule", this.mDownloadInfo, "checkCompleted", "Run");
        }
        this.mException = null;
        if (this.mDownloadInfo.isChunked()) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            downloadInfo.setTotalBytes(downloadInfo.getCurBytes());
        }
        this.mDownloadInfo.setFirstDownload(false);
        if (!this.mDownloadInfo.isIgnoreDataVerify() && this.mDownloadInfo.getCurBytes() != this.mDownloadInfo.getTotalBytes()) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("DownloadCompleteModule", this.mDownloadInfo, "checkCompleted", "Error curBytes != totalBytes");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current bytes is not equals to total bytes, curBytes:");
            sb.append(this.mDownloadInfo.getCurBytes());
            sb.append(" totalBytes:");
            sb.append(this.mDownloadInfo.getTotalBytes());
            this.mException = new BaseException(1027, StringBuilderCache.release(sb));
        } else if (this.mDownloadInfo.getCurBytes() <= 0) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("DownloadCompleteModule", this.mDownloadInfo, "checkCompleted", "Error curBytes <=0");
            }
            this.mException = new BaseException(1026, "curBytes <= 0");
        } else if (!this.mDownloadInfo.isIgnoreDataVerify() && this.mDownloadInfo.getTotalBytes() <= 0) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("DownloadCompleteModule", this.mDownloadInfo, "checkCompleted", "Error totalBytes <=0");
            }
            this.mException = new BaseException(1044, "TotalBytes <= 0");
        } else {
            this.mMd5 = null;
            if (this.mSetting.optInt("enable_replace_external_path") > 0 && TextUtils.isEmpty(this.mDownloadInfo.getMd5())) {
                this.mMd5 = TTMd5.md5(new File(this.mDownloadInfo.getTempPath(), this.mDownloadInfo.getTempName()));
            }
            DownloadHelper.saveFileAsTargetName(this.mDownloadInfo, this.mDownloadTask.getMonitorDepend(), new ITempFileSaveCompleteCallback() { // from class: com.ss.android.socialbase.downloader.core.module.DownloadCompleteModule.1
                @Override // com.ss.android.socialbase.downloader.depend.ITempFileSaveCompleteCallback
                public void onSameTaskSave() {
                    DownloadCompleteModule downloadCompleteModule = DownloadCompleteModule.this;
                    downloadCompleteModule.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER;
                    if (Logger.debugScene(downloadCompleteModule.mDownloadInfo)) {
                        Logger.taskDebug("DownloadCompleteModule", DownloadCompleteModule.this.mDownloadInfo, "onSameTaskSave", "Same task save");
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.ITempFileSaveCompleteCallback
                public void onSuccess() {
                    DownloadCompleteModule downloadCompleteModule = DownloadCompleteModule.this;
                    downloadCompleteModule.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_COMPLETED;
                    if (Logger.debugScene(downloadCompleteModule.mDownloadInfo)) {
                        Logger.taskDebug("DownloadCompleteModule", DownloadCompleteModule.this.mDownloadInfo, "onSuccess", "Save file success");
                    }
                    if (!TextUtils.isEmpty(DownloadCompleteModule.this.mMd5)) {
                        DownloadCompleteModule downloadCompleteModule2 = DownloadCompleteModule.this;
                        downloadCompleteModule2.mDownloadInfo.setMd5(downloadCompleteModule2.mMd5);
                        if (Logger.debugScene(DownloadCompleteModule.this.mDownloadInfo)) {
                            DownloadInfo downloadInfo2 = DownloadCompleteModule.this.mDownloadInfo;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Save file md5:");
                            sb2.append(DownloadCompleteModule.this.mMd5);
                            Logger.taskDebug("DownloadCompleteModule", downloadInfo2, "onSuccess", StringBuilderCache.release(sb2));
                        }
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.ITempFileSaveCompleteCallback
                public void onFailed(BaseException baseException) {
                    DownloadCompleteModule.this.mException = baseException;
                }
            });
        }
        if (this.mException == null) {
            return;
        }
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo2 = this.mDownloadInfo;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Download fail and reset");
            sb2.append(this.mException);
            Logger.taskDebug("DownloadCompleteModule", downloadInfo2, "checkCompleted", StringBuilderCache.release(sb2));
        }
        this.mDownloadInfo.reset();
        this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
        this.mDownloadCache.removeSegments(this.mDownloadInfo.getId());
        DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
        throw this.mException;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCompleteModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (isFinishStatus()) {
            return;
        }
        checkCompleted();
    }
}
