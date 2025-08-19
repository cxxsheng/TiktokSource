package com.ss.android.socialbase.appdownloader.service;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.service.DownloadServiceLoader;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;

/* loaded from: classes35.dex */
public class AppDownloadServiceLoader extends DownloadServiceLoader {
    public static final String TAG = "AppDownloadServiceLoader";
    public static boolean isLoaded = false;

    @Override // com.ss.android.socialbase.downloader.service.DownloadServiceLoader, com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader
    public void load() {
        synchronized (DownloadServiceManager.class) {
            if (isLoaded) {
                return;
            }
            isLoaded = true;
            if (Logger.debug()) {
                Logger.globalDebug(TAG, TrackLoadSettingsAtom.TYPE, "Load appdownload service start");
            }
            super.load();
            DownloadServiceManager.registerService(IDownloadAhUtilsService.class, new DownloadAhUtilsService());
            DownloadServiceManager.registerService(IDownloadHandlerService.class, new DownloadHandlerService());
            DownloadServiceManager.registerService(IDownloadPackageInfoUtilsService.class, new DownloadPackageInfoUtilsService());
            DownloadServiceManager.registerService(IDownloadReceiverService.class, new DownloadReceiverService());
            DownloadServiceManager.registerService(IDownloadRetryJobSchedulerService.class, new DownloadRetryJobSchedulerService());
            DownloadServiceManager.registerService(IDownloadAppInstallService.class, new DownloadAppInstallService());
            AppDownloadServiceManager.setServiceLoaded();
            if (Logger.debug()) {
                Logger.globalDebug(TAG, TrackLoadSettingsAtom.TYPE, "Load appdownload service end");
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.service.DownloadServiceLoader, com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader
    public void defaultLoadCallback(boolean z, String str) {
        super.defaultLoadCallback(z, str);
    }
}
