package com.ss.android.socialbase.downloader.core.module;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.RunStatus;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class DownloadPrepareModule extends AbsDownloadModule {

    /* renamed from: com.ss.android.socialbase.downloader.core.module.DownloadPrepareModule$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus;

        static {
            int[] iArr = new int[RunStatus.values().length];
            $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus = iArr;
            try {
                iArr[RunStatus.RUN_STATUS_CANCELED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_INTERCEPT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_WAITING_ASYNC_HANDLER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_END_RIGHT_NOW.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_END_FOR_FILE_EXIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[RunStatus.RUN_STATUS_COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void doTaskStatusHandle(BaseException baseException) throws BaseException {
        switch (AnonymousClass1.$SwitchMap$com$ss$android$socialbase$downloader$constants$RunStatus[this.mCommonParams.mRunStatus.ordinal()]) {
            case 1:
                this.mStatusHandler.onCancel();
                break;
            case 2:
                this.mStatusHandler.onPause();
                break;
            case 3:
                this.mStatusHandler.onIntercept();
                break;
            case 4:
                break;
            case 5:
                this.mStatusHandler.onCompleteForFileExist();
                break;
            case 6:
                DownloadStatusHandler downloadStatusHandler = this.mStatusHandler;
                DownloadCommonParams downloadCommonParams = this.mCommonParams;
                downloadStatusHandler.onCompleteForFileExist(downloadCommonParams.mExistTargetFilePath, downloadCommonParams.mExistTargetFileName);
                break;
            case 7:
                this.mStatusHandler.onSaveTempFileSuccess();
                RetryScheduler.getInstance().scheduleRetryWhenHasTaskSucceed();
                break;
            default:
                if (baseException == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown runStatus:");
                    sb.append(this.mCommonParams.mRunStatus);
                    baseException = new BaseException(1092, StringBuilderCache.release(sb));
                }
                this.mStatusHandler.onError(baseException);
                break;
        }
    }

    private void onDownloadTaskEnd(BaseException baseException) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RunStatus: ");
            sb.append(this.mCommonParams.mRunStatus);
            Logger.taskDebug("DownloadPrepareModule", downloadInfo, "onDownloadTaskEnd", StringBuilderCache.release(sb));
        }
        try {
            this.mCommonParams.mDownloadTask.getTimingInfo().beforeOnEndCallbackTime = System.currentTimeMillis();
            DownloadComponentManager.updateCurrentDownloadThreadInfo(this.mCommonParams.mDownloadTask, false);
            doTaskStatusHandle(baseException);
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule", "onDownloadTaskEnd", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            this.mStatusHandler.onError(e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule", "onDownloadTaskEnd", "java/lang/Throwable", ProfileManager.VERSION);
            this.mStatusHandler.onError(new BaseException(1046, th));
        }
        this.mCommonParams.mIsAlive = false;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadPrepareModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (checkTaskFinishByUser()) {
            return;
        }
        iDownloadModuleChain.onDownloadStart();
        try {
            try {
                this.mStatusHandler.handlePrepare();
                iDownloadModuleChain.proceed();
            } finally {
                onDownloadTaskEnd(null);
            }
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule", "pro26", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            onDownloadTaskEnd(e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.DownloadPrepareModule", "pro26", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            onDownloadTaskEnd(new BaseException(1000, th));
        }
    }
}
