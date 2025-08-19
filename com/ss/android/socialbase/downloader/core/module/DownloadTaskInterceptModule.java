package com.ss.android.socialbase.downloader.core.module;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.logger.Logger;

/* loaded from: classes35.dex */
public class DownloadTaskInterceptModule extends AbsDownloadModule {
    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (!downloadCommonParams.mDownloadInfo.isFastDownload() && downloadCommonParams.mDownloadTask.getInterceptor() != null && !downloadCommonParams.mDownloadInfo.isIgnoreInterceptor()) {
            super.init(downloadCommonParams);
            return this;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadTaskInterceptModule", this.mDownloadInfo, "proceed", "Run");
        }
        try {
            if (this.mDownloadTask.getInterceptor().intercepte()) {
                this.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_INTERCEPT;
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadTaskInterceptModule", "pro26", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        iDownloadModuleChain.proceed();
    }
}
