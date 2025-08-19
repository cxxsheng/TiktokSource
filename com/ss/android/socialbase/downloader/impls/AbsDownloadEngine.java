package com.ss.android.socialbase.downloader.impls;

import X.C2319721FkN;
import android.database.sqlite.SQLiteException;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.AsyncHandleStatus;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.core.DownloadRunnable;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.WeakDownloadHandler;
import com.ss.android.socialbase.downloader.utils.DownloadListenerUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes35.dex */
public abstract class AbsDownloadEngine implements WeakDownloadHandler.IHandler, IDownloadEngine {
    public final IDownloadCache downloadCache;
    public boolean fixAnrIsolateEngineAndCache;
    public boolean mFixCancelAnr;
    public final WeakDownloadHandler mainHandler;
    public final SparseArray<DownloadTask> downloadTaskMap = new SparseArray<>();
    public final SparseArray<DownloadTask> successDownloadTaskMap = new SparseArray<>();
    public final SparseArray<DownloadTask> failedDownloadTaskMap = new SparseArray<>();
    public final SparseArray<DownloadTask> waitingAsyncDownloadTaskMap = new SparseArray<>();
    public final SparseArray<SparseArray<DownloadTask>> downloadTaskWithListenerMap = new SparseArray<>();
    public final LruCache<Integer, DownloadTask> pengingTaskCache = new LruCache<>();
    public final LinkedBlockingDeque<DownloadTask> orderedTaskQueue = new LinkedBlockingDeque<>();

    public abstract DownloadRunnable doCancel(int i);

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public abstract Future doDownload(DownloadTask downloadTask);

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public abstract void doPause(int i, boolean z);

    public abstract void doSetThrottleNetSpeed(int i, long j, int i2);

    public abstract List<Integer> getAllAliveDownloadIds();

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public abstract boolean isDownloading(int i);

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean pause(int i) {
        return com_ss_android_socialbase_downloader_impls_AbsDownloadEngine_com_ss_android_ugc_aweme_plugin_mira_PluginServiceLancet_pause(this, i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public abstract void removeDownloadRunnable(DownloadRunnable downloadRunnable);

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized void tryDownload(DownloadTask downloadTask) {
        com_ss_android_socialbase_downloader_impls_AbsDownloadEngine_com_ss_android_ugc_aweme_plugin_mira_PluginServiceLancet_tryDownload(this, downloadTask);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void shutDown() {
        List<Integer> allAliveDownloadIds = getAllAliveDownloadIds();
        if (allAliveDownloadIds == null) {
            return;
        }
        Iterator<Integer> it = allAliveDownloadIds.iterator();
        while (it.hasNext()) {
            pause(it.next().intValue());
        }
    }

    public AbsDownloadEngine() {
        boolean z;
        WeakDownloadHandler weakDownloadHandler = new WeakDownloadHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakDownloadHandler, "AbsDownloadEngine_<init>_mainHandler");
        this.mainHandler = weakDownloadHandler;
        this.downloadCache = DownloadComponentManager.getDownloadCache();
        if (DownloadSetting.obtainGlobal().optInt("fix_anr_isolate_engine_and_cache") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.fixAnrIsolateEngineAndCache = z;
        this.mFixCancelAnr = DownloadSetting.obtainGlobal().optBugFix("fix_callback_deadlock");
    }

    private boolean isPauseReserveOnWifi(DownloadInfo downloadInfo) {
        if (downloadInfo == null || !downloadInfo.statusInPause()) {
            return false;
        }
        return downloadInfo.isPauseReserveOnWifi();
    }

    private synchronized DownloadInfo getDownloadInfoImpl(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask;
        downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo == null && (downloadTask = this.downloadTaskMap.get(i)) != null) {
            downloadInfo = downloadTask.getDownloadInfo();
        }
        return downloadInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isInDownloadTaskPool(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L18
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r1.downloadTaskMap     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L13
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r1.failedDownloadTaskMap     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L18
        L13:
            r0 = 1
            goto L19
        L15:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L18:
            r0 = 0
        L19:
            monitor-exit(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.isInDownloadTaskPool(int):boolean");
    }

    private DownloadTask getDownloadTaskImpl(int i) {
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask == null) {
            DownloadTask downloadTask2 = this.failedDownloadTaskMap.get(i);
            if (downloadTask2 == null) {
                DownloadTask downloadTask3 = this.successDownloadTaskMap.get(i);
                if (downloadTask3 == null) {
                    return this.waitingAsyncDownloadTaskMap.get(i);
                }
                return downloadTask3;
            }
            return downloadTask2;
        }
        return downloadTask;
    }

    private void tryDownloadNextTaskInQueue(int i) {
        DownloadTask first;
        if (this.orderedTaskQueue.isEmpty()) {
            return;
        }
        DownloadTask first2 = this.orderedTaskQueue.getFirst();
        if (first2 != null && first2.getDownloadId() == i) {
            this.orderedTaskQueue.poll();
        }
        if (!this.orderedTaskQueue.isEmpty() && (first = this.orderedTaskQueue.getFirst()) != null) {
            tryDownloadImpl(first);
        }
    }

    public synchronized void com_ss_android_socialbase_downloader_impls_AbsDownloadEngine__tryDownload$___twin___(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            return;
        }
        downloadInfo.setDownloadFromReserveWifi(false);
        if (downloadInfo.getEnqueueType() != EnqueueType.ENQUEUE_NONE) {
            enqueue(downloadTask);
        } else {
            tryDownloadImpl(downloadTask);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public DownloadInfo getDownloadInfo(int i) {
        if (!this.fixAnrIsolateEngineAndCache) {
            return getDownloadInfoImpl(i);
        }
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo == null) {
            synchronized (this) {
                DownloadTask downloadTask = this.downloadTaskMap.get(i);
                if (downloadTask != null) {
                    downloadInfo = downloadTask.getDownloadInfo();
                }
            }
            return downloadInfo;
        }
        return downloadInfo;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = getAllAliveDownloadIds().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = getDownloadInfo(it.next().intValue());
            if (downloadInfo != null && str.equals(downloadInfo.getMimeType())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized boolean restartAsyncWaitingTask(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.waitingAsyncDownloadTaskMap.get(i);
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            if (downloadInfo.canReStartAsyncTask()) {
                tryDownload(downloadTask);
            }
            return true;
        }
        return false;
    }

    private synchronized List<DownloadInfo> getDownloadInfoListImpl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<DownloadInfo> downloadInfoList = this.downloadCache.getDownloadInfoList(str);
        if (downloadInfoList != null && !downloadInfoList.isEmpty()) {
            return downloadInfoList;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.downloadTaskMap.size();
        for (int i = 0; i < size; i++) {
            DownloadTask downloadTaskValueAt = this.downloadTaskMap.valueAt(i);
            if (downloadTaskValueAt != null && downloadTaskValueAt.getDownloadInfo() != null && str.equals(downloadTaskValueAt.getDownloadInfo().getUrl())) {
                arrayList.add(downloadTaskValueAt.getDownloadInfo());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadTask getDownloadTask(int i) {
        DownloadTask downloadTask;
        if (!this.fixAnrIsolateEngineAndCache) {
            return getDownloadTaskImpl(i);
        }
        synchronized (this) {
            downloadTask = this.downloadTaskMap.get(i);
            if (downloadTask == null && (downloadTask = this.failedDownloadTaskMap.get(i)) == null && (downloadTask = this.successDownloadTaskMap.get(i)) == null) {
                downloadTask = this.waitingAsyncDownloadTaskMap.get(i);
            }
        }
        return downloadTask;
    }

    private void tryCacheSameTaskWithListenerHashCode(DownloadTask downloadTask) {
        int hashCodeForSameTask = downloadTask.getHashCodeForSameTask();
        if (hashCodeForSameTask == 0 && (!downloadTask.isAutoSetHashCodeForSameTask() || (hashCodeForSameTask = downloadTask.autoCalAndGetHashCodeForSameTask()) == 0)) {
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.downloadTaskWithListenerMap.get(downloadTask.getDownloadId());
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.downloadTaskWithListenerMap.put(downloadTask.getDownloadId(), sparseArray);
        }
        if (Logger.debugScene(downloadTask.getDownloadInfo())) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Listener hashCode:");
            sb.append(hashCodeForSameTask);
            Logger.taskDebug("AbsDownloadEngine", downloadInfo, "tryCacheSameTaskWithListenerHashCode", StringBuilderCache.release(sb));
        }
        sparseArray.put(hashCodeForSameTask, downloadTask);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized IDownloadFileUriProvider getDownloadFileUriProvider(int i) {
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask != null) {
            return downloadTask.getFileUriProvider();
        }
        DownloadTask downloadTask2 = this.successDownloadTaskMap.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getFileUriProvider();
        }
        DownloadTask downloadTask3 = this.failedDownloadTaskMap.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getFileUriProvider();
        }
        DownloadTask downloadTask4 = this.waitingAsyncDownloadTaskMap.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getFileUriProvider();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public List<DownloadInfo> getDownloadInfoList(String str) {
        ArrayList arrayList;
        if (!this.fixAnrIsolateEngineAndCache) {
            return getDownloadInfoListImpl(str);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<DownloadInfo> downloadInfoList = this.downloadCache.getDownloadInfoList(str);
        if (downloadInfoList != null && !downloadInfoList.isEmpty()) {
            return downloadInfoList;
        }
        synchronized (this) {
            arrayList = new ArrayList();
            int size = this.downloadTaskMap.size();
            for (int i = 0; i < size; i++) {
                DownloadTask downloadTaskValueAt = this.downloadTaskMap.valueAt(i);
                if (downloadTaskValueAt != null && downloadTaskValueAt.getDownloadInfo() != null && str.equals(downloadTaskValueAt.getDownloadInfo().getUrl())) {
                    arrayList.add(downloadTaskValueAt.getDownloadInfo());
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized IDownloadNotificationEventListener getDownloadNotificationEventListener(int i) {
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationEventListener();
        }
        DownloadTask downloadTask2 = this.successDownloadTaskMap.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationEventListener();
        }
        DownloadTask downloadTask3 = this.failedDownloadTaskMap.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationEventListener();
        }
        DownloadTask downloadTask4 = this.waitingAsyncDownloadTaskMap.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationEventListener();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized INotificationClickCallback getNotificationClickCallback(int i) {
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationClickCallback();
        }
        DownloadTask downloadTask2 = this.successDownloadTaskMap.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationClickCallback();
        }
        DownloadTask downloadTask3 = this.failedDownloadTaskMap.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationClickCallback();
        }
        DownloadTask downloadTask4 = this.waitingAsyncDownloadTaskMap.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationClickCallback();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.thread.WeakDownloadHandler.IHandler
    public void handleMsg(Message message) {
        BaseException baseException;
        DownloadTask downloadTask;
        int i = message.arg1;
        int i2 = message.arg2;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Listener hashCode: ");
            sb.append(i2);
            Logger.taskDebug("AbsDownloadEngine", i, "handleMsg", StringBuilderCache.release(sb));
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            baseException = (BaseException) obj;
        } else {
            baseException = null;
        }
        synchronized (this) {
            if (i2 == 0) {
                downloadTask = this.downloadTaskMap.get(i);
            } else {
                SparseArray<DownloadTask> sparseArray = this.downloadTaskWithListenerMap.get(i);
                if (sparseArray != null) {
                    downloadTask = sparseArray.get(i2);
                }
            }
            if (downloadTask != null) {
                notifyDownloadTaskStatus(message.what, baseException, downloadTask);
                refreshDownloadTaskMap(i, i2, message.what);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized boolean restart(int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "restart", StringBuilderCache.release(sb));
        }
        DownloadTask downloadTask = this.failedDownloadTaskMap.get(i);
        if (downloadTask == null) {
            return false;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            downloadInfo.setDownloadFromReserveWifi(false);
        }
        tryDownload(downloadTask);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized void restartAllFailedDownloadTasks(List<String> list) {
        DownloadInfo downloadInfo;
        try {
            boolean zIsWifi = DownloadUtils.isWifi(DownloadComponentManager.getAppContext());
            for (int i = 0; i < this.failedDownloadTaskMap.size(); i++) {
                DownloadTask downloadTask = this.failedDownloadTaskMap.get(this.failedDownloadTaskMap.keyAt(i));
                if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && ((!downloadInfo.isOnlyWifi() || zIsWifi) && (DownloadSetting.obtain(downloadInfo.getId()).optInt("auto_resume", 0) == 1 || (downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()))))) {
                    downloadInfo.setAutoResumed(true);
                    downloadInfo.setShowNotificationForNetworkResumed(true);
                    tryDownload(downloadTask);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "restartAllFailedDownloadTasks", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized void restartAllPauseReserveOnWifiDownloadTasks(List<String> list) {
        DownloadInfo downloadInfo;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "restartAllPauseReserveOnWifiDownloadTasks", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!DownloadUtils.isWifi(DownloadComponentManager.getAppContext())) {
            return;
        }
        for (int i = 0; i < this.downloadTaskMap.size(); i++) {
            DownloadTask downloadTask = this.downloadTaskMap.get(this.downloadTaskMap.keyAt(i));
            if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && isPauseReserveOnWifi(downloadInfo)) {
                downloadInfo.setAutoResumed(true);
                downloadInfo.setShowNotificationForNetworkResumed(true);
                tryDownload(downloadTask);
                downloadInfo.setDownloadFromReserveWifi(true);
                IReserveWifiStatusListener reserveWifiStatusListener = Downloader.getInstance(DownloadComponentManager.getAppContext()).getReserveWifiStatusListener();
                if (reserveWifiStatusListener != null) {
                    reserveWifiStatusListener.onStatusChanged(downloadInfo, 5, 2);
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized boolean resume(int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "resume", StringBuilderCache.release(sb));
        }
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                downloadInfo.setDownloadFromReserveWifi(false);
            }
            tryDownload(downloadTask);
        } else {
            restart(i);
        }
        return true;
    }

    private void enqueue(DownloadTask downloadTask) throws InterruptedException {
        DownloadInfo downloadInfo;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        if (PluginDownloadEngine.isEnabledDownloadPluginOpt(downloadInfo)) {
            PluginDownloadEngine.getInstance().download(downloadTask);
            return;
        }
        try {
            if (this.orderedTaskQueue.isEmpty()) {
                tryDownloadImpl(downloadTask);
                this.orderedTaskQueue.put(downloadTask);
                return;
            }
            if (downloadInfo.getEnqueueType() == EnqueueType.ENQUEUE_TAIL) {
                if (this.orderedTaskQueue.getFirst().getDownloadId() == downloadTask.getDownloadId() && isDownloading(downloadTask.getDownloadId())) {
                    return;
                }
                Iterator<DownloadTask> it = this.orderedTaskQueue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DownloadTask next = it.next();
                    if (next != null && next.getDownloadId() == downloadTask.getDownloadId()) {
                        it.remove();
                        break;
                    }
                }
                this.orderedTaskQueue.put(downloadTask);
                return;
            }
            DownloadTask first = this.orderedTaskQueue.getFirst();
            if (first.getDownloadId() == downloadTask.getDownloadId() && isDownloading(downloadTask.getDownloadId())) {
                return;
            }
            pause(first.getDownloadId());
            tryDownloadImpl(downloadTask);
            if (first.getDownloadId() != downloadTask.getDownloadId()) {
                this.orderedTaskQueue.putFirst(downloadTask);
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "enq", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
    }

    private synchronized boolean pauseImpl(int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "pause", StringBuilderCache.release(sb));
        }
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null && downloadInfo.getStatus() == 11) {
            return false;
        }
        synchronized (this.downloadTaskMap) {
            doPause(i, true);
        }
        if (downloadInfo == null) {
            DownloadTask downloadTask = this.downloadTaskMap.get(i);
            if (downloadTask != null) {
                new DownloadStatusHandler(downloadTask, this.mainHandler).onPause();
                return true;
            }
        } else if (downloadInfo.getStatus() == 1) {
            DownloadTask downloadTask2 = this.downloadTaskMap.get(i);
            if (downloadTask2 != null) {
                new DownloadStatusHandler(downloadTask2, this.mainHandler).onPause();
                return true;
            }
        } else if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
            downloadInfo.setStatus(-2);
            return true;
        }
        return false;
    }

    public boolean com_ss_android_socialbase_downloader_impls_AbsDownloadEngine__pause$___twin___(int i) {
        if (!this.fixAnrIsolateEngineAndCache) {
            return pauseImpl(i);
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "pause", StringBuilderCache.release(sb));
        }
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null && downloadInfo.getStatus() == 11) {
            return false;
        }
        doPause(i, true);
        synchronized (this) {
            if (downloadInfo == null) {
                DownloadTask downloadTask = this.downloadTaskMap.get(i);
                if (downloadTask != null) {
                    new DownloadStatusHandler(downloadTask, this.mainHandler).onPause();
                    return true;
                }
            } else if (downloadInfo.getStatus() == 1) {
                DownloadTask downloadTask2 = this.downloadTaskMap.get(i);
                if (downloadTask2 != null) {
                    new DownloadStatusHandler(downloadTask2, this.mainHandler).onPause();
                    return true;
                }
            } else if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                downloadInfo.setStatus(-2);
                return true;
            }
            return false;
        }
    }

    private void tryDownloadImpl(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        DownloadInfo downloadInfo2;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        if (downloadInfo.isEntityInvalid()) {
            Logger.taskError("AbsDownloadEngine", downloadInfo.getId(), "tryDownload", "entity invalid");
            IDownloadMonitorDepend monitorDepend = downloadTask.getMonitorDepend();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadInfo is Invalid, url is ");
            sb.append(downloadInfo.getUrl());
            sb.append(" name is ");
            sb.append(downloadInfo.getName());
            sb.append(" savePath is ");
            sb.append(downloadInfo.getSavePath());
            DownloadMonitorHelper.monitorSendWithTaskMonitor(monitorDepend, downloadInfo, new BaseException(1003, StringBuilderCache.release(sb)), downloadInfo.getStatus());
            return;
        }
        downloadTask.getTimingInfo().tryDownloadTime = System.currentTimeMillis();
        boolean z = true;
        DownloadComponentManager.updateCurrentDownloadThreadInfo(downloadTask, true);
        int status = 0;
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("no_net_opt", 0) == 1 && !DownloadUtils.isNetworkConnected(DownloadComponentManager.getAppContext()) && !downloadInfo.isFirstDownload() && !DownloadSetting.getGlobalSettings().optBoolean("disable_check_no_network")) {
            new DownloadStatusHandler(downloadTask, this.mainHandler).onError(new BaseException(1049, "network_not_available"));
            return;
        }
        int id = downloadInfo.getId();
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Url: ");
            sb2.append(downloadInfo.getUrl());
            sb2.append(" savePath: ");
            sb2.append(downloadInfo.getSavePath());
            sb2.append(" saveName: ");
            sb2.append(downloadInfo.getName());
            Logger.taskDebug("AbsDownloadEngine", downloadInfo, "tryDownload", StringBuilderCache.release(sb2));
        }
        if (this.failedDownloadTaskMap.get(id) != null) {
            this.failedDownloadTaskMap.remove(id);
        }
        if (this.successDownloadTaskMap.get(id) != null) {
            this.successDownloadTaskMap.remove(id);
        }
        if (this.waitingAsyncDownloadTaskMap.get(id) != null) {
            this.waitingAsyncDownloadTaskMap.remove(id);
        }
        if (isDownloading(id) && !downloadInfo.canReStartAsyncTask()) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug("AbsDownloadEngine", downloadInfo, "tryDownload", "Another task with same id is downloading when tryDownload");
            }
            downloadTask.addListenerToDownloadingSameTask();
            DownloadMonitorHelper.monitorSendWithTaskMonitor(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), downloadInfo.getStatus());
            return;
        }
        if (Logger.debugScene(downloadInfo)) {
            Logger.taskDebug("AbsDownloadEngine", downloadInfo, "tryDownload", "No downloading task");
        }
        if (downloadInfo.canReStartAsyncTask()) {
            downloadInfo.setAsyncHandleStatus(AsyncHandleStatus.ASYNC_HANDLE_RESTART);
        }
        DownloadTask downloadTaskRemove = this.pengingTaskCache.remove(Integer.valueOf(id));
        if (downloadTaskRemove != null) {
            downloadTask.copyListenerFromPendingTask(downloadTaskRemove);
        }
        if ("mime_type_plg".equals(downloadInfo.getMimeType())) {
            downloadTask.getDownloadInfo().safePutToDBJsonData("executor_group", 3);
        }
        DownloadTask downloadTask2 = this.downloadTaskMap.get(id);
        if (downloadTask2 != null && (downloadInfo2 = downloadTask2.getDownloadInfo()) != null) {
            status = downloadInfo2.getStatus();
            if (!DownloadStatus.isDownloading(status)) {
                z = false;
            }
        } else {
            z = false;
        }
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Can add listener ");
            sb3.append(z);
            sb3.append(" , oldTaskStatus is :");
            sb3.append(status);
            Logger.taskDebug("AbsDownloadEngine", downloadInfo, "tryDownload", StringBuilderCache.release(sb3));
        }
        if (z) {
            downloadTask.addListenerToDownloadingSameTask();
            return;
        }
        tryCacheSameTaskWithListenerHashCode(downloadTask);
        this.downloadTaskMap.put(id, downloadTask);
        doDownload(downloadTask);
    }

    public static boolean com_ss_android_socialbase_downloader_impls_AbsDownloadEngine_com_ss_android_ugc_aweme_plugin_mira_PluginServiceLancet_pause(AbsDownloadEngine absDownloadEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseDownloadPlugin: id: ");
        sb.append(i);
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        return absDownloadEngine.com_ss_android_socialbase_downloader_impls_AbsDownloadEngine__pause$___twin___(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized void setDownloadNotificationEventListener(int i, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        DownloadTask downloadTask = this.downloadTaskMap.get(i);
        if (downloadTask != null) {
            downloadTask.setNotificationEventListener(iDownloadNotificationEventListener);
        }
    }

    public static void com_ss_android_socialbase_downloader_impls_AbsDownloadEngine_com_ss_android_ugc_aweme_plugin_mira_PluginServiceLancet_tryDownload(AbsDownloadEngine absDownloadEngine, DownloadTask downloadTask) {
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumeDownloadPlugin: name: ");
            sb.append(downloadInfo.getName());
            sb.append(" id: ");
            sb.append(downloadInfo.getId());
            sb.append(" md5: ");
            sb.append(downloadInfo.getMd5());
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        }
        absDownloadEngine.com_ss_android_socialbase_downloader_impls_AbsDownloadEngine__tryDownload$___twin___(downloadTask);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public DownloadTask getDownloadTask(int i, int i2) {
        DownloadTask downloadTask;
        synchronized (this) {
            if (i2 == 0) {
                downloadTask = this.downloadTaskMap.get(i);
            } else {
                SparseArray<DownloadTask> sparseArray = this.downloadTaskWithListenerMap.get(i);
                if (sparseArray != null) {
                    downloadTask = sparseArray.get(i2);
                } else {
                    downloadTask = null;
                }
            }
        }
        return downloadTask;
    }

    private synchronized boolean cancelImpl(int i, boolean z) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "cancel", StringBuilderCache.release(sb));
        }
        final DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask != null) {
            final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            final Map<Integer, IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(ListenerType.MAIN);
            final Map<Integer, IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(ListenerType.NOTIFICATION);
            this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Map map;
                    Map map2 = downloadListeners;
                    if (map2 != null) {
                        DownloadListenerUtils.notifyCancelListener(downloadTask, downloadInfo, map2, ListenerType.MAIN, AbsDownloadEngine.this.mFixCancelAnr);
                    }
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null && downloadInfo2.canShowNotification() && (map = downloadListeners2) != null) {
                        DownloadListenerUtils.notifyCancelListener(downloadTask, downloadInfo, map, ListenerType.NOTIFICATION, AbsDownloadEngine.this.mFixCancelAnr);
                    }
                }
            });
        }
        DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo2 != null) {
            downloadInfo2.setStatus(-4);
        }
        clearDownloadData(i, z, false);
        return true;
    }

    private void removeTask(int i, int i2) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Listener hashCode: ");
            sb.append(i2);
            Logger.taskDebug("AbsDownloadEngine", i, "removeTask", StringBuilderCache.release(sb));
        }
        if (i2 == 0) {
            this.downloadTaskMap.remove(i);
            this.downloadTaskWithListenerMap.remove(i);
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.downloadTaskWithListenerMap.get(i);
        if (sparseArray != null) {
            sparseArray.remove(i2);
            if (Logger.debug()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("After downloadTaskWithListenerMap removeTask taskArray.size: ");
                sb2.append(sparseArray.size());
                Logger.taskDebug("AbsDownloadEngine", i, "removeTask", StringBuilderCache.release(sb2));
            }
            if (sparseArray.size() != 0) {
                return;
            }
            this.downloadTaskMap.remove(i);
            this.downloadTaskWithListenerMap.remove(i);
            return;
        }
        this.downloadTaskMap.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetDownloadDataInSubThread(int i, boolean z) {
        if (!this.fixAnrIsolateEngineAndCache) {
            resetDownloadDataInSubThreadImpl(i, z);
            return;
        }
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                downloadInfo.erase();
            }
            try {
                this.downloadCache.updateDownloadInfo(downloadInfo);
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "resetDownloadDataInSubThread", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            synchronized (this) {
                if (this.failedDownloadTaskMap.get(i) != null) {
                    this.failedDownloadTaskMap.remove(i);
                }
                if (this.successDownloadTaskMap.get(i) != null) {
                    this.successDownloadTaskMap.remove(i);
                }
                this.pengingTaskCache.remove(Integer.valueOf(i));
                DownloadSetting.removeTaskDownloadSetting(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "resetDownloadDataInSubThread", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void resetDownloadDataInSubThreadImpl(int i, boolean z) {
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                downloadInfo.erase();
            }
            try {
                this.downloadCache.updateDownloadInfo(downloadInfo);
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "resetDownloadDataInSubThreadImpl", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (this.failedDownloadTaskMap.get(i) != null) {
                this.failedDownloadTaskMap.remove(i);
            }
            if (this.successDownloadTaskMap.get(i) != null) {
                this.successDownloadTaskMap.remove(i);
            }
            this.pengingTaskCache.remove(Integer.valueOf(i));
            DownloadSetting.removeTaskDownloadSetting(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "resetDownloadDataInSubThreadImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean cancel(int i, boolean z) {
        if (!this.fixAnrIsolateEngineAndCache) {
            return cancelImpl(i, z);
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "cancel", StringBuilderCache.release(sb));
        }
        final DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask != null) {
            final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                downloadInfo.setStatus(-4);
            }
            final Map<Integer, IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(ListenerType.MAIN);
            final Map<Integer, IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(ListenerType.NOTIFICATION);
            this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Map map;
                    Map map2 = downloadListeners;
                    if (map2 != null) {
                        DownloadListenerUtils.notifyCancelListener(downloadTask, downloadInfo, map2, ListenerType.MAIN, AbsDownloadEngine.this.mFixCancelAnr);
                    }
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 != null && downloadInfo2.canShowNotification() && (map = downloadListeners2) != null) {
                        DownloadListenerUtils.notifyCancelListener(downloadTask, downloadInfo, map, ListenerType.NOTIFICATION, AbsDownloadEngine.this.mFixCancelAnr);
                    }
                }
            });
        }
        DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo2 != null) {
            downloadInfo2.setStatus(-4);
        }
        clearDownloadData(i, z, false);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void resetDownloadData(final int i, final boolean z) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteFile:");
            sb.append(z);
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "resetDownloadData", StringBuilderCache.release(sb));
        }
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadNotificationManager.getInstance().cancelNotification(i);
            }
        });
        DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AbsDownloadEngine.this.doCancel(i);
                AbsDownloadEngine.this.resetDownloadDataInSubThread(i, z);
            }
        }, false);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void setThrottleNetSpeed(int i, long j, int i2) {
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null) {
            downloadInfo.setThrottleNetSpeed(j, i2);
        }
        doSetThrottleNetSpeed(i, j, i2);
    }

    private void notifyDownloadTaskStatus(int i, BaseException baseException, DownloadTask downloadTask) {
        boolean z;
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo == null) {
                Logger.globalError("AbsDownloadEngine", "notifyDownloadTaskStatus", "DownloadInfo is null\"");
                return;
            }
            ListenerType listenerType = ListenerType.MAIN;
            Map<Integer, IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(listenerType);
            ListenerType listenerType2 = ListenerType.NOTIFICATION;
            Map<Integer, IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(listenerType2);
            if (!downloadTask.canShowNotification() && !downloadInfo.isAutoInstallWithoutNotification()) {
                z = false;
            } else {
                z = true;
            }
            DownloadListenerUtils.notifyListener(i, downloadListeners, true, downloadInfo, baseException, listenerType, downloadTask);
            DownloadListenerUtils.notifyListener(i, downloadListeners2, z, downloadInfo, baseException, listenerType2, downloadTask);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void clearDownloadData(final int i, final boolean z, final boolean z2) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteFile:");
            sb.append(z);
            sb.append(" deleteFileIgnoreSecurity:");
            sb.append(z2);
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("AbsDownloadEngine", i, "clearDownloadData", StringBuilderCache.release(sb));
        }
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadNotificationManager.getInstance().cancelNotification(i);
            }
        });
        DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadTask downloadTask;
                if (AbsDownloadEngine.this.doCancel(i) == null && (downloadTask = AbsDownloadEngine.this.getDownloadTask(i)) != null) {
                    DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                    ListenerType listenerType = ListenerType.SUB;
                    Map<Integer, IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(listenerType);
                    if (downloadListeners != null) {
                        DownloadListenerUtils.notifyCancelListener(downloadTask, downloadInfo, downloadListeners, listenerType, AbsDownloadEngine.this.mFixCancelAnr);
                    }
                }
                AbsDownloadEngine.this.clearDownloadDataInSubThread(i, z, z2);
            }
        }, false);
    }

    private synchronized void clearDownloadDataInSubThreadImpl(int i, boolean z, boolean z2) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteFile:");
            sb.append(z);
            sb.append(" deleteFileIgnoreSecurity:");
            sb.append(z2);
            Logger.taskDebug("AbsDownloadEngine", i, "clearDownloadDataInSubThread", StringBuilderCache.release(sb));
        }
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                if (z) {
                    if (z2) {
                        new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName(), false, false).delete();
                    }
                    DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                } else {
                    DownloadUtils.deleteFile(downloadInfo.getTempPath(), downloadInfo.getTempName());
                }
                downloadInfo.erase();
            }
            try {
                this.downloadCache.removeDownloadTaskData(i);
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "clearDownloadDataInSubThreadImpl", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            refreshDownloadTaskMap(i, 0, -4);
            if (this.failedDownloadTaskMap.get(i) != null) {
                this.failedDownloadTaskMap.remove(i);
            }
            if (this.successDownloadTaskMap.get(i) != null) {
                this.successDownloadTaskMap.remove(i);
            }
            this.pengingTaskCache.remove(Integer.valueOf(i));
            DownloadSetting.removeTaskDownloadSetting(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "clearDownloadDataInSubThreadImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void clearDownloadDataInSubThread(int i, boolean z, boolean z2) {
        if (!this.fixAnrIsolateEngineAndCache) {
            clearDownloadDataInSubThreadImpl(i, z, z2);
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteFile:");
            sb.append(z);
            sb.append(" deleteFileIgnoreSecurity:");
            sb.append(z2);
            Logger.taskDebug("AbsDownloadEngine", i, "clearDownloadDataInSubThread", StringBuilderCache.release(sb));
        }
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                if (z) {
                    if (z2) {
                        new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName(), false, false).delete();
                    }
                    DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                } else {
                    DownloadUtils.deleteFile(downloadInfo.getTempPath(), downloadInfo.getTempName());
                }
                downloadInfo.erase();
            }
            try {
                this.downloadCache.removeDownloadTaskData(i);
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "clearDownloadDataInSubThread", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            synchronized (this) {
                refreshDownloadTaskMap(i, 0, -4);
                if (this.failedDownloadTaskMap.get(i) != null) {
                    this.failedDownloadTaskMap.remove(i);
                }
                if (this.successDownloadTaskMap.get(i) != null) {
                    this.successDownloadTaskMap.remove(i);
                }
                this.pengingTaskCache.remove(Integer.valueOf(i));
                DownloadSetting.removeTaskDownloadSetting(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.AbsDownloadEngine", "clearDownloadDataInSubThread", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void refreshDownloadTaskMap(int i, int i2, int i3) {
        if (i3 != -7) {
            if (i3 != -6) {
                if (i3 != -4) {
                    if (i3 != -3) {
                        if (i3 != -1) {
                            if (i3 == 8) {
                                synchronized (this) {
                                    DownloadTask downloadTask = this.downloadTaskMap.get(i);
                                    if (downloadTask != null && this.waitingAsyncDownloadTaskMap.get(i) == null) {
                                        this.waitingAsyncDownloadTaskMap.put(i, downloadTask);
                                    }
                                    tryDownloadNextTaskInQueue(i);
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        synchronized (this) {
                            this.successDownloadTaskMap.put(i, this.downloadTaskMap.get(i));
                            removeTask(i, i2);
                            tryDownloadNextTaskInQueue(i);
                        }
                        return;
                    }
                } else {
                    synchronized (this) {
                        removeTask(i, i2);
                        tryDownloadNextTaskInQueue(i);
                    }
                    return;
                }
            } else {
                synchronized (this) {
                    this.successDownloadTaskMap.put(i, this.downloadTaskMap.get(i));
                    removeTask(i, i2);
                }
                return;
            }
        }
        synchronized (this) {
            DownloadTask downloadTask2 = this.downloadTaskMap.get(i);
            if (downloadTask2 != null) {
                if (this.failedDownloadTaskMap.get(i) == null) {
                    this.failedDownloadTaskMap.put(i, downloadTask2);
                }
                removeTask(i, i2);
            }
            tryDownloadNextTaskInQueue(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void addDownloadListener(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        addDownloadListener(i, i2, iDownloadListener, listenerType, z, true);
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public synchronized void removeDownloadListener(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask != null || (downloadTask = this.pengingTaskCache.get(Integer.valueOf(i))) != null) {
            downloadTask.removeDownloadListener(i2, iDownloadListener, listenerType, z);
        }
    }

    private synchronized void addDownloadListenerImpl(int i, int i2, final IDownloadListener iDownloadListener, final ListenerType listenerType, boolean z, boolean z2) {
        final DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask != null) {
            downloadTask.addDownloadListener(i2, iDownloadListener, listenerType, z);
            final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (z2 && downloadInfo != null && !isDownloading(i) && ((listenerType == ListenerType.MAIN || listenerType == ListenerType.NOTIFICATION) && (listenerType != ListenerType.NOTIFICATION || downloadInfo.canShowNotification()))) {
                this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (iDownloadListener != null) {
                            if (downloadInfo.getStatus() == -3) {
                                iDownloadListener.onSuccessed(downloadInfo);
                                downloadTask.removeCallback(listenerType, iDownloadListener);
                            } else {
                                if (downloadInfo.getStatus() != -1) {
                                    return;
                                }
                                iDownloadListener.onFailed(downloadInfo, new BaseException(1000, "try add listener for failed task"));
                                downloadTask.removeCallback(listenerType, iDownloadListener);
                            }
                        }
                    }
                });
            }
        } else {
            DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo2 != null && downloadInfo2.getStatus() != -3) {
                DownloadTask downloadTask2 = this.pengingTaskCache.get(Integer.valueOf(i));
                if (downloadTask2 == null) {
                    downloadTask2 = new DownloadTask(downloadInfo2);
                    this.pengingTaskCache.put(Integer.valueOf(i), downloadTask2);
                }
                downloadTask2.addDownloadListener(i2, iDownloadListener, listenerType, z);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void addDownloadListener(int i, int i2, final IDownloadListener iDownloadListener, final ListenerType listenerType, boolean z, boolean z2) {
        if (!this.fixAnrIsolateEngineAndCache) {
            addDownloadListenerImpl(i, i2, iDownloadListener, listenerType, z, z2);
            return;
        }
        synchronized (this) {
            final DownloadTask downloadTask = getDownloadTask(i);
            if (downloadTask != null) {
                downloadTask.addDownloadListener(i2, iDownloadListener, listenerType, z);
                final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                if (z2 && downloadInfo != null && !isDownloading(i) && ((listenerType == ListenerType.MAIN || listenerType == ListenerType.NOTIFICATION) && (listenerType != ListenerType.NOTIFICATION || downloadInfo.canShowNotification()))) {
                    final int status = downloadInfo.getStatus();
                    this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener iDownloadListener2 = iDownloadListener;
                            if (iDownloadListener2 != null) {
                                int i3 = status;
                                if (i3 == -3) {
                                    iDownloadListener2.onSuccessed(downloadInfo);
                                    downloadTask.removeCallback(listenerType, iDownloadListener);
                                } else {
                                    if (i3 != -1) {
                                        return;
                                    }
                                    iDownloadListener2.onFailed(downloadInfo, new BaseException(1000, "try add listener for failed task"));
                                    downloadTask.removeCallback(listenerType, iDownloadListener);
                                }
                            }
                        }
                    });
                }
                return;
            }
            DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
            synchronized (this) {
                if (downloadInfo2 != null) {
                    if (downloadInfo2.getStatus() != -3) {
                        DownloadTask downloadTask2 = this.pengingTaskCache.get(Integer.valueOf(i));
                        if (downloadTask2 == null) {
                            downloadTask2 = new DownloadTask(downloadInfo2);
                            this.pengingTaskCache.put(Integer.valueOf(i), downloadTask2);
                        }
                        downloadTask2.addDownloadListener(i2, iDownloadListener, listenerType, z);
                    }
                }
            }
        }
    }
}
