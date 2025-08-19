package com.ss.android.socialbase.downloader.core;

import android.os.Handler;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.module.CheckExternalPublicPathModule;
import com.ss.android.socialbase.downloader.core.module.DownloadBandwidthSamplerModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckFileExistModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckHasAnotherSameTaskModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckPathModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckTaskCanResumedModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckTaskRepetitionModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCheckWifiTaskValidModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import com.ss.android.socialbase.downloader.core.module.DownloadCompleteModule;
import com.ss.android.socialbase.downloader.core.module.DownloadLoadCacheModule;
import com.ss.android.socialbase.downloader.core.module.DownloadMimeTypeInterceptModule;
import com.ss.android.socialbase.downloader.core.module.DownloadPrepareModule;
import com.ss.android.socialbase.downloader.core.module.DownloadRetryModule;
import com.ss.android.socialbase.downloader.core.module.DownloadStartModule;
import com.ss.android.socialbase.downloader.core.module.DownloadTaskInterceptModule;
import com.ss.android.socialbase.downloader.core.module.DownloadUrlInterceptModule;
import com.ss.android.socialbase.downloader.core.module.fast.DownloadFastModule;
import com.ss.android.socialbase.downloader.core.module.multi.DownloadMultiSegmentModule;
import com.ss.android.socialbase.downloader.core.module.normal.DownloadSingleSegmentModule;
import com.ss.android.socialbase.downloader.core.module.pcdn.DownloadPCDNSegmentModule;
import com.ss.android.socialbase.downloader.depend.IDownloadStatusListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler;
import com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy;
import com.ss.android.socialbase.downloader.downloader.NetworkRetryStrategy;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Future;

/* loaded from: classes35.dex */
public class DownloadRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public DownloadCommonParams mCommonParams;
    public DownloadModuleChain mDownloadModuleChain;
    public Future mFuture;

    public Future getFuture() {
        return this.mFuture;
    }

    public DownloadInfo getDownloadInfo() {
        return this.mCommonParams.mDownloadInfo;
    }

    public DownloadTask getDownloadTask() {
        return this.mCommonParams.mDownloadTask;
    }

    public boolean isAlive() {
        return this.mCommonParams.mIsAlive;
    }

    public void prepareDownload() {
        this.mCommonParams.mStatusHandler.onPrepare();
    }

    public int getDownloadId() {
        return this.mCommonParams.mDownloadInfo.getId();
    }

    private void resetStats() {
        this.mCommonParams.mDownloadTask.getTimingInfo().reset();
        this.mCommonParams.mDownloadTask.getThreadInfo().reset();
    }

    public void cancel() {
        if (Logger.debugScene(this.mCommonParams.mDownloadInfo)) {
            Logger.taskDebug("DownloadRunnable", this.mCommonParams.mDownloadInfo, "cancel", "Run");
        }
        this.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_CANCELED;
        this.mDownloadModuleChain.cancel();
        if (!this.mDownloadModuleChain.isStartDownload()) {
            this.mCommonParams.mStatusHandler.onCancel();
            resetStats();
        }
    }

    public void pause() {
        if (Logger.debugScene(this.mCommonParams.mDownloadInfo)) {
            Logger.taskDebug("DownloadRunnable", this.mCommonParams.mDownloadInfo, "pause", "Run");
        }
        this.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_PAUSE;
        this.mDownloadModuleChain.pause();
        if (!this.mDownloadModuleChain.isStartDownload()) {
            this.mCommonParams.mStatusHandler.onPause();
            resetStats();
        }
    }

    private void afterDownload() {
        resetStats();
        if (Logger.debugScene(this.mCommonParams.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mCommonParams.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run Time:");
            sb.append(System.currentTimeMillis() - this.mCommonParams.mDownloadTask.getTimingInfo().threadExecuteTime);
            Logger.taskDebug("DownloadRunnable", downloadInfo, "run", StringBuilderCache.release(sb));
        }
        IDownloadStatusListener downloadStatusListener = DownloadComponentManager.getDownloadStatusListener();
        if (downloadStatusListener != null) {
            downloadStatusListener.onFinish(this.mCommonParams.mDownloadInfo.getStatus());
        }
        try {
            DownloadComponentManager.getDownloadEngine().removeDownloadRunnable(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.DownloadRunnable", "afterDownload", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        this.mCommonParams.mDownloadTask.getTimingInfo().threadExecuteTime = System.currentTimeMillis();
        if (Logger.debugScene(this.mCommonParams.mDownloadInfo)) {
            Logger.taskDebug("DownloadRunnable", this.mCommonParams.mDownloadInfo, "run", "Run");
        }
        Process.setThreadPriority(10);
        DownloadModuleChain downloadModuleChain = new DownloadModuleChain(this.mCommonParams);
        downloadModuleChain.addDownloadModule(new DownloadCheckPathModule());
        downloadModuleChain.addDownloadModule(new DownloadCheckHasAnotherSameTaskModule());
        downloadModuleChain.addDownloadModule(new DownloadCheckWifiTaskValidModule());
        downloadModuleChain.addDownloadModule(new DownloadCheckTaskCanResumedModule());
        downloadModuleChain.addDownloadModule(new DownloadFastModule());
        downloadModuleChain.addDownloadModule(new DownloadMultiSegmentModule());
        downloadModuleChain.addDownloadModule(new DownloadPCDNSegmentModule());
        downloadModuleChain.addDownloadModule(new DownloadSingleSegmentModule());
        downloadModuleChain.addDownloadModule(new DownloadCompleteModule());
        DownloadModuleChain downloadModuleChain2 = this.mDownloadModuleChain;
        downloadModuleChain2.addDownloadModule(new DownloadCheckTaskRepetitionModule());
        downloadModuleChain2.addDownloadModule(new DownloadBandwidthSamplerModule());
        downloadModuleChain2.addDownloadModule(new DownloadPrepareModule());
        downloadModuleChain2.addDownloadModule(new DownloadUrlInterceptModule());
        downloadModuleChain2.addDownloadModule(new DownloadTaskInterceptModule());
        downloadModuleChain2.addDownloadModule(new DownloadLoadCacheModule());
        downloadModuleChain2.addDownloadModule(new DownloadStartModule());
        downloadModuleChain2.addDownloadModule(new CheckExternalPublicPathModule());
        downloadModuleChain2.addDownloadModule(new DownloadMimeTypeInterceptModule());
        downloadModuleChain2.addDownloadModule(new DownloadCheckFileExistModule());
        downloadModuleChain2.addDownloadModule(new DownloadRetryModule(downloadModuleChain));
        try {
            this.mDownloadModuleChain.proceed();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.DownloadRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.mCommonParams.mStatusHandler.onError(new BaseException(1045, th));
        }
        afterDownload();
    }

    public void setFuture(Future future) {
        this.mFuture = future;
    }

    public void setEnableSegmentDownload(boolean z) {
        this.mCommonParams.mEnableSegmentDownload = z;
    }

    public void setThrottleNetSpeed(long j, int i) {
        this.mDownloadModuleChain.setThrottleNetSpeed(j, i);
    }

    public DownloadRunnable(DownloadTask downloadTask, Handler handler) {
        DownloadCommonParams downloadCommonParams = new DownloadCommonParams();
        this.mCommonParams = downloadCommonParams;
        this.mDownloadModuleChain = new DownloadModuleChain(downloadCommonParams);
        DownloadCommonParams downloadCommonParams2 = this.mCommonParams;
        downloadCommonParams2.mDownloadTask = downloadTask;
        downloadCommonParams2.mDownloadInfo = downloadTask.getDownloadInfo();
        this.mCommonParams.mStatusHandler = new DownloadStatusHandler(downloadTask, handler);
        DownloadCommonParams downloadCommonParams3 = this.mCommonParams;
        downloadCommonParams3.mSetting = DownloadSetting.obtain(downloadCommonParams3.mDownloadInfo.getId());
        this.mCommonParams.mDownloadCache = DownloadComponentManager.getDownloadCache();
        DownloadCommonParams downloadCommonParams4 = this.mCommonParams;
        downloadCommonParams4.mRetryStrategy = new NetworkRetryStrategy(downloadCommonParams4.mDownloadInfo);
        DownloadCommonParams downloadCommonParams5 = this.mCommonParams;
        downloadCommonParams5.mFailoverStrategy = new NetworkFailoverStrategy(downloadCommonParams5.mDownloadInfo);
    }
}
