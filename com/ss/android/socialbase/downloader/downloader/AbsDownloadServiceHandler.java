package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.impls.AbsDownloadEngine;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public abstract class AbsDownloadServiceHandler implements IDownloadServiceHandler {
    public static final String TAG = "AbsDownloadServiceHandler";
    public Runnable debounceStartServiceRunnable;
    public WeakReference<Service> downloadService;
    public Handler handler;
    public final SparseArray<List<DownloadTask>> pendingTasks = new SparseArray<>();
    public volatile boolean isServiceAlive = false;
    public AtomicBoolean isInvokeStartService = new AtomicBoolean(false);

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void onDestroy() {
        this.isServiceAlive = false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void onStartCommand(Intent intent, int i, int i2) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void onStartCommandOnMainThread() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void setServiceConnectionListener(IDownloadServiceConnectionListener iDownloadServiceConnectionListener) {
    }

    public void startFakeService() {
    }

    public void startService(Context context, ServiceConnection serviceConnection) {
    }

    public void stopService(Context context, ServiceConnection serviceConnection) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void tryDownloadWithEngine(DownloadTask downloadTask) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public boolean isServiceAlive() {
        return this.isServiceAlive;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void startService() {
        if (!this.isServiceAlive) {
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "startService", "Run StartService");
            }
            startService(DownloadComponentManager.getAppContext(), null);
        }
    }

    public AbsDownloadServiceHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsDownloadServiceHandler_<init>_handler");
        this.handler = transmitHandler;
        this.debounceStartServiceRunnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (Logger.debug()) {
                    Logger.globalDebug(AbsDownloadServiceHandler.TAG, "debounceStartServiceRunnable_run", "Try startService");
                }
                if (!AbsDownloadServiceHandler.this.isServiceAlive) {
                    if (Logger.debug()) {
                        Logger.globalDebug(AbsDownloadServiceHandler.TAG, "debounceStartServiceRunnable_run", "Try startService Error");
                    }
                    AbsDownloadServiceHandler.this.startService(DownloadComponentManager.getAppContext(), null);
                }
            }
        };
    }

    public void resumePendingTask() {
        SparseArray<List<DownloadTask>> sparseArrayClone;
        synchronized (this.pendingTasks) {
            sparseArrayClone = this.pendingTasks.clone();
            this.pendingTasks.clear();
        }
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        if (downloadEngine != null) {
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                List<DownloadTask> list = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (list != null) {
                    for (DownloadTask downloadTask : list) {
                        if (Logger.debugScene(downloadTask.getDownloadInfo())) {
                            Logger.taskDebug(TAG, downloadTask.getDownloadInfo(), "resumePendingTask", "Resume Task");
                        }
                        downloadEngine.tryDownload(downloadTask);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void setDownloadService(WeakReference weakReference) {
        this.downloadService = weakReference;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void setLogLevel(int i) {
        Logger.setLogLevel(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public IBinder onBind(Intent intent) {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onBind", "OnBind Abs");
        }
        return new Binder();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void pendDownloadTask(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        int downloadId = downloadTask.getDownloadId();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        synchronized (this.pendingTasks) {
            if (Logger.debugScene(downloadInfo)) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PendingTasks.size:");
                sb.append(this.pendingTasks.size());
                Logger.taskDebug(str, downloadInfo, "pendDownloadTask", StringBuilderCache.release(sb));
            }
            List<DownloadTask> arrayList = this.pendingTasks.get(downloadId);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.pendingTasks.put(downloadId, arrayList);
            }
            if (Logger.debugScene(downloadInfo)) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Before taskArray.size:");
                sb2.append(arrayList.size());
                Logger.taskDebug(str2, downloadInfo, "pendDownloadTask", StringBuilderCache.release(sb2));
            }
            arrayList.add(downloadTask);
            if (Logger.debugScene(downloadInfo)) {
                String str3 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("After pendingTasks.size:");
                sb3.append(this.pendingTasks.size());
                Logger.taskDebug(str3, downloadInfo, "pendDownloadTask", StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void tryDownload(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        ((IDownloadGlobalThrottleService) DownloadServiceManager.getService(IDownloadGlobalThrottleService.class)).start(downloadTask);
        if (DownloadUtils.optimizeMultiProcess()) {
            startFakeService();
        }
        if (!this.isServiceAlive) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug(TAG, downloadInfo, "tryDownload", "Service is not alive");
            }
            if (this.isInvokeStartService.compareAndSet(false, true)) {
                if (Logger.debugScene(downloadInfo)) {
                    Logger.taskDebug(TAG, downloadInfo, "tryDownload", "Do StartService");
                }
                if (downloadTask.getDownloadInfo().isNeedCurrentProcess()) {
                    startFakeService();
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug(TAG, downloadInfo, "tryDownload", "NeedCurrentProcess");
                    }
                } else {
                    DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AbsDownloadServiceHandler.this.startService(DownloadComponentManager.getAppContext(), null);
                        }
                    });
                }
            } else {
                QmiHandler.removeCallbacks2(this.handler, this.debounceStartServiceRunnable);
                this.handler.postDelayed(this.debounceStartServiceRunnable, 10L);
            }
        }
        if (this.pendingTasks.get(downloadTask.getDownloadId()) != null) {
            synchronized (this.pendingTasks) {
                if (this.pendingTasks.get(downloadTask.getDownloadId()) != null) {
                    this.pendingTasks.remove(downloadTask.getDownloadId());
                }
            }
        }
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        if (downloadEngine != null) {
            downloadEngine.tryDownload(downloadTask);
        }
        resumePendingTask();
    }
}
