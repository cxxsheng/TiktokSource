package com.ss.android.socialbase.downloader.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader;
import com.ss.android.socialbase.downloader.logger.Logger;

/* loaded from: classes35.dex */
public class DownloadServiceLoader implements IDownloadServiceLoader {
    public static final String TAG = "DownloadServiceLoader";
    public static boolean isLoaded = false;

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader
    public void load() {
        synchronized (DownloadServiceManager.class) {
            if (isLoaded) {
                return;
            }
            isLoaded = true;
            if (Logger.debug()) {
                Logger.globalDebug(TAG, TrackLoadSettingsAtom.TYPE, "Load download service start");
            }
            DownloadServiceManager.registerService(IDownloadMonitorHelperService.class, new DownloadMonitorHelperService());
            DownloadServiceManager.registerService(IDownloadIdGeneratorService.class, new DownloadIdGeneratorService());
            DownloadServiceManager.registerService(IDownloadComponentManagerService.class, new DownloadComponentManagerService());
            DownloadServiceManager.registerService(IDownloadProcessDispatcherService.class, new DownloadProcessDispatcherService());
            DownloadServiceManager.registerService(IDownloadNetTrafficManagerService.class, new DownloadNetTrafficManagerService());
            DownloadServiceManager.registerService(IDownloadNotificationManagerService.class, new DownloadNotificationManagerService());
            DownloadServiceManager.registerService(IDownloadNetworkService.class, new DownloadNetworkService());
            DownloadServiceManager.registerService(IDownloadRetrySchedulerService.class, new DownloadRetrySchedulerService());
            DownloadServiceManager.registerService(IDownloadMultiProcService.class, new DownloadMultiProcService());
            DownloadServiceManager.registerService(IDownloadGlobalThrottleService.class, new DownloadGlobalThrottleService());
            DownloadServiceManager.setServiceLoaded();
            if (Logger.debug()) {
                Logger.globalDebug(TAG, TrackLoadSettingsAtom.TYPE, "Load download service end");
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader
    public void defaultLoadCallback(boolean z, String str) {
        if (Logger.debug()) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load status:");
            sb.append(z);
            sb.append(" errorMsg:");
            sb.append(str);
            Logger.globalDebug(str2, "defaultLoadCallback", StringBuilderCache.release(sb));
        }
    }
}
