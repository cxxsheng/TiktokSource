package com.ss.android.socialbase.downloader.core.module;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.DownloadModuleChain;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.depend.AbsDownloadForbiddenCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenHandler;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadFileExistException;
import com.ss.android.socialbase.downloader.exception.DownloadMultiSegmentException;
import com.ss.android.socialbase.downloader.exception.DownloadOutOfSpaceException;
import com.ss.android.socialbase.downloader.exception.DownloadPCDNException;
import com.ss.android.socialbase.downloader.exception.DownloadRetryNeedlessException;
import com.ss.android.socialbase.downloader.exception.RetryCheckStatus;
import com.ss.android.socialbase.downloader.impls.AbsDownloadEngine;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes35.dex */
public class DownloadRetryModule extends AbsDownloadModule {
    public DownloadModuleChain mRealDownloadModuleChain;
    public int mRetainRetryTimes;

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        DownloadModuleChain downloadModuleChain = this.mRealDownloadModuleChain;
        if (downloadModuleChain != null) {
            downloadModuleChain.cancel();
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        DownloadModuleChain downloadModuleChain = this.mRealDownloadModuleChain;
        if (downloadModuleChain != null) {
            downloadModuleChain.pause();
        }
    }

    private void updateRetainRetryTimes() {
        if (this.mDownloadInfo.getRetryCount() <= 0) {
            this.mDownloadInfo.setRetryCount(1);
        }
        this.mRetainRetryTimes = this.mDownloadInfo.getRetryCount();
    }

    public void handleDiskSpaceCallback() {
        AbsDownloadEngine downloadEngine;
        if (!checkTaskFinishByUser() && (downloadEngine = DownloadComponentManager.getDownloadEngine()) != null) {
            downloadEngine.restartAsyncWaitingTask(this.mDownloadInfo.getId());
        }
    }

    private void clearCurrentDownloadData() {
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("DownloadRetryModule", downloadInfo, "clearCurrentDownloadData", StringBuilderCache.release(sb));
        }
        try {
            this.mDownloadCache.removeSegments(this.mDownloadInfo.getId());
            DownloadUtils.deleteAllDownloadFiles(this.mDownloadInfo);
            this.mDownloadInfo.resetDataForEtagEndure("");
            this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadRetryModule", "clearCurrentDownloadData", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public DownloadRetryModule(DownloadModuleChain downloadModuleChain) {
        this.mRealDownloadModuleChain = downloadModuleChain;
    }

    private BaseException getTargetException(BaseException baseException) {
        Throwable cause = baseException.getCause();
        if (cause != null) {
            if (cause instanceof BaseException) {
                return (BaseException) cause;
            }
            return new BaseException(1089, cause);
        }
        return baseException;
    }

    private boolean handleDownloadExists(BaseException baseException) {
        if (baseException.getErrorCode() == 1025) {
            this.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_END_RIGHT_NOW;
            return true;
        }
        return false;
    }

    private RetryCheckStatus handleException(BaseException baseException) throws BaseException {
        if (handleSwitchBackupUrl(baseException)) {
            return RetryCheckStatus.CONTINUE;
        }
        if (handleDownloadExists(baseException)) {
            return RetryCheckStatus.RETURN;
        }
        if (canRetry(baseException)) {
            return onRetry(baseException);
        }
        throw getTargetException(baseException);
    }

    private boolean handleSwitchBackupUrl(BaseException baseException) throws BaseException {
        if (baseException.getErrorCode() != 1089) {
            return false;
        }
        int i = this.mRetainRetryTimes;
        if (i > 0) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            int i2 = i - 1;
            this.mRetainRetryTimes = i2;
            downloadInfo.updateCurRetryTime(i2);
            this.mDownloadInfo.setStatus(5);
            return true;
        }
        if (this.mDownloadInfo.trySwitchToNextBackupUrl()) {
            this.mDownloadInfo.setStatus(5);
            int retryCount = this.mDownloadInfo.getRetryCount();
            this.mRetainRetryTimes = retryCount;
            this.mDownloadInfo.updateCurRetryTime(retryCount);
            return true;
        }
        throw getTargetException(baseException);
    }

    private RetryCheckStatus onRetryWithForbidden(BaseException baseException) throws BaseException {
        IDownloadForbiddenHandler forbiddenHandler = this.mDownloadTask.getForbiddenHandler();
        if (forbiddenHandler != null && !this.mDownloadInfo.isForbiddenRetryed()) {
            AbsDownloadForbiddenCallback absDownloadForbiddenCallback = new AbsDownloadForbiddenCallback() { // from class: com.ss.android.socialbase.downloader.core.module.DownloadRetryModule.1
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadForbiddenCallback, com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback
                public void onCallback(List<String> list) {
                    super.onCallback(list);
                    DownloadRetryModule.this.handleForbiddenCallback(list);
                }
            };
            boolean zOnForbidden = forbiddenHandler.onForbidden(absDownloadForbiddenCallback);
            this.mDownloadInfo.setForbiddenRetryed();
            if (zOnForbidden && !absDownloadForbiddenCallback.hasCallback()) {
                this.mStatusHandler.handleWaitingAsyncHandler();
                this.mCommonParams.mRunStatus = RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER;
                return RetryCheckStatus.RETURN;
            }
        } else {
            handleRetryTime(baseException);
        }
        return RetryCheckStatus.CONTINUE;
    }

    public void handleForbiddenCallback(List<String> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            if (this.mCommonParams.mRunStatus == RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                z = true;
            } else {
                z = false;
            }
            downloadInfo.setForbiddenBackupUrls(list, z);
            AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
            if (downloadEngine != null) {
                downloadEngine.restartAsyncWaitingTask(this.mDownloadInfo.getId());
            }
        }
    }

    private boolean canRetry(BaseException baseException) {
        if (DownloadHelper.isInterceptError(baseException)) {
            return false;
        }
        if (baseException instanceof DownloadMultiSegmentException) {
            if (DownloadUtils.isNetworkError(baseException) && this.mRetainRetryTimes < this.mDownloadInfo.getRetryCount()) {
                return false;
            }
            if (DownloadHelper.isResponseCodeError(baseException)) {
                clearCurrentDownloadData();
                return true;
            }
        } else if (baseException instanceof DownloadPCDNException) {
            if (DownloadUtils.isNetworkError(baseException)) {
                return false;
            }
        } else if (this.mCommonParams.mRetryStrategy.canRetry(baseException)) {
            return true;
        }
        if ((this.mRetainRetryTimes <= 0 && !this.mDownloadInfo.hasNextBackupUrl() && (!DownloadHelper.isHttpsError(baseException) || !this.mDownloadInfo.canReplaceHttpForRetry())) || (baseException instanceof DownloadRetryNeedlessException)) {
            return false;
        }
        return true;
    }

    private RetryCheckStatus onRetry(BaseException baseException) throws BaseException {
        if (DownloadHelper.isHttpDataDirtyError(baseException)) {
            clearCurrentDownloadData();
        }
        this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
        if (checkTaskFinishByUser()) {
            return RetryCheckStatus.RETURN;
        }
        if (baseException.getErrorCode() == 1047) {
            RetryCheckStatus retryCheckStatusOnRetryWithForbidden = onRetryWithForbidden(baseException);
            RetryCheckStatus retryCheckStatus = RetryCheckStatus.RETURN;
            if (retryCheckStatusOnRetryWithForbidden == retryCheckStatus) {
                return retryCheckStatus;
            }
        } else if (DownloadUtils.isInsufficientSpaceError(baseException)) {
            RetryCheckStatus retryCheckStatusOnRetryWithInsufficientSpace = onRetryWithInsufficientSpace(baseException);
            RetryCheckStatus retryCheckStatus2 = RetryCheckStatus.RETURN;
            if (retryCheckStatusOnRetryWithInsufficientSpace == retryCheckStatus2) {
                return retryCheckStatus2;
            }
        } else {
            handleRetryTime(baseException);
        }
        this.mStatusHandler.onRetry(baseException);
        return RetryCheckStatus.CONTINUE;
    }

    private RetryCheckStatus onRetryWithInsufficientSpace(BaseException baseException) throws BaseException {
        long totalBytes;
        long avaliableSpaceBytes;
        IDownloadDiskSpaceHandler diskSpaceHandler = this.mDownloadTask.getDiskSpaceHandler();
        if (diskSpaceHandler != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            IDownloadDiskSpaceCallback iDownloadDiskSpaceCallback = new IDownloadDiskSpaceCallback() { // from class: com.ss.android.socialbase.downloader.core.module.DownloadRetryModule.2
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceCallback
                public void onDiskCleaned() {
                    synchronized (DownloadRetryModule.this) {
                        atomicBoolean.set(true);
                        DownloadRetryModule.this.handleDiskSpaceCallback();
                    }
                }
            };
            if (baseException instanceof DownloadOutOfSpaceException) {
                DownloadOutOfSpaceException downloadOutOfSpaceException = (DownloadOutOfSpaceException) baseException;
                avaliableSpaceBytes = downloadOutOfSpaceException.getAvaliableSpaceBytes();
                totalBytes = downloadOutOfSpaceException.getRequiredSpaceBytes();
            } else {
                totalBytes = this.mDownloadInfo.getTotalBytes();
                avaliableSpaceBytes = -1;
            }
            synchronized (this) {
                if (diskSpaceHandler.cleanUpDisk(avaliableSpaceBytes, totalBytes, iDownloadDiskSpaceCallback)) {
                    if (!atomicBoolean.get()) {
                        DownloadCommonParams downloadCommonParams = this.mCommonParams;
                        RunStatus runStatus = downloadCommonParams.mRunStatus;
                        RunStatus runStatus2 = RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        if (runStatus != runStatus2) {
                            downloadCommonParams.mRunStatus = runStatus2;
                            this.mStatusHandler.handleWaitingAsyncHandler();
                        }
                        return RetryCheckStatus.RETURN;
                    }
                    handleRetryTime(baseException);
                    return RetryCheckStatus.CONTINUE;
                }
                if (this.mCommonParams.mRunStatus == RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                    return RetryCheckStatus.RETURN;
                }
                throw baseException;
            }
        }
        throw baseException;
    }

    private void handleRetryTime(BaseException baseException) throws BaseException {
        if (!(baseException instanceof DownloadMultiSegmentException) && !(baseException instanceof DownloadPCDNException)) {
            this.mCommonParams.mFailoverStrategy.handleError(baseException);
            if (this.mCommonParams.mRetryStrategy.canRetry(baseException)) {
                this.mCommonParams.mRetryStrategy.doRetry();
                this.mDownloadInfo.setCurNetworkRetryCount(this.mCommonParams.mRetryStrategy.getTotalRetryCount());
                return;
            }
        }
        if (this.mRetainRetryTimes > 0 && baseException.getErrorCode() != 1070) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            int i = this.mRetainRetryTimes - 1;
            this.mRetainRetryTimes = i;
            downloadInfo.updateCurRetryTime(i);
            return;
        }
        if (this.mDownloadInfo.trySwitchToNextBackupUrl()) {
            int backUpUrlRetryCount = this.mDownloadInfo.getBackUpUrlRetryCount();
            this.mRetainRetryTimes = backUpUrlRetryCount;
            this.mDownloadInfo.updateCurRetryTime(backUpUrlRetryCount);
        } else {
            if ((baseException.getErrorCode() == 1011 || (baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException))) && this.mDownloadInfo.canReplaceHttpForRetry()) {
                int retryCount = this.mDownloadInfo.getRetryCount();
                this.mRetainRetryTimes = retryCount;
                this.mDownloadInfo.updateCurRetryTime(retryCount);
                this.mDownloadInfo.setHttpsToHttpRetryUsed(true);
                return;
            }
            throw new BaseException(baseException.getErrorCode(), String.format(Locale.US, "retry for exception, but current retry time : %s , retry Time %d all used, last error is %s", String.valueOf(this.mRetainRetryTimes), Integer.valueOf(this.mDownloadInfo.getRetryCount()), baseException.getErrorMessage()));
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadRetryModule", this.mDownloadInfo, "proceed", "Run");
        }
        updateRetainRetryTimes();
        do {
            try {
                this.mRealDownloadModuleChain.reset();
                this.mRealDownloadModuleChain.proceed();
                return;
            } catch (DownloadFileExistException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadRetryModule", "pro26", "com/ss/android/socialbase/downloader/exception/DownloadFileExistException", ProfileManager.VERSION);
                DownloadCheckFileExistModule.finishWithFileExist(this.mCommonParams);
                return;
            } catch (BaseException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.co.mod.DownloadRetryModule", "pro26", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                int id = this.mDownloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BaseException:");
                sb.append(e2);
                Logger.taskError("DownloadRetryModule", id, "proceed", StringBuilderCache.release(sb));
                if (checkTaskFinishByUser()) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadRetryModule", "pro26", "java/lang/Throwable", ProfileManager.VERSION);
                int id2 = this.mDownloadInfo.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Throwable:");
                sb2.append(th);
                Logger.taskError("DownloadRetryModule", id2, "proceed", StringBuilderCache.release(sb2));
                if (checkTaskFinishByUser()) {
                    return;
                } else {
                    throw new BaseException(1000, th);
                }
            }
        } while (handleException(e2) != RetryCheckStatus.RETURN);
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void setThrottleNetSpeed(long j, int i) {
        DownloadModuleChain downloadModuleChain = this.mRealDownloadModuleChain;
        if (downloadModuleChain != null) {
            downloadModuleChain.setThrottleNetSpeed(j, i);
        }
    }
}
