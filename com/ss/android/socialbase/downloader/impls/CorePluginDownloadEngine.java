package com.ss.android.socialbase.downloader.impls;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.depend.IDownloadPluginDegradeListener;
import com.ss.android.socialbase.downloader.depend.IDownloadTaskExecuteListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes35.dex */
public class CorePluginDownloadEngine implements IDownloadTaskExecuteListener {
    public int mDegradeTimeout;
    public AbsDownloadEngine mDownloadEngine;
    public Queue<PluginInfo> mDownloadingPluginQueue;
    public Map<Integer, Future> mFutureTaskRecords;
    public AtomicInteger mIndex;
    public Future mMonitorFuture;
    public ThreadPoolExecutor mPluginExecutor;
    public int mPluginPoolSize = getPluginThreadPoolSize();
    public volatile boolean mRegisterTaskListener;
    public ThreadPoolExecutor mSingleOPExecutor;
    public Set<Integer> mStartDownloadId;
    public Queue<PluginInfo> mWaitingPluginQueue;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadTaskExecuteListener
    public void onFinish(DownloadTask downloadTask, int i) {
    }

    public ExecutorService getPluginExecutor() {
        return this.mPluginExecutor;
    }

    public class PluginInfo {
        public DownloadTask mDownloadTask;
        public int mId;
        public int mIndex;
        public int mType;

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mId));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginInfo{type=");
            sb.append(this.mType);
            sb.append(", index=");
            sb.append(this.mIndex);
            sb.append(", id=");
            sb.append(this.mId);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public PluginInfo() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass() && this.mId == ((PluginInfo) obj).mId) {
                return true;
            }
            return false;
        }
    }

    public void stopMonitor() {
        if (!this.mRegisterTaskListener) {
            return;
        }
        this.mRegisterTaskListener = false;
        DownloadComponentManager.unRegisterDownloadTaskExecuteListener(this);
        this.mStartDownloadId.clear();
    }

    private int getPluginDegradeTimeout() {
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("plugin_degrade_backup_timeout_s");
        if (iOptInt <= 0) {
            iOptInt = 30;
        }
        if (Logger.debugScene("morpheus_plugin_download")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Time:");
            sb.append(iOptInt);
            Logger.globalDebug("CorePluginDownloadEngine", "getPluginDegradeTimeout", StringBuilderCache.release(sb));
        }
        return iOptInt;
    }

    private int getPluginThreadPoolSize() {
        int i = 2;
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("plugin_thread_pool_size", 2);
        if (iOptInt > 0) {
            i = iOptInt;
        }
        if (Logger.debugScene("morpheus_plugin_download")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Size:");
            sb.append(i);
            Logger.globalDebug("CorePluginDownloadEngine", "getPluginThreadPoolSize", StringBuilderCache.release(sb));
        }
        return i;
    }

    public CorePluginDownloadEngine() {
        int i = this.mPluginPoolSize;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        int i2 = 1;
        this.mPluginExecutor = new TransmitThreadPoolExecutor(i, i, 15L, timeUnit, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-plugin", true)) { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(final Runnable runnable, final Throwable th) {
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Runnable:");
                    sb.append(runnable);
                    sb.append(" Error:");
                    sb.append(th);
                    Logger.globalDebug("CorePluginDownloadEngine", "afterExecute", StringBuilderCache.release(sb));
                }
                CorePluginDownloadEngine.this.runWithSingleOPExecutor(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (Logger.debug()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Runnable:");
                            sb2.append(runnable);
                            sb2.append(" Error:");
                            sb2.append(th);
                            Logger.globalDebug("CorePluginDownloadEngine", "afterExecute_run", StringBuilderCache.release(sb2));
                        }
                        Iterator<Map.Entry<Integer, Future>> it = CorePluginDownloadEngine.this.mFutureTaskRecords.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<Integer, Future> next = it.next();
                            Future value = next.getValue();
                            if (value != null && value.isDone()) {
                                it.remove();
                                CorePluginDownloadEngine.this.tryDownloadNext(next.getKey().intValue());
                                return;
                            }
                        }
                        CorePluginDownloadEngine corePluginDownloadEngine = CorePluginDownloadEngine.this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Plugin State Error:");
                        sb3.append(CorePluginDownloadEngine.this.mFutureTaskRecords.size());
                        corePluginDownloadEngine.degradeBackupDownloadEngine(StringBuilderCache.release(sb3));
                    }
                });
            }

            {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.CorePluginDownloadEngine$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error1:");
                    sb.append(th);
                    Logger.globalError("CorePluginDownloadEngine", "allowCoreThreadTimeOut", StringBuilderCache.release(sb));
                }
            }
        };
        this.mSingleOPExecutor = new TransmitThreadPoolExecutor(i2, i2, 30L, timeUnit, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-plugin-single", true)) { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.2
            {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.CorePluginDownloadEngine$2", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error2:");
                    sb.append(th);
                    Logger.globalError("CorePluginDownloadEngine", "allowCoreThreadTimeOut", StringBuilderCache.release(sb));
                }
            }
        };
        this.mDownloadEngine = DownloadComponentManager.getDownloadEngine();
        this.mDownloadingPluginQueue = new PriorityQueue(11, new Comparator<PluginInfo>() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.3
            @Override // java.util.Comparator
            public int compare(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
                return CorePluginDownloadEngine.this.compareImpl(pluginInfo, pluginInfo2);
            }
        });
        this.mWaitingPluginQueue = new PriorityQueue(11, new Comparator<PluginInfo>() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.4
            @Override // java.util.Comparator
            public int compare(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
                return CorePluginDownloadEngine.this.compareImpl(pluginInfo2, pluginInfo);
            }
        });
        this.mIndex = new AtomicInteger();
        this.mFutureTaskRecords = new HashMap();
        this.mRegisterTaskListener = false;
        this.mDegradeTimeout = getPluginDegradeTimeout();
        this.mStartDownloadId = new CopyOnWriteArraySet();
    }

    public void runWithSingleOPExecutor(Runnable runnable) {
        this.mSingleOPExecutor.execute(runnable);
    }

    private void doPause(PluginInfo pluginInfo) {
        this.mWaitingPluginQueue.add(pluginInfo);
        this.mDownloadEngine.doPause(pluginInfo.mId, false);
    }

    public void download(final DownloadTask downloadTask) {
        runWithSingleOPExecutor(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                int id = downloadInfo.getId();
                int iOrdinal = downloadInfo.getEnqueueType().ordinal();
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Run type:");
                    sb.append(iOrdinal);
                    sb.append(" Before DownloadingPluginQueueSize:");
                    sb.append(CorePluginDownloadEngine.this.mDownloadingPluginQueue.size());
                    sb.append(" WaitingPluginQueueSize:");
                    sb.append(CorePluginDownloadEngine.this.mWaitingPluginQueue.size());
                    Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb));
                    for (PluginInfo pluginInfo : CorePluginDownloadEngine.this.mDownloadingPluginQueue) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Before DownloadingPlugin:");
                        sb2.append(pluginInfo);
                        Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb2));
                    }
                    for (PluginInfo pluginInfo2 : CorePluginDownloadEngine.this.mWaitingPluginQueue) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Before WaitingPlugin:");
                        sb3.append(pluginInfo2);
                        Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb3));
                    }
                }
                CorePluginDownloadEngine.this.downloadImpl(id, iOrdinal, downloadTask, downloadInfo);
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("After DownloadingPluginQueueSize:");
                    sb4.append(CorePluginDownloadEngine.this.mDownloadingPluginQueue.size());
                    sb4.append(" WaitingPluginQueueSize:");
                    sb4.append(CorePluginDownloadEngine.this.mWaitingPluginQueue.size());
                    Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb4));
                    for (PluginInfo pluginInfo3 : CorePluginDownloadEngine.this.mDownloadingPluginQueue) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("After DownloadingPlugin:");
                        sb5.append(pluginInfo3);
                        Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb5));
                    }
                    for (PluginInfo pluginInfo4 : CorePluginDownloadEngine.this.mWaitingPluginQueue) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("After WaitingPlugin:");
                        sb6.append(pluginInfo4);
                        Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb6));
                    }
                }
            }
        });
    }

    private void doDownload(PluginInfo pluginInfo) {
        this.mDownloadingPluginQueue.add(pluginInfo);
        this.mFutureTaskRecords.put(Integer.valueOf(pluginInfo.mId), this.mDownloadEngine.doDownload(pluginInfo.mDownloadTask));
    }

    public void degradeBackupDownloadEngine(String str) {
        if (PluginDownloadEngine.isBackupEngine()) {
            return;
        }
        IDownloadPluginDegradeListener downloadPluginDegradeListener = PluginDownloadEngine.getDownloadPluginDegradeListener();
        if (downloadPluginDegradeListener != null) {
            downloadPluginDegradeListener.onDegrade(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error:");
        sb.append(str);
        Logger.globalError("CorePluginDownloadEngine", "degradeBackupDownloadEngine", StringBuilderCache.release(sb));
        DownloadMonitorHelper.monitorDownloadOtherError(new Throwable(str));
        PluginDownloadEngine.setBackupEngine(true);
        Logger.globalError("CorePluginDownloadEngine", "degradeBackupDownloadEngine", "Stop Monitor");
        stopMonitor();
    }

    public void tryDownloadNext(int i) {
        Future future;
        PluginInfo pluginInfo = new PluginInfo();
        pluginInfo.mId = i;
        this.mDownloadingPluginQueue.remove(pluginInfo);
        if (this.mDownloadingPluginQueue.size() >= this.mPluginPoolSize) {
            if (Logger.debugScene("morpheus_plugin_download")) {
                Logger.taskDebug("CorePluginDownloadEngine", i, "morpheus_plugin_download", "tryDownloadNext", "DownloadingPluginQueue full", false);
                return;
            }
            return;
        }
        if (this.mWaitingPluginQueue.isEmpty() && this.mDownloadingPluginQueue.isEmpty() && (future = this.mMonitorFuture) != null && future.isDone()) {
            if (Logger.debugScene("morpheus_plugin_download")) {
                Logger.taskDebug("CorePluginDownloadEngine", i, "morpheus_plugin_download", "tryDownloadNext", "Stop Monitor", false);
            }
            stopMonitor();
            return;
        }
        Iterator<PluginInfo> it = this.mWaitingPluginQueue.iterator();
        while (it.hasNext()) {
            PluginInfo next = it.next();
            if (!this.mFutureTaskRecords.containsKey(Integer.valueOf(next.mId))) {
                it.remove();
                if (Logger.debugScene("morpheus_plugin_download")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Remove ");
                    sb.append(i);
                    sb.append(" Try doDownload:");
                    sb.append(next);
                    Logger.taskDebug("CorePluginDownloadEngine", i, "morpheus_plugin_download", "tryDownloadNext", StringBuilderCache.release(sb), false);
                }
                doDownload(next);
                return;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadTaskExecuteListener
    public void onStart(DownloadTask downloadTask, int i) {
        this.mStartDownloadId.add(Integer.valueOf(downloadTask.getDownloadId()));
    }

    private PluginInfo findPlugin(Collection<PluginInfo> collection, int i) {
        for (PluginInfo pluginInfo : collection) {
            if (pluginInfo.mId == i) {
                return pluginInfo;
            }
        }
        return null;
    }

    public int compareImpl(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
        int iCompare = Integer.compare(pluginInfo.mType, pluginInfo2.mType);
        if (iCompare != 0) {
            return iCompare;
        }
        if (pluginInfo.mType == EnqueueType.NEW_ENQUEUE_NORMAL.ordinal()) {
            return Integer.compare(pluginInfo2.mIndex, pluginInfo.mIndex);
        }
        return Integer.compare(pluginInfo.mIndex, pluginInfo2.mIndex);
    }

    private void startMonitor(final int i, int i2) {
        if (Logger.debugScene("morpheus_plugin_download")) {
            Logger.taskDebug("CorePluginDownloadEngine", i, "startMonitor", "Run");
        }
        if (this.mDegradeTimeout > 0 && i2 != EnqueueType.NEW_ENQUEUE_NORMAL.ordinal() && !this.mStartDownloadId.contains(Integer.valueOf(i))) {
            if (Logger.debugScene("morpheus_plugin_download")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Real DegradeTimeout:");
                sb.append(this.mDegradeTimeout);
                Logger.taskDebug("CorePluginDownloadEngine", i, "startMonitor", StringBuilderCache.release(sb));
            }
            Future future = this.mMonitorFuture;
            if (future != null) {
                try {
                    future.cancel(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.CorePluginDownloadEngine", "startMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error:");
                    sb2.append(th);
                    Logger.taskError("CorePluginDownloadEngine", i, "startMonitor", StringBuilderCache.release(sb2));
                }
            }
            if (!this.mRegisterTaskListener) {
                this.mRegisterTaskListener = true;
                DownloadComponentManager.registerDownloadTaskExecuteListener(this);
            }
            final Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (CorePluginDownloadEngine.this.mRegisterTaskListener && !CorePluginDownloadEngine.this.mStartDownloadId.contains(Integer.valueOf(i))) {
                        CorePluginDownloadEngine corePluginDownloadEngine = CorePluginDownloadEngine.this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Start download timeout, Id:");
                        sb3.append(i);
                        corePluginDownloadEngine.degradeBackupDownloadEngine(StringBuilderCache.release(sb3));
                        return;
                    }
                    if (CorePluginDownloadEngine.this.mWaitingPluginQueue.isEmpty() && CorePluginDownloadEngine.this.mDownloadingPluginQueue.isEmpty()) {
                        if (Logger.debugScene("morpheus_plugin_download")) {
                            Logger.taskDebug("CorePluginDownloadEngine", i, "morpheus_plugin_download", "startMonitor_run", "Stop Monitor", false);
                        }
                        CorePluginDownloadEngine.this.stopMonitor();
                    }
                }
            };
            this.mMonitorFuture = DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.CorePluginDownloadEngine.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CorePluginDownloadEngine.this.runWithSingleOPExecutor(runnable);
                }
            }, this.mDegradeTimeout, TimeUnit.SECONDS);
            return;
        }
        if (Logger.debugScene("morpheus_plugin_download")) {
            Logger.taskDebug("CorePluginDownloadEngine", i, "startMonitor", "Return");
        }
    }

    public void downloadImpl(int i, int i2, DownloadTask downloadTask, DownloadInfo downloadInfo) {
        startMonitor(i, i2);
        PluginInfo pluginInfoFindPlugin = findPlugin(this.mDownloadingPluginQueue, i);
        if (pluginInfoFindPlugin != null) {
            if (i2 == EnqueueType.NEW_ENQUEUE_IMMEDIATE.ordinal()) {
                if (pluginInfoFindPlugin.mType == EnqueueType.NEW_ENQUEUE_NORMAL.ordinal()) {
                    pluginInfoFindPlugin.mType = i2;
                } else {
                    pluginInfoFindPlugin.mIndex = this.mIndex.incrementAndGet();
                }
                this.mDownloadingPluginQueue.remove(pluginInfoFindPlugin);
                this.mDownloadingPluginQueue.add(pluginInfoFindPlugin);
                if (Logger.debugScene(downloadInfo)) {
                    Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "In DownloadingQueue reorder");
                    return;
                }
                return;
            }
            return;
        }
        PluginInfo pluginInfoFindPlugin2 = findPlugin(this.mWaitingPluginQueue, i);
        if (this.mDownloadingPluginQueue.size() < this.mPluginPoolSize) {
            if (this.mWaitingPluginQueue.isEmpty() && !this.mFutureTaskRecords.containsKey(Integer.valueOf(downloadTask.getDownloadId()))) {
                PluginInfo pluginInfo = new PluginInfo();
                pluginInfo.mId = i;
                pluginInfo.mType = i2;
                pluginInfo.mIndex = this.mIndex.incrementAndGet();
                pluginInfo.mDownloadTask = downloadTask;
                if (Logger.debugScene(downloadInfo)) {
                    Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "New doDownload");
                }
                doDownload(pluginInfo);
                return;
            }
            if (pluginInfoFindPlugin2 != null) {
                if (i2 == EnqueueType.NEW_ENQUEUE_IMMEDIATE.ordinal()) {
                    if (pluginInfoFindPlugin2.mType == EnqueueType.NEW_ENQUEUE_NORMAL.ordinal()) {
                        pluginInfoFindPlugin2.mType = i2;
                    } else {
                        pluginInfoFindPlugin2.mIndex = this.mIndex.incrementAndGet();
                    }
                    this.mWaitingPluginQueue.remove(pluginInfoFindPlugin2);
                    this.mWaitingPluginQueue.add(pluginInfoFindPlugin2);
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "Update Waiting Queue");
                        return;
                    }
                    return;
                }
                if (!Logger.debugScene(downloadInfo)) {
                    return;
                }
                Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "In Waiting Queue");
                return;
            }
            PluginInfo pluginInfo2 = new PluginInfo();
            pluginInfo2.mId = i;
            pluginInfo2.mType = i2;
            pluginInfo2.mIndex = this.mIndex.incrementAndGet();
            pluginInfo2.mDownloadTask = downloadTask;
            this.mWaitingPluginQueue.add(pluginInfo2);
            return;
        }
        if (pluginInfoFindPlugin2 != null) {
            if (i2 == EnqueueType.NEW_ENQUEUE_NORMAL.ordinal()) {
                if (Logger.debugScene(downloadInfo)) {
                    Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "In WaitingQueue wait");
                    return;
                }
                return;
            }
            pluginInfoFindPlugin2.mType = i2;
            pluginInfoFindPlugin2.mIndex = this.mIndex.incrementAndGet();
            this.mWaitingPluginQueue.remove(pluginInfoFindPlugin2);
            this.mWaitingPluginQueue.add(pluginInfoFindPlugin2);
            PluginInfo pluginInfoPoll = this.mDownloadingPluginQueue.poll();
            if (Logger.debugScene(downloadInfo)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Pause:");
                sb.append(pluginInfoPoll.mId);
                sb.append(" Move WaitingQueue");
                Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", StringBuilderCache.release(sb));
            }
            doPause(pluginInfoPoll);
            return;
        }
        PluginInfo pluginInfo3 = new PluginInfo();
        pluginInfo3.mId = i;
        pluginInfo3.mType = i2;
        pluginInfo3.mIndex = this.mIndex.incrementAndGet();
        pluginInfo3.mDownloadTask = downloadTask;
        if (i2 == EnqueueType.NEW_ENQUEUE_NORMAL.ordinal()) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", "Add WaitingQueue");
            }
            this.mWaitingPluginQueue.add(pluginInfo3);
            return;
        }
        this.mWaitingPluginQueue.add(pluginInfo3);
        PluginInfo pluginInfoPoll2 = this.mDownloadingPluginQueue.poll();
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Pause:");
            sb2.append(pluginInfoPoll2.mId);
            sb2.append(" Add WaitingQueue");
            Logger.taskDebug("CorePluginDownloadEngine", downloadInfo, "downloadImpl", StringBuilderCache.release(sb2));
        }
        doPause(pluginInfoPoll2);
    }
}
