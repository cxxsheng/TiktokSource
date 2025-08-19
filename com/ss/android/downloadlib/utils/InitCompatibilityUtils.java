package com.ss.android.downloadlib.utils;

import com.ss.android.download.api.DownloadConfigure;
import com.ss.android.download.api.config.AppStatusChangeListener;
import com.ss.android.download.api.config.DownLoadBottomLibraryConfig;
import com.ss.android.download.api.config.DownloadAutoInstallInterceptListener;
import com.ss.android.download.api.config.DownloadBpeaCertFactory;
import com.ss.android.download.api.config.DownloadClearSpaceListener;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.DownloadProgressHandleFactory;
import com.ss.android.download.api.config.DownloadPushFactory;
import com.ss.android.download.api.config.DownloadSettings;
import com.ss.android.download.api.config.DownloadTLogger;
import com.ss.android.download.api.config.DownloadTaskQueueHandleFactory;
import com.ss.android.download.api.config.DownloadUIFactory;
import com.ss.android.download.api.config.DownloadUserEventLogger;
import com.ss.android.download.api.config.IApkUpdateHandler;
import com.ss.android.download.api.config.ICleanManager;
import com.ss.android.download.api.config.IDownloadCertManager;
import com.ss.android.download.api.config.IDownloaderMonitor;
import com.ss.android.download.api.config.IEncryptor;
import com.ss.android.download.api.config.IPackageChannelChecker;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadlib.addownload.config.TTDownloaderConfigure;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadFileUriProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.downloader.downloader.DownloaderBuilder;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.jvm.JvmStatic;

/* loaded from: classes35.dex */
public final class InitCompatibilityUtils {
    public static final InitCompatibilityUtils INSTANCE = new InitCompatibilityUtils();

    @JvmStatic
    public static final void combine(TTDownloaderConfigure tTDownloaderConfigure, DownloadConfigure downloadConfigure) {
        IDownloadCertManager downloadCertManager;
        Boolean useReflectParseRes;
        DownloaderBuilder downBuilder;
        IAppDownloadFileUriProvider fileUriProvider;
        Integer level;
        IAppDownloadMonitorListener monitorListener;
        String authority;
        DownloadEventLogger eventListener = tTDownloaderConfigure.getEventListener();
        if (eventListener != null) {
            downloadConfigure.setEventLogger(eventListener);
        }
        DownloadNetworkFactory networkFactory = tTDownloaderConfigure.getNetworkFactory();
        if (networkFactory != null) {
            downloadConfigure.setDownloadNetworkFactory(networkFactory);
        }
        IDownloaderMonitor monitor = tTDownloaderConfigure.getMonitor();
        if (monitor != null) {
            downloadConfigure.setDownloaderMonitor(monitor);
        }
        DownloadTLogger tLogger = tTDownloaderConfigure.getTLogger();
        if (tLogger != null) {
            downloadConfigure.setDownloadTLogger(tLogger);
        }
        IEncryptor encryptor = tTDownloaderConfigure.getEncryptor();
        if (encryptor != null) {
            downloadConfigure.setEncryptor(encryptor);
        }
        DownloadPushFactory downloadPushFactory = tTDownloaderConfigure.getDownloadPushFactory();
        if (downloadPushFactory != null) {
            downloadConfigure.setDownloadPushFactory(downloadPushFactory);
        }
        DownLoadBottomLibraryConfig bottomLibraryConfig = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig != null && (authority = bottomLibraryConfig.getAuthority()) != null) {
            downloadConfigure.setFileProviderAuthority(authority);
        }
        DownloadPermissionChecker permissionChecker = tTDownloaderConfigure.getPermissionChecker();
        if (permissionChecker != null) {
            downloadConfigure.setDownloadPermissionChecker(permissionChecker);
        }
        DownloadUIFactory uiFactory = tTDownloaderConfigure.getUiFactory();
        if (uiFactory != null) {
            downloadConfigure.setDownloadUIFactory(uiFactory);
        }
        tTDownloaderConfigure.getDownloadActionFactory();
        tTDownloaderConfigure.getAppUserInfo();
        DownloadSettings settings = tTDownloaderConfigure.getSettings();
        if (settings != null) {
            downloadConfigure.setDownloadSettings(settings);
        }
        IApkUpdateHandler apkUpdateManager = tTDownloaderConfigure.getApkUpdateManager();
        if (apkUpdateManager != null) {
            downloadConfigure.setApkUpdateHandler(apkUpdateManager);
        }
        DownLoadBottomLibraryConfig bottomLibraryConfig2 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig2 != null && (monitorListener = bottomLibraryConfig2.getMonitorListener()) != null) {
            downloadConfigure.setDownloadMonitorListener(monitorListener);
        }
        DownLoadBottomLibraryConfig bottomLibraryConfig3 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig3 != null && (level = bottomLibraryConfig3.getLevel()) != null) {
            downloadConfigure.setLogLevel(level.intValue());
        }
        final IAdDownloadCheckerProvider downloadCheckerFactory = tTDownloaderConfigure.getDownloadCheckerFactory();
        if (downloadCheckerFactory != null) {
            downloadConfigure.setDownloadAutoInstallInterceptListener(new DownloadAutoInstallInterceptListener() { // from class: com.ss.android.downloadlib.utils.InitCompatibilityUtils$combine$16$1
                @Override // com.ss.android.download.api.config.DownloadAutoInstallInterceptListener
                public final boolean installIntercept(boolean z) {
                    return downloadCheckerFactory.installInterceptChecker(z);
                }
            });
        }
        DownLoadBottomLibraryConfig bottomLibraryConfig4 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig4 != null && (fileUriProvider = bottomLibraryConfig4.getFileUriProvider()) != null) {
            downloadConfigure.setAppDownloadFileUriProvider(fileUriProvider);
        }
        final IAdDownloadCheckerProvider downloadCheckerFactory2 = tTDownloaderConfigure.getDownloadCheckerFactory();
        if (downloadCheckerFactory2 != null) {
            downloadConfigure.setPackageChannelChecker(new IPackageChannelChecker() { // from class: com.ss.android.downloadlib.utils.InitCompatibilityUtils$combine$18$1
                @Override // com.ss.android.download.api.config.IPackageChannelChecker
                public final boolean needHandle(DownloadInfo downloadInfo) {
                    return downloadCheckerFactory2.packageChannelNeedHandleChecker(downloadInfo);
                }
            });
        }
        final IAdDownloadCheckerProvider downloadCheckerFactory3 = tTDownloaderConfigure.getDownloadCheckerFactory();
        if (downloadCheckerFactory3 != null) {
            downloadConfigure.setAppStatusChangeListener(new AppStatusChangeListener() { // from class: com.ss.android.downloadlib.utils.InitCompatibilityUtils$combine$19$1
                @Override // com.ss.android.download.api.config.AppStatusChangeListener
                public final boolean isAppInBackground() {
                    return downloadCheckerFactory3.isAppBackground();
                }
            });
        }
        tTDownloaderConfigure.getDownloadActionFactory();
        DownLoadBottomLibraryConfig bottomLibraryConfig5 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig5 != null && (downBuilder = bottomLibraryConfig5.getDownBuilder()) != null) {
            downloadConfigure.initDownloader(downBuilder);
        }
        DownLoadBottomLibraryConfig bottomLibraryConfig6 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig6 != null && (useReflectParseRes = bottomLibraryConfig6.getUseReflectParseRes()) != null) {
            downloadConfigure.setUseReflectParseRes(useReflectParseRes.booleanValue());
        }
        tTDownloaderConfigure.getAppUserInfo();
        tTDownloaderConfigure.getDownloadActionFactory();
        DownLoadBottomLibraryConfig bottomLibraryConfig7 = tTDownloaderConfigure.getBottomLibraryConfig();
        if (bottomLibraryConfig7 != null && (downloadCertManager = bottomLibraryConfig7.getDownloadCertManager()) != null) {
            downloadConfigure.setDownloadCertManager(downloadCertManager);
        }
        ICleanManager cleanManger = tTDownloaderConfigure.getCleanManger();
        if (cleanManger != null) {
            downloadConfigure.setCleanManager(cleanManger);
        }
        DownloadClearSpaceListener downloadClearSpaceListener = tTDownloaderConfigure.getDownloadClearSpaceListener();
        if (downloadClearSpaceListener != null) {
            downloadConfigure.setDownloadClearSpaceListener(downloadClearSpaceListener);
        }
        DownloadBpeaCertFactory downloadBpeaCertFactory = tTDownloaderConfigure.getDownloadBpeaCertFactory();
        if (downloadBpeaCertFactory != null) {
            downloadConfigure.setDownloadBpeaCertFactory(downloadBpeaCertFactory);
        }
        DownloadProgressHandleFactory downloadProgressHandleFactory = tTDownloaderConfigure.getDownloadProgressHandleFactory();
        if (downloadProgressHandleFactory != null) {
            downloadConfigure.setDownloadProgressHandleFactory(downloadProgressHandleFactory);
        }
        DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory = tTDownloaderConfigure.getDownloadTaskQueueHandleFactory();
        if (downloadTaskQueueHandleFactory != null) {
            downloadConfigure.setDownloadTaskQueueHandleFactory(downloadTaskQueueHandleFactory);
        }
        DownloadUserEventLogger downloadUserEventLogger = tTDownloaderConfigure.getDownloadUserEventLogger();
        if (downloadUserEventLogger != null) {
            downloadConfigure.setDownloadUserEventLogger(downloadUserEventLogger);
        }
        downloadConfigure.configEnd();
    }
}
