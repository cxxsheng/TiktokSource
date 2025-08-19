package com.ss.android.socialbase.downloader.core.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;

/* loaded from: classes35.dex */
public class DownloadCheckTaskCanResumedModule extends AbsDownloadModule {
    private void checkTaskCanResume() {
        long curByte = DownloadHelper.getCurByte(this.mDownloadInfo);
        long curBytes = this.mDownloadInfo.getCurBytes();
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Offset:");
            sb.append(curByte);
            sb.append(" curBytes: ");
            sb.append(curBytes);
            Logger.taskDebug("DownloadCheckTaskCanResumedModule", downloadInfo, "checkTaskCanResume", StringBuilderCache.release(sb));
        }
        this.mDownloadInfo.setCurBytes(curByte);
        if (curByte <= 0 && !this.mCommonParams.mNeedCheckIfModified) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("DownloadCheckTaskCanResumedModule", this.mDownloadInfo, "checkTaskCanResume", "deleteAllDownloadFiles");
            }
            this.mDownloadCache.removeSegments(this.mDownloadInfo.getId());
            DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
        }
        if (this.mSetting.optInt("clean_installed_apk") > 0) {
            this.mDownloadInfo.setInstalledTimeStamp(0L);
            this.mDownloadInfo.setHasDoInstallation(false);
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
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCheckTaskCanResumedModule", this.mDownloadInfo, "proceed", "Run");
        }
        checkTaskCanResume();
        iDownloadModuleChain.proceed();
    }
}
