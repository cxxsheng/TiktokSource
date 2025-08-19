package com.ss.android.socialbase.downloader.impls;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;

/* loaded from: classes35.dex */
public abstract class BaseDownloadEngine extends AbsDownloadEngine {
    public abstract void addDownloadListenerImpl(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z, boolean z2);

    public abstract void cancelImpl(int i, boolean z);

    public abstract void pauseImpl(int i);

    public abstract void refreshDownloadTaskMapImpl(int i, int i2, int i3);

    public abstract void restartAllFailedDownloadTasksImpl(List<String> list);

    public abstract void restartAllPauseReserveOnWifiDownloadTasksImpl(List<String> list);

    public abstract void restartAsyncWaitingTaskImpl(int i);

    public abstract void restartImpl(int i);

    public abstract void resumeImpl(int i);

    public abstract void setThrottleNetSpeedImpl(int i, long j, int i2);

    public abstract void tryDownloadImpl(DownloadTask downloadTask);

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void restartAllFailedDownloadTasks(final List<String> list) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.restartAllFailedDownloadTasksImpl(list);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void restartAllPauseReserveOnWifiDownloadTasks(final List<String> list) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.restartAllPauseReserveOnWifiDownloadTasksImpl(list);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean restartAsyncWaitingTask(final int i) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.restartAsyncWaitingTaskImpl(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void tryDownload(final DownloadTask downloadTask) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.tryDownloadImpl(downloadTask);
            }
        });
    }

    private void runInSingleThread(Runnable runnable) {
        if ("DTP-Single".equals(ThreadMethodProxy.currentThread().getName())) {
            runnable.run();
        } else {
            DownloadComponentManager.submitSingleTask(runnable);
        }
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean pause(final int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("BaseDownloadEngine", i, "pause", StringBuilderCache.release(sb));
        }
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.pauseImpl(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean restart(final int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("BaseDownloadEngine", i, "restart", StringBuilderCache.release(sb));
        }
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.restartImpl(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean resume(final int i) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("BaseDownloadEngine", i, "resume", StringBuilderCache.release(sb));
        }
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.resumeImpl(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public boolean cancel(final int i, final boolean z) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            Logger.taskDebug("BaseDownloadEngine", i, "cancel", StringBuilderCache.release(sb));
        }
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.cancelImpl(i, z);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void refreshDownloadTaskMap(final int i, final int i2, final int i3) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.refreshDownloadTaskMapImpl(i, i2, i3);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void setThrottleNetSpeed(final int i, final long j, final int i2) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.setThrottleNetSpeedImpl(i, j, i2);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.impls.AbsDownloadEngine, com.ss.android.socialbase.downloader.impls.IDownloadEngine
    public void addDownloadListener(final int i, final int i2, final IDownloadListener iDownloadListener, final ListenerType listenerType, final boolean z, final boolean z2) {
        runInSingleThread(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.BaseDownloadEngine.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BaseDownloadEngine.this.addDownloadListenerImpl(i, i2, iDownloadListener, listenerType, z, z2);
            }
        });
    }
}
