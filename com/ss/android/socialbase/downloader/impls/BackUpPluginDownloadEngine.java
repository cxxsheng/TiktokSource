package com.ss.android.socialbase.downloader.impls;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes35.dex */
public class BackUpPluginDownloadEngine {
    public ThreadPoolExecutor mBackUpPluginImmediateExecutor;
    public ThreadPoolExecutor mBackUpPluginNormalExecutor;
    public AbsDownloadEngine mDownloadEngine = DownloadComponentManager.getDownloadEngine();

    public BackUpPluginDownloadEngine() {
        int i = UserPublishActiveness.INVALID_VALUE;
        long j = 15;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.mBackUpPluginImmediateExecutor = new TransmitThreadPoolExecutor(0, i, j, timeUnit, new SynchronousQueue(), new DefaultThreadFactory("DownloadThreadPool-bi-plugin", true)) { // from class: com.ss.android.socialbase.downloader.impls.BackUpPluginDownloadEngine.1
            {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.BackUpPluginDownloadEngine$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error1:");
                    sb.append(th);
                    Logger.globalError("BackUpPluginDownloadEngine", "allowCoreThreadTimeOut", StringBuilderCache.release(sb));
                }
            }
        };
        int i2 = 2;
        this.mBackUpPluginNormalExecutor = new TransmitThreadPoolExecutor(i2, i2, j, timeUnit, new SynchronousQueue(), new DefaultThreadFactory("DownloadThreadPool-bn-plugin", true)) { // from class: com.ss.android.socialbase.downloader.impls.BackUpPluginDownloadEngine.2
            {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.BackUpPluginDownloadEngine$2", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error2:");
                    sb.append(th);
                    Logger.globalError("BackUpPluginDownloadEngine", "allowCoreThreadTimeOut", StringBuilderCache.release(sb));
                }
            }
        };
    }

    public ExecutorService getPluginExecutor(EnqueueType enqueueType) {
        if (enqueueType == EnqueueType.NEW_ENQUEUE_IMMEDIATE) {
            return this.mBackUpPluginImmediateExecutor;
        }
        return this.mBackUpPluginNormalExecutor;
    }

    public void download(DownloadTask downloadTask) {
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        downloadInfo.safePutToDBJsonData("fix_task_repetition", 1);
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run type:");
            sb.append(downloadInfo.getEnqueueType().ordinal());
            Logger.taskDebug("BackUpPluginDownloadEngine", downloadInfo, "download", StringBuilderCache.release(sb));
        }
        this.mDownloadEngine.doDownload(downloadTask);
    }
}
