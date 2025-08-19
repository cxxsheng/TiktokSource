package com.ss.android.socialbase.downloader.impls;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteException;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadCacheSyncStatus;
import com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback;
import com.ss.android.socialbase.downloader.db.SqlDownloadCache;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler;
import com.ss.android.socialbase.downloader.downloader.IDownloadProxy;
import com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.WeakDownloadHandler;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public class DefaultDownloadCache implements IDownloadCache {
    public int bizCloseDBBatchInit;
    public final DownloadCache downloadCache;
    public volatile boolean hasInitSqlDownloadCache;
    public int loadDBWaitTime;
    public boolean mThreadLoadDownloadCacheOnlyOnce;
    public ISqlDownloadCache sqlDownloadCache;
    public volatile boolean unCompleteTaskResumed;
    public WeakDownloadHandler weakHandler;
    public static AtomicBoolean isRunInit = new AtomicBoolean(false);
    public static AtomicBoolean isInitFinish = new AtomicBoolean(false);
    public ThreadLocal<Boolean> mThreadDownloadCacheLoaded = new ThreadLocal<>();
    public WeakDownloadHandler.IHandler IHandler = new WeakDownloadHandler.IHandler() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.1
        @Override // com.ss.android.socialbase.downloader.thread.WeakDownloadHandler.IHandler
        public void handleMsg(Message message) {
            if (message.what == 1) {
                DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            DefaultDownloadCache.this.resumeUnCompleteTask();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.DefaultDownloadCache$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
            }
        }
    };

    public DownloadCache getDownloadCache() {
        return this.downloadCache;
    }

    public ISqlDownloadCache getSqlDownloadCache() {
        return this.sqlDownloadCache;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean isDownloadCacheSyncSuccess() {
        return this.hasInitSqlDownloadCache;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getAllDownloadInfo() {
        return this.downloadCache.getAllDownloadInfo();
    }

    private void newOnDownloadCacheSyncSuccess() {
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        synchronized (downloadEngine) {
            this.hasInitSqlDownloadCache = true;
            downloadEngine.notifyAll();
        }
    }

    public void resumeUnCompleteTaskMayDelayed() {
        this.weakHandler.sendMessageDelayed(this.weakHandler.obtainMessage(1), 4000L);
    }

    public void initFinish() {
        if (!isInitFinish.compareAndSet(false, true)) {
            return;
        }
        onDownloadCacheSyncSuccess();
        resumeUnCompleteTaskMayDelayed();
        DownloadComponentManager.onDownloadCacheSyncCallback(DownloadCacheSyncStatus.SYNC_SUCCESS);
    }

    public void updateDownloadSpInfo() {
        final Context appContext;
        if (!this.hasInitSqlDownloadCache || (appContext = DownloadComponentManager.getAppContext()) == null) {
            return;
        }
        DownloadComponentManager.submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContext, "sp_download_info", 0);
                    HashMap map = new HashMap();
                    List<DownloadInfo> allDownloadInfo = Downloader.getInstance(appContext).getAllDownloadInfo();
                    if (allDownloadInfo != null) {
                        Iterator<DownloadInfo> it = allDownloadInfo.iterator();
                        while (it.hasNext()) {
                            int id = it.next().getId();
                            String string = sharedPreferences.getString(Long.toString(id), "");
                            if (!TextUtils.isEmpty(string)) {
                                map.put(Integer.toString(id), string);
                            }
                        }
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.clear();
                    for (Map.Entry entry : map.entrySet()) {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    editorEdit.apply();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.DefaultDownloadCache$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.globalError("DefaultDownloadCache", "updateDownloadSpInfo", "Error:" + th);
                }
            }
        });
    }

    private void newEnsureDownloadCacheSyncSuccess() {
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        synchronized (downloadEngine) {
            if (!this.hasInitSqlDownloadCache) {
                if (Logger.debug()) {
                    Logger.globalDebug("DefaultDownloadCache", "newEnsureDownloadCacheSyncSuccess", "Waiting start");
                }
                initImmediately();
                waitDBLoad(downloadEngine);
                if (Logger.debug()) {
                    Logger.globalDebug("DefaultDownloadCache", "newEnsureDownloadCacheSyncSuccess", "Waiting end");
                }
            }
        }
    }

    private void onDownloadCacheSyncSuccess() {
        if (Logger.debug()) {
            Logger.globalDebug("DefaultDownloadCache", "onDownloadCacheSyncSuccess", "Run");
        }
        if (this.downloadCache.isActiveLoadDownloadCache()) {
            newOnDownloadCacheSyncSuccess();
            return;
        }
        synchronized (this) {
            this.hasInitSqlDownloadCache = true;
            notifyAll();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void clearData() {
        try {
            this.downloadCache.clearData();
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.DefaultDownloadCache", "cled", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (DownloadHelper.needNotifyDownloaderProcess() && !DownloadUtils.optimizeMultiProcess()) {
            IDownloadProxy iDownloadProxy = DownloadProxy.get(true);
            if (iDownloadProxy != null) {
                iDownloadProxy.clearData();
                return;
            } else {
                this.sqlDownloadCache.clearData();
                return;
            }
        }
        this.sqlDownloadCache.clearData();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void initImmediately() {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run isRunInit:");
            sb.append(isRunInit.get());
            Logger.globalDebug("DefaultDownloadCache", "initImmediately", StringBuilderCache.release(sb));
        }
        init(this.downloadCache instanceof LruDownloadCache);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean ensureDownloadCacheSyncSuccess() {
        ISqlDownloadCache iSqlDownloadCache;
        if (this.hasInitSqlDownloadCache) {
            return true;
        }
        if (this.downloadCache.isActiveLoadDownloadCache()) {
            newEnsureDownloadCacheSyncSuccess();
            return this.hasInitSqlDownloadCache;
        }
        synchronized (this) {
            if (!this.hasInitSqlDownloadCache) {
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Waiting start:");
                    sb.append(this.loadDBWaitTime);
                    Logger.globalDebug("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess", StringBuilderCache.release(sb));
                }
                if (this.bizCloseDBBatchInit > 0 && (iSqlDownloadCache = this.sqlDownloadCache) != null && (iSqlDownloadCache instanceof SqlDownloadCache)) {
                    ((SqlDownloadCache) iSqlDownloadCache).resetNewBatchInit();
                }
                waitDBLoad(this);
                if (Logger.debug()) {
                    Logger.globalDebug("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess", "Waiting end");
                }
            }
        }
        return this.hasInitSqlDownloadCache;
    }

    public void resumeUnCompleteTask() {
        if (!this.hasInitSqlDownloadCache) {
            return;
        }
        if (this.unCompleteTaskResumed) {
            if (Logger.debug()) {
                Logger.globalDebug("DefaultDownloadCache", "resumeUnCompleteTask", "Has resumed, return");
                return;
            }
            return;
        }
        this.unCompleteTaskResumed = true;
        if (!DownloadHelper.isMainProcess() && !DownloadUtils.optimizeMultiProcess()) {
            return;
        }
        IDownloadLaunchHandler downloadLaunchHandler = DownloadComponentManager.getDownloadLaunchHandler();
        List<DownloadInfo> autoResumeList = this.downloadCache.getAutoResumeList();
        if (downloadLaunchHandler != null && autoResumeList != null && !autoResumeList.isEmpty()) {
            downloadLaunchHandler.onLaunchResume(autoResumeList, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultDownloadCache() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.<init>():void");
    }

    private void updateDownloadInfoInDB(DownloadInfo downloadInfo) {
        updateDownloadInfoInDB(downloadInfo, true);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo getDownloadInfo(int i) {
        return this.downloadCache.getDownloadInfo(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfoList(String str) {
        return this.downloadCache.getDownloadInfoList(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByFileExtension(String str) {
        return this.downloadCache.getDownloadInfosByFileExtension(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByMonitorScene(List<String> list) {
        return this.downloadCache.getDownloadInfosByMonitorScene(list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(String str) {
        return this.downloadCache.getSuccessedDownloadInfosWithMimeType(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(String str) {
        return this.downloadCache.getUnCompletedDownloadInfosWithMimeType(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskIntercept(int i) {
        DownloadInfo downloadInfoOnDownloadTaskIntercept = this.downloadCache.OnDownloadTaskIntercept(i);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskIntercept);
        return downloadInfoOnDownloadTaskIntercept;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskPrepare(int i) {
        DownloadInfo downloadInfoOnDownloadTaskPrepare = this.downloadCache.OnDownloadTaskPrepare(i);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskPrepare);
        return downloadInfoOnDownloadTaskPrepare;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskRetry(int i) {
        DownloadInfo downloadInfoOnDownloadTaskRetry = this.downloadCache.OnDownloadTaskRetry(i);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskRetry);
        return downloadInfoOnDownloadTaskRetry;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean cacheExist(int i) {
        if (getDownloadInfo(i) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo onDownloadTaskStart(int i) {
        DownloadInfo downloadInfoOnDownloadTaskStart = this.downloadCache.onDownloadTaskStart(i);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskStart);
        return downloadInfoOnDownloadTaskStart;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void removeSegments(int i) {
        this.downloadCache.removeSegments(i);
        this.sqlDownloadCache.removeSegments(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void syncDownloadInfo(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.downloadCache.updateDownloadInfo(downloadInfo);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean updateDownloadInfo(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        boolean zUpdateDownloadInfo = this.downloadCache.updateDownloadInfo(downloadInfo);
        updateDownloadInfoInDB(downloadInfo);
        return zUpdateDownloadInfo;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void clearMemoryCacheData(double d) {
        try {
            this.downloadCache.clearMemoryCacheData(d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.DefaultDownloadCache", "clearMemoryCacheData", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public Map<Long, Segment> getSegmentMap(int i) {
        Map<Long, Segment> segmentMap = this.downloadCache.getSegmentMap(i);
        if (segmentMap == null || segmentMap.isEmpty()) {
            Map<Long, Segment> segmentMap2 = this.sqlDownloadCache.getSegmentMap(i);
            this.downloadCache.updateSegments(i, segmentMap2);
            return segmentMap2;
        }
        return segmentMap;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<Segment> getSegments(int i) {
        List<Segment> segments = this.downloadCache.getSegments(i);
        if (segments == null || segments.size() == 0) {
            return this.sqlDownloadCache.getSegments(i);
        }
        return segments;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean removeDownloadInfo(int i) {
        IDownloadProxy iDownloadProxy;
        try {
            if (DownloadHelper.needNotifyDownloaderProcess() && !DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
                iDownloadProxy.removeDownloadInfo(i);
            } else {
                this.sqlDownloadCache.removeDownloadInfo(i);
            }
        } catch (SQLiteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.DefaultDownloadCache", "removeDownloadInfo", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return this.downloadCache.removeDownloadInfo(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean removeDownloadTaskData(int i) {
        IDownloadProxy iDownloadProxy;
        if (DownloadHelper.needNotifyDownloaderProcess() && !DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            iDownloadProxy.removeDownloadTaskData(i);
        } else {
            this.sqlDownloadCache.removeDownloadTaskData(i);
        }
        return this.downloadCache.removeDownloadTaskData(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void syncDownloadInfoFromOtherCache(int i) {
        try {
            updateDownloadInfo(this.downloadCache.getDownloadInfo(i));
            if (DownloadHelper.needNotifyDownloaderProcess() && !DownloadUtils.optimizeMultiProcess()) {
                IDownloadProxy iDownloadProxy = DownloadProxy.get(true);
                if (iDownloadProxy != null) {
                    iDownloadProxy.syncDownloadInfoFromOtherCache(i);
                    return;
                } else {
                    this.sqlDownloadCache.syncDownloadInfoFromOtherCache(i);
                    return;
                }
            }
            this.sqlDownloadCache.syncDownloadInfoFromOtherCache(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.DefaultDownloadCache", "syncDownloadInfoFromOtherCache", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void waitDBLoad(Object obj) {
        if (this.mThreadLoadDownloadCacheOnlyOnce) {
            if (this.mThreadDownloadCacheLoaded.get() != null) {
                return;
            } else {
                this.mThreadDownloadCacheLoaded.set(Boolean.TRUE);
            }
        }
        if (Logger.debug()) {
            Logger.globalDebug("DefaultDownloadCache", "waitDBLoad", "Run loadDBWaitTime:" + this.loadDBWaitTime);
        }
        try {
            int i = this.loadDBWaitTime;
            if (i > 0) {
                obj.wait(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.DefaultDownloadCache", "waitDBLoad", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("DefaultDownloadCache", "waitDBLoad", "Error:" + th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void init(boolean z) {
        if (!isRunInit.compareAndSet(false, true)) {
            return;
        }
        if (Logger.debug()) {
            Logger.globalDebug("DefaultDownloadCache", "init", "Run");
        }
        DownloadComponentManager.onDownloadCacheSyncCallback(DownloadCacheSyncStatus.SYNC_START);
        final SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        this.downloadCache.copyDownloadInfoMap(sparseArray);
        this.sqlDownloadCache.init(sparseArray, this.downloadCache.getUnreadDBSet(), this.downloadCache.getAutoResumeList(), this.downloadCache.getMimeTypes(), new SqlCacheLoadCompleteCallback() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.4
            @Override // com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback
            public void callback(boolean z2) {
                if (sparseArray != null) {
                    for (int i = 0; i < sparseArray.size(); i++) {
                        int iKeyAt = sparseArray.keyAt(i);
                        if (iKeyAt != 0) {
                            DefaultDownloadCache.this.downloadCache.addToDownloadCacheInfoMap((DownloadInfo) sparseArray.get(iKeyAt));
                        }
                    }
                }
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Finish:");
                    sb.append(z2);
                    Logger.globalDebug("DefaultDownloadCache", "callback", StringBuilderCache.release(sb));
                }
                if (z2) {
                    DefaultDownloadCache.this.initFinish();
                }
            }
        });
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("init_download_cache_timeout_ms");
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InitTimeout:");
            sb.append(iOptInt);
            Logger.globalDebug("DefaultDownloadCache", "init", StringBuilderCache.release(sb));
        }
        if (iOptInt <= 0) {
            return;
        }
        DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.DefaultDownloadCache.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DefaultDownloadCache.this.initFinish();
            }
        }, iOptInt, TimeUnit.MILLISECONDS);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByFilters(String str, String str2) {
        return this.downloadCache.getDownloadInfosByFilters(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskCancel(int i, long j) {
        DownloadInfo downloadInfoOnDownloadTaskCancel = this.downloadCache.OnDownloadTaskCancel(i, j);
        syncDownloadInfoFromOtherCache(i);
        return downloadInfoOnDownloadTaskCancel;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskCompleted(int i, long j) {
        DownloadInfo downloadInfoOnDownloadTaskCompleted = this.downloadCache.OnDownloadTaskCompleted(i, j);
        syncDownloadInfoFromOtherCache(i);
        return downloadInfoOnDownloadTaskCompleted;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskError(int i, long j) {
        DownloadInfo downloadInfoOnDownloadTaskError = this.downloadCache.OnDownloadTaskError(i, j);
        syncDownloadInfoFromOtherCache(i);
        return downloadInfoOnDownloadTaskError;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskPause(int i, long j) {
        DownloadInfo downloadInfoOnDownloadTaskPause = this.downloadCache.OnDownloadTaskPause(i, j);
        syncDownloadInfoFromOtherCache(i);
        return downloadInfoOnDownloadTaskPause;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskProgress(int i, long j) {
        DownloadInfo downloadInfoOnDownloadTaskProgress = this.downloadCache.OnDownloadTaskProgress(i, j);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskProgress, false);
        return downloadInfoOnDownloadTaskProgress;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean updateSegments(int i, Map<Long, Segment> map) {
        this.downloadCache.updateSegments(i, map);
        this.sqlDownloadCache.updateSegments(i, map);
        return false;
    }

    private void updateDownloadInfoInDB(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (DownloadHelper.needNotifyDownloaderProcess() && !DownloadUtils.optimizeMultiProcess()) {
            if (z) {
                IDownloadProxy iDownloadProxy = DownloadProxy.get(true);
                if (iDownloadProxy != null) {
                    iDownloadProxy.updateDownloadInfo(downloadInfo);
                    return;
                } else {
                    this.sqlDownloadCache.updateDownloadInfo(downloadInfo);
                    return;
                }
            }
            return;
        }
        this.sqlDownloadCache.updateDownloadInfo(downloadInfo);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskConnected(int i, long j, String str, String str2) {
        DownloadInfo downloadInfoOnDownloadTaskConnected = this.downloadCache.OnDownloadTaskConnected(i, j, str, str2);
        updateDownloadInfoInDB(downloadInfoOnDownloadTaskConnected);
        return downloadInfoOnDownloadTaskConnected;
    }
}
