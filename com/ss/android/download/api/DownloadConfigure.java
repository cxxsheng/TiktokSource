package com.ss.android.download.api;

import com.ss.android.download.api.config.AppStatusChangeListener;
import com.ss.android.download.api.config.DownloadAutoInstallInterceptListener;
import com.ss.android.download.api.config.DownloadBpeaCertFactory;
import com.ss.android.download.api.config.DownloadBusinessInterceptor;
import com.ss.android.download.api.config.DownloadClearSpaceListener;
import com.ss.android.download.api.config.DownloadComplianceDialogCallback;
import com.ss.android.download.api.config.DownloadEventInterceptFactory;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadEventModelFactory;
import com.ss.android.download.api.config.DownloadLoggerListener;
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
import com.ss.android.download.api.guide.IInstallGuideViewListener;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadFileUriProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.downloader.downloader.DownloaderBuilder;

/* loaded from: classes35.dex */
public interface DownloadConfigure {
    void configEnd();

    DownloadConfigure initDownloader(DownloaderBuilder downloaderBuilder);

    DownloadConfigure setApkUpdateHandler(IApkUpdateHandler iApkUpdateHandler);

    DownloadConfigure setAppDownloadFileUriProvider(IAppDownloadFileUriProvider iAppDownloadFileUriProvider);

    DownloadConfigure setAppInfo(AppInfo appInfo);

    DownloadConfigure setAppStatusChangeListener(AppStatusChangeListener appStatusChangeListener);

    DownloadConfigure setCleanManager(ICleanManager iCleanManager);

    DownloadConfigure setDownloadActionFactory(IAdDownloadActionProvider iAdDownloadActionProvider);

    DownloadConfigure setDownloadAutoInstallInterceptListener(DownloadAutoInstallInterceptListener downloadAutoInstallInterceptListener);

    DownloadConfigure setDownloadBpeaCertFactory(DownloadBpeaCertFactory downloadBpeaCertFactory);

    DownloadConfigure setDownloadBusinessInterceptor(DownloadBusinessInterceptor downloadBusinessInterceptor);

    DownloadConfigure setDownloadCertManager(IDownloadCertManager iDownloadCertManager);

    DownloadConfigure setDownloadCheckerFactory(IAdDownloadCheckerProvider iAdDownloadCheckerProvider);

    DownloadConfigure setDownloadClearSpaceListener(DownloadClearSpaceListener downloadClearSpaceListener);

    DownloadConfigure setDownloadComplianceDialogCallback(DownloadComplianceDialogCallback downloadComplianceDialogCallback);

    DownloadConfigure setDownloadEventInterceptFactory(DownloadEventInterceptFactory downloadEventInterceptFactory);

    DownloadConfigure setDownloadEventModelFactory(DownloadEventModelFactory downloadEventModelFactory);

    DownloadConfigure setDownloadLoggerListener(DownloadLoggerListener downloadLoggerListener);

    DownloadConfigure setDownloadMonitorListener(IAppDownloadMonitorListener iAppDownloadMonitorListener);

    DownloadConfigure setDownloadNetworkFactory(DownloadNetworkFactory downloadNetworkFactory);

    DownloadConfigure setDownloadPermissionChecker(DownloadPermissionChecker downloadPermissionChecker);

    DownloadConfigure setDownloadProgressHandleFactory(DownloadProgressHandleFactory downloadProgressHandleFactory);

    DownloadConfigure setDownloadPushFactory(DownloadPushFactory downloadPushFactory);

    DownloadConfigure setDownloadSettings(DownloadSettings downloadSettings);

    DownloadConfigure setDownloadTLogger(DownloadTLogger downloadTLogger);

    DownloadConfigure setDownloadTaskQueueHandleFactory(DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory);

    DownloadConfigure setDownloadUIFactory(DownloadUIFactory downloadUIFactory);

    DownloadConfigure setDownloadUserEventLogger(DownloadUserEventLogger downloadUserEventLogger);

    DownloadConfigure setDownloaderMonitor(IDownloaderMonitor iDownloaderMonitor);

    DownloadConfigure setEncryptor(IEncryptor iEncryptor);

    DownloadConfigure setEventLogger(DownloadEventLogger downloadEventLogger);

    DownloadConfigure setFileProviderAuthority(String str);

    DownloadConfigure setInstallGuideViewListener(IInstallGuideViewListener iInstallGuideViewListener);

    DownloadConfigure setLogLevel(int i);

    DownloadConfigure setPackageChannelChecker(IPackageChannelChecker iPackageChannelChecker);

    DownloadConfigure setUseReflectParseRes(boolean z);
}
