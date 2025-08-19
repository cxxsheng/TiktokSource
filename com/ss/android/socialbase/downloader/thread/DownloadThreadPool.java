package com.ss.android.socialbase.downloader.thread;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.DownloadRunnable;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.impls.PluginDownloadEngine;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadThreadPool {
    public static String TAG = "DownloadThreadPool";
    public Map<Integer, DownloadRunnable> downloadRunnablePool = new ConcurrentHashMap();
    public AtomicInteger clearTimes = new AtomicInteger(0);

    public List<Integer> getAllAliveDownloadIds() {
        clearRunnableNotAlive();
        return new ArrayList(this.downloadRunnablePool.keySet());
    }

    private void clearRunnableNotAlive() {
        Iterator<Map.Entry<Integer, DownloadRunnable>> it = this.downloadRunnablePool.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().isAlive()) {
                it.remove();
            }
        }
    }

    public DownloadRunnable cancel(int i) {
        clearRunnableNotAlive();
        DownloadRunnable downloadRunnableRemove = this.downloadRunnablePool.remove(Integer.valueOf(i));
        if (downloadRunnableRemove != null) {
            downloadRunnableRemove.cancel();
            removeFromThreadPool(downloadRunnableRemove);
        }
        return downloadRunnableRemove;
    }

    public boolean containsTask(int i) {
        DownloadRunnable downloadRunnable = this.downloadRunnablePool.get(Integer.valueOf(i));
        if (downloadRunnable != null && downloadRunnable.isAlive()) {
            return true;
        }
        return false;
    }

    private void removeFromThreadPool(DownloadRunnable downloadRunnable) {
        if (downloadRunnable == null) {
            return;
        }
        try {
            ExecutorService downloadExecutorService = getDownloadExecutorService(downloadRunnable);
            if (downloadExecutorService instanceof ThreadPoolExecutor) {
                ((ThreadPoolExecutor) downloadExecutorService).remove(downloadRunnable);
                Future future = downloadRunnable.getFuture();
                if (future != null) {
                    future.cancel(true);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.thr2.DownloadThreadPool", "removeFromThreadPool", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void removeUnAliveDownloadRunnable(DownloadRunnable downloadRunnable) {
        if (downloadRunnable == null) {
            return;
        }
        Iterator<Map.Entry<Integer, DownloadRunnable>> it = this.downloadRunnablePool.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == downloadRunnable) {
                it.remove();
                return;
            }
        }
    }

    private ExecutorService getDownloadExecutorService(DownloadRunnable downloadRunnable) {
        ExecutorService pluginExecutor = null;
        try {
            try {
                DownloadInfo downloadInfo = downloadRunnable.getDownloadTask().getDownloadInfo();
                if (downloadInfo.isFastDownload()) {
                    pluginExecutor = DownloadComponentManager.getFastThreadExecutor();
                }
                if (pluginExecutor == null) {
                    int executorGroup = downloadInfo.getExecutorGroup();
                    if (executorGroup != 3) {
                        if (executorGroup != 4) {
                            if (executorGroup == 7) {
                                pluginExecutor = DownloadComponentManager.getCustomThreadExecutor();
                            }
                        } else {
                            pluginExecutor = DownloadComponentManager.getMixApkThreadExecutor();
                        }
                    } else {
                        pluginExecutor = DownloadComponentManager.getMixFrequentThreadExecutor();
                    }
                }
                if (pluginExecutor == null && canUseSegmentThreadPool(downloadInfo, downloadRunnable)) {
                    pluginExecutor = DownloadComponentManager.getSegmentDownloadThreadExecutorService();
                }
                if (pluginExecutor == null && PluginDownloadEngine.isEnabledDownloadPluginOpt(downloadInfo)) {
                    pluginExecutor = PluginDownloadEngine.getInstance().getPluginExecutor(downloadInfo.getEnqueueType());
                }
                if (pluginExecutor != null) {
                    return pluginExecutor;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.thr2.DownloadThreadPool", "getDownloadExecutorService", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return DownloadComponentManager.getMixDefaultThreadExecutor();
        } finally {
            DownloadComponentManager.getMixDefaultThreadExecutor();
        }
    }

    public Future execute(DownloadRunnable downloadRunnable) {
        downloadRunnable.prepareDownload();
        int status = 0;
        if (this.clearTimes.compareAndSet(LivePhotoEditExperiments.DEFAULT, 0)) {
            clearRunnableNotAlive();
        }
        this.clearTimes.incrementAndGet();
        this.downloadRunnablePool.put(Integer.valueOf(downloadRunnable.getDownloadId()), downloadRunnable);
        DownloadTask downloadTask = downloadRunnable.getDownloadTask();
        try {
            downloadTask.getTimingInfo().beforeThreadExecuteTime = System.currentTimeMillis();
            ExecutorService downloadExecutorService = getDownloadExecutorService(downloadRunnable);
            if (Logger.debugScene(downloadRunnable.getDownloadInfo())) {
                String str = TAG;
                DownloadInfo downloadInfo = downloadRunnable.getDownloadInfo();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Executor:");
                sb.append(downloadExecutorService);
                Logger.taskDebug(str, downloadInfo, "execute", StringBuilderCache.release(sb));
            }
            Future<?> futureSubmit = downloadExecutorService.submit(downloadRunnable);
            downloadRunnable.setFuture(futureSubmit);
            return futureSubmit;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.thr2.DownloadThreadPool", "exe", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = TAG;
            int downloadId = downloadRunnable.getDownloadId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(e);
            Logger.taskError(str2, downloadId, "execute", StringBuilderCache.release(sb2));
            if (downloadTask != null) {
                IDownloadMonitorDepend monitorDepend = downloadTask.getMonitorDepend();
                DownloadInfo downloadInfo2 = downloadTask.getDownloadInfo();
                BaseException baseException = new BaseException(1003, DownloadUtils.getErrorMsgWithTagPrefix(e, "DownloadThreadPoolExecute"));
                if (downloadTask.getDownloadInfo() != null) {
                    status = downloadTask.getDownloadInfo().getStatus();
                }
                DownloadMonitorHelper.monitorSendWithTaskMonitor(monitorDepend, downloadInfo2, baseException, status);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void pause(int i, boolean z) {
        clearRunnableNotAlive();
        DownloadRunnable downloadRunnableRemove = this.downloadRunnablePool.remove(Integer.valueOf(i));
        if (downloadRunnableRemove != null) {
            downloadRunnableRemove.pause();
            if (z) {
                removeFromThreadPool(downloadRunnableRemove);
            }
        }
    }

    private boolean canUseSegmentThreadPool(DownloadInfo downloadInfo, DownloadRunnable downloadRunnable) {
        JSONObject jSONObjectOptJSONObject;
        if (downloadInfo.getExpectFileLength() > 0 && (jSONObjectOptJSONObject = DownloadSetting.obtain(downloadInfo.getId()).optJSONObject("segment_config")) != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("expect_min_download_size");
            if (jOptLong >= 104857600) {
                if (downloadInfo.getExpectFileLength() > jOptLong) {
                    return true;
                }
                downloadRunnable.setEnableSegmentDownload(false);
                return false;
            }
        }
        return false;
    }

    public void setThrottleNetSpeed(int i, long j, int i2) {
        DownloadRunnable downloadRunnable = this.downloadRunnablePool.get(Integer.valueOf(i));
        if (downloadRunnable != null) {
            downloadRunnable.setThrottleNetSpeed(j, i2);
        }
    }
}
