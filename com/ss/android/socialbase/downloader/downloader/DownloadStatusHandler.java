package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.AsyncHandleStatus;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadPauseReserveWifiException;
import com.ss.android.socialbase.downloader.impls.AbsDownloadEngine;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadListenerUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes35.dex */
public class DownloadStatusHandler {
    public static final String TAG = "DownloadStatusHandler";
    public IDownloadCache downloadCache;
    public DownloadInfo downloadInfo;
    public IDownloadMonitorDepend downloadMonitorDepend;
    public DownloadTask downloadTask;
    public final boolean fixAnrProcessHandleMsg;
    public final boolean fixSameTaskMonitorReport;
    public boolean forceRefreshProcess;
    public boolean isFastDownload;
    public volatile long lastSyncProgressTime;
    public boolean mRemoveUselessReport;
    public final Handler mainThreadHandler;
    public Map<Integer, IDownloadListener> mainThreadListeners;
    public long minByteIntervalForSyncProgress;
    public int minTimeIntervalForSyncProgress;
    public Map<Integer, IDownloadListener> notificationListeners;
    public long prepareDownloadTime;
    public Map<Integer, IDownloadListener> subThreadListeners;
    public final AtomicLong msgPostDataBuffer = new AtomicLong();
    public boolean hasSyncProgressBefore = false;

    public void onCancel() {
        onStatusChanged(-4, null);
    }

    public void onPrepare() {
        this.prepareDownloadTime = System.currentTimeMillis();
        if (this.downloadInfo.canSkipStatusHandler()) {
            return;
        }
        this.downloadInfo.setStatus(1);
    }

    public void handleWaitingAsyncHandler() {
        this.downloadInfo.setStatus(8);
        this.downloadInfo.setAsyncHandleStatus(AsyncHandleStatus.ASYNC_HANDLE_WAITING);
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        if (downloadEngine != null) {
            downloadEngine.refreshDownloadTaskMap(this.downloadInfo.getId(), this.downloadTask.getHashCodeForSameTask(), 8);
        }
    }

    public void onIntercept() {
        this.downloadInfo.setStatus(-7);
        try {
            this.downloadCache.OnDownloadTaskIntercept(this.downloadInfo.getId());
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "oint", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onStatusChanged(-7, null);
    }

    public void onPause() {
        this.downloadInfo.setStatus(-2);
        try {
            this.downloadCache.OnDownloadTaskPause(this.downloadInfo.getId(), this.downloadInfo.getCurBytes());
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "opau", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onStatusChanged(-2, null);
    }

    private void downloadCompleteProcess() throws BaseException {
        List<IDownloadCompleteHandler> downloadCompleteHandlers = this.downloadTask.getDownloadCompleteHandlers();
        if (!downloadCompleteHandlers.isEmpty()) {
            DownloadInfo downloadInfo = this.downloadInfo;
            onStatusChanged(11, null);
            this.downloadCache.updateDownloadInfo(downloadInfo);
            for (IDownloadCompleteHandler iDownloadCompleteHandler : downloadCompleteHandlers) {
                try {
                    if (iDownloadCompleteHandler.needHandle(downloadInfo)) {
                        iDownloadCompleteHandler.handle(downloadInfo);
                        this.downloadCache.updateDownloadInfo(downloadInfo);
                    }
                } catch (BaseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "downloadCompleteProcess", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "downloadCompleteProcess", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new BaseException(1071, th);
                }
            }
        }
    }

    public void handlePrepare() {
        this.downloadTask.getTimingInfo().beforeOnPrepareTime = System.currentTimeMillis();
        if (!this.downloadInfo.canSkipStatusHandler()) {
            this.downloadCache.OnDownloadTaskPrepare(this.downloadInfo.getId());
            onStatusChanged(1, null);
        }
        long j = this.prepareDownloadTime;
        if (j > 0) {
            try {
                this.downloadInfo.increaseDownloadPrepareTime(j);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "handlePrepare", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.downloadTask.getTimingInfo().afterOnPrepareTime = System.currentTimeMillis();
    }

    public void onCompleteForFileExist() throws BaseException {
        if (this.downloadInfo != null) {
            downloadCompleteProcess();
            if (Logger.debugScene(this.downloadInfo)) {
                Logger.taskDebug(TAG, this.downloadInfo, "onCompleteForFileExist", "Success");
            }
            this.downloadInfo.setSuccessByCache(true);
            onStatusChanged(-3, null);
            this.downloadCache.OnDownloadTaskCompleted(this.downloadInfo.getId(), this.downloadInfo.getTotalBytes());
            this.downloadCache.updateDownloadInfo(this.downloadInfo);
            this.downloadCache.removeSegments(this.downloadInfo.getId());
            return;
        }
        throw new BaseException(1087, "onCompleteForFileExist DownloadInfo is null");
    }

    public void onStart() {
        this.downloadTask.getTimingInfo().beforeOnStartTime = System.currentTimeMillis();
        if (this.downloadInfo.canSkipStatusHandler()) {
            this.downloadInfo.changeSkipStatus();
        } else {
            if (this.downloadInfo.getDownloadStartTimeStamp() <= 0) {
                this.downloadInfo.setDownloadStartTimeStamp(System.currentTimeMillis());
            }
            this.downloadCache.onDownloadTaskStart(this.downloadInfo.getId());
            if (this.downloadInfo.isFirstDownload()) {
                onStatusChanged(6, null);
            }
            onStatusChanged(2, null);
        }
        this.downloadTask.getTimingInfo().afterOnStartTime = System.currentTimeMillis();
    }

    public void onSaveTempFileSuccess() {
        try {
            if (Logger.debugScene(this.downloadInfo)) {
                Logger.taskDebug(TAG, this.downloadInfo, "onSaveTempFileSuccess", "Success");
            }
            try {
                downloadCompleteProcess();
                DownloadInfo downloadInfo = this.downloadInfo;
                if (downloadInfo == null) {
                    onError(new BaseException(1087, "onSaveTempFileSuccess DownloadInfo is null"));
                    return;
                }
                downloadInfo.setFirstSuccess(false);
                this.downloadInfo.setSuccessByCache(false);
                if (this.downloadInfo.getDownloadFinishTimeStamp() <= 0) {
                    this.downloadInfo.setDownloadFinishTimeStamp(System.currentTimeMillis());
                }
                onStatusChanged(-3, null);
                this.downloadCache.OnDownloadTaskCompleted(this.downloadInfo.getId(), this.downloadInfo.getTotalBytes());
                this.downloadCache.removeSegments(this.downloadInfo.getId());
            } catch (BaseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "onSaveTempFileSuccess", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                onError(e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "onSaveTempFileSuccess", "java/lang/Throwable", ProfileManager.VERSION);
            onError(new BaseException(1008, DownloadUtils.getErrorMsgWithTagPrefix(th, "onCompleted")));
        }
    }

    public void onReceiveHeader(List<Pair<String, String>> list) {
        DownloadListenerUtils.notifyReceiveHeader(this.subThreadListeners, this.downloadInfo, list);
    }

    public void onReceiveRequestLog(String str) {
        DownloadListenerUtils.notifyReceiveRequestLog(this.subThreadListeners, this.downloadInfo, str);
    }

    private void handleRetry(BaseException baseException) {
        this.downloadCache.OnDownloadTaskRetry(this.downloadInfo.getId());
        onStatusChanged(5, baseException);
    }

    public void onError(BaseException baseException) {
        this.downloadInfo.setFirstDownload(false);
        handleError(baseException);
    }

    public boolean onProgress(long j) {
        this.msgPostDataBuffer.addAndGet(j);
        this.downloadInfo.increaseCurBytes(j);
        long jUptimeMillis = SystemClock.uptimeMillis();
        return handleProgress(jUptimeMillis, needSyncProgress(jUptimeMillis));
    }

    public void onRetry(BaseException baseException) {
        this.downloadInfo.setFirstDownload(false);
        this.msgPostDataBuffer.set(0L);
        handleRetry(baseException);
    }

    private boolean needSyncProgress(long j) {
        if (!this.hasSyncProgressBefore) {
            this.hasSyncProgressBefore = true;
            return true;
        }
        long j2 = j - this.lastSyncProgressTime;
        if (this.msgPostDataBuffer.get() < this.minByteIntervalForSyncProgress && j2 < this.minTimeIntervalForSyncProgress) {
            return false;
        }
        this.lastSyncProgressTime = j;
        this.msgPostDataBuffer.set(0L);
        return true;
    }

    private BaseException reviseFailedException(BaseException baseException) {
        Context appContext;
        if (DownloadSetting.obtain(this.downloadInfo.getId()).optInt("download_failed_check_net", 1) == 1 && DownloadUtils.isNetworkError(baseException) && (appContext = DownloadComponentManager.getAppContext()) != null && !DownloadUtils.isNetworkConnected(appContext) && !DownloadSetting.getGlobalSettings().optBoolean("disable_check_no_network")) {
            return new BaseException(1049, baseException.getErrorMessage());
        }
        return baseException;
    }

    private void handleError(BaseException baseException) {
        int i;
        String str = TAG;
        int id = this.downloadInfo.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exception:");
        sb.append(baseException);
        Logger.taskError(str, id, "handleError", StringBuilderCache.release(sb));
        if (Logger.debug()) {
            int id2 = this.downloadInfo.getId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception Trace:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            Logger.taskError(str, id2, "handleError", StringBuilderCache.release(sb2));
        }
        if (baseException != null && baseException.getCause() != null && (baseException.getCause() instanceof SQLiteFullException)) {
            try {
                this.downloadCache.removeDownloadTaskData(this.downloadInfo.getId());
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "her", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            try {
                this.downloadCache.OnDownloadTaskError(this.downloadInfo.getId(), this.downloadInfo.getCurBytes());
            } catch (SQLiteException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "her", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                try {
                    this.downloadCache.removeDownloadTaskData(this.downloadInfo.getId());
                } catch (SQLiteException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "her", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        BaseException baseExceptionReviseFailedException = reviseFailedException(baseException);
        this.downloadInfo.setFailedException(baseExceptionReviseFailedException);
        if (baseExceptionReviseFailedException instanceof DownloadPauseReserveWifiException) {
            i = -2;
        } else {
            i = -1;
        }
        onStatusChanged(i, baseExceptionReviseFailedException);
        if (DownloadSetting.obtain(this.downloadInfo.getId()).optInt("retry_schedule", 0) > 0) {
            RetryScheduler.getInstance().tryStartScheduleRetry(this.downloadInfo);
        }
    }

    public void onReceiveData(byte[] bArr, int i) {
        DownloadListenerUtils.notifyReceiveData(this.subThreadListeners, this.downloadInfo, bArr, i);
    }

    private void onStatusChanged(int i, BaseException baseException) {
        if (this.isFastDownload && (i == 1 || i == 6 || i == 2)) {
            return;
        }
        onStatusChanged(i, baseException, true);
    }

    private boolean handleProgress(long j, boolean z) {
        boolean z2 = false;
        if (this.downloadInfo.getCurBytes() == this.downloadInfo.getTotalBytes()) {
            try {
                this.downloadCache.OnDownloadTaskProgress(this.downloadInfo.getId(), this.downloadInfo.getCurBytes());
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "handleProgress", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        if (this.forceRefreshProcess) {
            this.forceRefreshProcess = false;
            this.downloadInfo.setStatus(4);
        }
        if (this.downloadInfo.isNeedPostProgress() && z) {
            z2 = true;
        }
        onStatusChanged(4, null, z2);
        return z;
    }

    public DownloadStatusHandler(DownloadTask downloadTask, Handler handler) {
        boolean z;
        boolean z2;
        this.downloadTask = downloadTask;
        this.downloadInfo = downloadTask.getDownloadInfo();
        this.mainThreadListeners = downloadTask.getDownloadListeners(ListenerType.MAIN);
        this.notificationListeners = downloadTask.getDownloadListeners(ListenerType.NOTIFICATION);
        this.subThreadListeners = downloadTask.getDownloadListeners(ListenerType.SUB);
        this.downloadMonitorDepend = downloadTask.getMonitorDepend();
        this.mainThreadHandler = handler;
        this.downloadCache = DownloadComponentManager.getDownloadCache();
        boolean zIsFastDownload = this.downloadInfo.isFastDownload();
        this.isFastDownload = zIsFastDownload;
        if (zIsFastDownload) {
            IDownloadCache iDownloadCache = this.downloadCache;
            if (iDownloadCache instanceof DefaultDownloadCache) {
                this.downloadCache = ((DefaultDownloadCache) iDownloadCache).getDownloadCache();
            }
        }
        if (DownloadSetting.obtainGlobal().optInt("fix_anr_progress_handle_msg") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.fixAnrProcessHandleMsg = z;
        if (DownloadSetting.obtainGlobal().optInt("fix_same_task_monitor_report") > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.fixSameTaskMonitorReport = z2;
        this.mRemoveUselessReport = DownloadSetting.obtainGlobal().optInt("remove_useless_monitor_report") > 0;
    }

    public void onCompleteForFileExist(String str, String str2) throws BaseException {
        if (Logger.debugScene(this.downloadInfo)) {
            String str3 = TAG;
            DownloadInfo downloadInfo = this.downloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExistTargetFileName:");
            sb.append(str2);
            sb.append(" but curName is ");
            sb.append(this.downloadInfo.getName());
            Logger.taskDebug(str3, downloadInfo, "onCompleteForFileExist", StringBuilderCache.release(sb));
        }
        DownloadHelper.copyFileFromExistFileWithSameName(this.downloadInfo, str, str2);
        downloadCompleteProcess();
        this.downloadInfo.setSuccessByCache(true);
        onStatusChanged(-3, null);
        this.downloadCache.updateDownloadInfo(this.downloadInfo);
    }

    public void onReceiveSegmentData(long j, byte[] bArr, int i) {
        DownloadListenerUtils.notifyReceiveSegmentData(this.subThreadListeners, this.downloadInfo, j, bArr, i);
    }

    private void notifyDownloadTaskStatus(AbsDownloadEngine absDownloadEngine, final int i, final BaseException baseException) {
        final boolean z;
        final DownloadTask downloadTask = absDownloadEngine.getDownloadTask(this.downloadInfo.getId(), this.downloadTask.getHashCodeForSameTask());
        if (downloadTask == null) {
            Logger.taskError(TAG, this.downloadInfo.getId(), "notifyDownloadTaskStatus", "DownloadTask is null");
            return;
        }
        final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            Logger.taskError(TAG, this.downloadInfo.getId(), "notifyDownloadTaskStatus", "DownloadInfo is null");
            return;
        }
        final Map<Integer, IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(ListenerType.MAIN);
        final Map<Integer, IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(ListenerType.NOTIFICATION);
        if (!downloadTask.canShowNotification() && !downloadInfo.isAutoInstallWithoutNotification()) {
            z = false;
        } else {
            z = true;
        }
        this.mainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadListenerUtils.notifyListener(i, downloadListeners, true, downloadInfo, baseException, ListenerType.MAIN, downloadTask);
                DownloadListenerUtils.notifyListener(i, downloadListeners2, z, downloadInfo, baseException, ListenerType.NOTIFICATION, downloadTask);
            }
        });
        absDownloadEngine.refreshDownloadTaskMap(this.downloadInfo.getId(), this.downloadTask.getHashCodeForSameTask(), i);
    }

    public void onFirstConnectionSuccessed(long j, String str, String str2) {
        this.downloadInfo.setTotalBytes(j);
        this.downloadInfo.seteTag(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.downloadInfo.getName())) {
            this.downloadInfo.setName(str2);
        }
        try {
            this.downloadCache.OnDownloadTaskConnected(this.downloadInfo.getId(), j, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadStatusHandler", "onFirstConnectionSuccessed", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onStatusChanged(3, null);
        this.minByteIntervalForSyncProgress = this.downloadInfo.getMinByteIntervalForPostToMainThread(j);
        this.minTimeIntervalForSyncProgress = this.downloadInfo.getMinProgressTimeMsInterval();
        this.forceRefreshProcess = true;
        RetryScheduler.getInstance().scheduleRetryWhenHasTaskConnected();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onStatusChanged(int r13, com.ss.android.socialbase.downloader.exception.BaseException r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler.onStatusChanged(int, com.ss.android.socialbase.downloader.exception.BaseException, boolean):void");
    }
}
