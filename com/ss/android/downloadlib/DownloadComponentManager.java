package com.ss.android.downloadlib;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.db.SqlDownloadCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes35.dex */
public class DownloadComponentManager {
    public ExecutorService cpuExecutor;
    public ScheduledExecutorService customScheduledExecutor;
    public ScheduledExecutorService downloadRetainScheduledExecutor;
    public ExecutorService installFinishCheckCPUExecutor;
    public ExecutorService ioExecutor;
    public ScheduledExecutorService scheduledExecutor;

    public static class SingleTonHolder {
        public static DownloadComponentManager INSTANCE = new DownloadComponentManager();
    }

    public DownloadComponentManager() {
    }

    public static DownloadComponentManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void clearAllData() {
        submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.DownloadComponentManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IDownloadCache downloadCache;
                synchronized (DownloadComponentManager.class) {
                    try {
                        String[] strArr = {"sp_ad_download_event", "sp_download_finish_cache", "sp_delay_operation_info", "sp_ttdownloader_md5", "sp_name_installed_app", "misc_config", "sp_ad_install_back_dialog", "sp_ttdownloader_clean", "sp_order_download", "sp_a_b_c", "sp_ah_config", "sp_download_info", "sp_appdownloader"};
                        int i = 0;
                        do {
                            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), strArr[i], 0);
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().clear().apply();
                            }
                            i++;
                        } while (i < 13);
                        downloadCache = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDownloadCache();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.dow1.DownloadComponentManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(downloadCache instanceof DefaultDownloadCache)) {
                        return;
                    }
                    List<DownloadInfo> allDownloadInfo = ((DefaultDownloadCache) downloadCache).getDownloadCache().getAllDownloadInfo();
                    for (int size = allDownloadInfo.size() - 1; size >= 0; size--) {
                        DownloadInfo downloadInfo = allDownloadInfo.get(size);
                        if (downloadInfo != null) {
                            Downloader.getInstance(GlobalInfo.getContext()).clearDownloadData(downloadInfo.getId());
                        }
                    }
                }
            }
        });
    }

    public void destroyComponents() {
        AppDownloader.getInstance().unRegisterDownloadReceiver();
        Downloader.getInstance(GlobalInfo.getContext()).destoryDownloader();
    }

    public void clearApkAndData() {
        TTDownloaderMonitor.inst().monitorDataError(false, "using CLEAR function");
        clearAllData();
        IDownloadCache downloadCache = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDownloadCache();
        if (!(downloadCache instanceof DefaultDownloadCache)) {
            return;
        }
        ISqlDownloadCache sqlDownloadCache = ((DefaultDownloadCache) downloadCache).getSqlDownloadCache();
        if (!(sqlDownloadCache instanceof SqlDownloadCache)) {
            return;
        }
        sqlDownloadCache.clearData();
        ModelManager.getInstance().getAllNativeModels().clear();
    }

    public ScheduledExecutorService getCustomScheduledExecutor() {
        if (this.customScheduledExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.customScheduledExecutor == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("-CustomScheduledThreadPool");
                    this.customScheduledExecutor = new TransmitScheduledThreadPoolExecutor(0, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.customScheduledExecutor;
    }

    public ScheduledExecutorService getDownloadRetainScheduledExecutor() {
        if (this.downloadRetainScheduledExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.downloadRetainScheduledExecutor == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("DownloadRetainScheduledThreadPool");
                    this.downloadRetainScheduledExecutor = new TransmitScheduledThreadPoolExecutor(2, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.downloadRetainScheduledExecutor;
    }

    public ScheduledExecutorService getScheduledExecutor() {
        if (this.scheduledExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.scheduledExecutor == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("-ScheduledThreadPool");
                    this.scheduledExecutor = new TransmitScheduledThreadPoolExecutor(0, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.scheduledExecutor;
    }

    public ExecutorService getCPUExecutor() {
        if (this.cpuExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.cpuExecutor == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("-CPUThreadPool");
                    this.cpuExecutor = new TransmitThreadPoolExecutor(2, UserPublishActiveness.INVALID_VALUE, 30L, timeUnit, synchronousQueue, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.cpuExecutor;
    }

    public ExecutorService getIOExecutor() {
        if (this.ioExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.ioExecutor == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("-IOThreadPool");
                    this.ioExecutor = new TransmitThreadPoolExecutor(5, UserPublishActiveness.INVALID_VALUE, 30L, timeUnit, synchronousQueue, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.ioExecutor;
    }

    public ExecutorService getInstallFinishCheckCPUExecutor() {
        if (this.installFinishCheckCPUExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (this.installFinishCheckCPUExecutor == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(TTDownloader.class.getName());
                    sb.append("-InstallFinishCheckCPUThreadPool");
                    this.installFinishCheckCPUExecutor = new TransmitThreadPoolExecutor(5, UserPublishActiveness.INVALID_VALUE, 30L, timeUnit, synchronousQueue, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.installFinishCheckCPUExecutor;
    }

    public void setCPUExecutor(ExecutorService executorService) {
        this.cpuExecutor = executorService;
    }

    public void setIOExecutor(ExecutorService executorService) {
        this.ioExecutor = executorService;
    }

    public void setScheduledExecutor(ScheduledExecutorService scheduledExecutorService) {
        this.scheduledExecutor = scheduledExecutorService;
    }

    public void submitCPUTask(Runnable runnable) {
        submitCPUTask(runnable, false);
    }

    public void submitIOTask(Runnable runnable) {
        submitIOTask(runnable, false);
    }

    public void submitInstallFinishCheckCPUTask(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        getInstallFinishCheckCPUExecutor().execute(runnable);
    }

    public void submitCPUTask(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !ToolUtils.isMainThread()) {
            runnable.run();
        } else {
            getCPUExecutor().execute(runnable);
        }
    }

    public void submitCustomScheduledTask(Runnable runnable, long j) {
        try {
            getCustomScheduledExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.DownloadComponentManager", "submitCustomScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void submitDownloadRetainScheduledTask(Runnable runnable, long j) {
        try {
            getDownloadRetainScheduledExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.DownloadComponentManager", "submitDownloadRetainScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void submitIOTask(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !ToolUtils.isMainThread()) {
            runnable.run();
        } else {
            getIOExecutor().execute(runnable);
        }
    }

    public void submitScheduledTask(Runnable runnable, long j) {
        try {
            getScheduledExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.DownloadComponentManager", "submitScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
