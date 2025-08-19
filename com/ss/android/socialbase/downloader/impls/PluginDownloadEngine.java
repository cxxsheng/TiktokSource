package com.ss.android.socialbase.downloader.impls;

import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.depend.IDownloadPluginDegradeListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.util.concurrent.ExecutorService;

/* loaded from: classes35.dex */
public class PluginDownloadEngine {
    public static volatile PluginDownloadEngine mInstance;
    public static volatile IDownloadPluginDegradeListener sDownloadPluginDegradeListener;
    public static volatile boolean sUsingBackupEngine;
    public CorePluginDownloadEngine mCorePluginDownloadEngine = new CorePluginDownloadEngine();
    public BackUpPluginDownloadEngine mBackUpPluginDownloadEngine = new BackUpPluginDownloadEngine();

    public static IDownloadPluginDegradeListener getDownloadPluginDegradeListener() {
        return sDownloadPluginDegradeListener;
    }

    public static boolean isBackupEngine() {
        return sUsingBackupEngine;
    }

    public static PluginDownloadEngine getInstance() {
        if (mInstance == null) {
            synchronized (PluginDownloadEngine.class) {
                if (mInstance == null) {
                    mInstance = new PluginDownloadEngine();
                }
            }
        }
        return mInstance;
    }

    public static void setBackupEngine(boolean z) {
        sUsingBackupEngine = z;
    }

    public static void setDownloadPluginDegradeListener(IDownloadPluginDegradeListener iDownloadPluginDegradeListener) {
        if (iDownloadPluginDegradeListener == null) {
            return;
        }
        sDownloadPluginDegradeListener = iDownloadPluginDegradeListener;
    }

    public void download(DownloadTask downloadTask) {
        if (sUsingBackupEngine) {
            this.mBackUpPluginDownloadEngine.download(downloadTask);
        } else {
            this.mCorePluginDownloadEngine.download(downloadTask);
        }
    }

    public static boolean isEnabledDownloadPluginOpt(DownloadInfo downloadInfo) {
        if (DownloadSetting.getGlobalSettings().optInt("enable_plugin_download_opt") > 0) {
            if (downloadInfo.getEnqueueType() == EnqueueType.NEW_ENQUEUE_NORMAL || downloadInfo.getEnqueueType() == EnqueueType.NEW_ENQUEUE_IMMEDIATE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ExecutorService getPluginExecutor(EnqueueType enqueueType) {
        if (sUsingBackupEngine) {
            return this.mBackUpPluginDownloadEngine.getPluginExecutor(enqueueType);
        }
        return this.mCorePluginDownloadEngine.getPluginExecutor();
    }
}
