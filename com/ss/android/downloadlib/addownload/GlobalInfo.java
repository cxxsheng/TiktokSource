package com.ss.android.downloadlib.addownload;

import android.content.Context;
import android.content.Intent;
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
import com.ss.android.download.api.config.IDownloadCustomChecker;
import com.ss.android.download.api.config.IDownloaderMonitor;
import com.ss.android.download.api.config.IEncryptor;
import com.ss.android.download.api.config.IPackageChannelChecker;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.inner.ITTDownloaderMonitor;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class GlobalInfo {
    public static final JSONObject EMPTY_JSON = new JSONObject();
    public static DownloadAutoInstallInterceptListener mDownloadAutoInstallInterceptListener;
    public static IAdDownloadActionProvider sAdDownloadActionProvider;
    public static IAdDownloadCheckerProvider sAdDownloadCheckerProvider;
    public static IApkUpdateHandler sApkUpdateHandler;
    public static AppInfo sAppInfo;
    public static AppStatusChangeListener sAppStatusChangeListener;
    public static ICleanManager sCleanManager;
    public static Context sContext;
    public static DownloadBpeaCertFactory sDownloadBpeaCertFactory;
    public static DownloadBusinessInterceptor sDownloadBusinessInterceptor;
    public static IDownloadCertManager sDownloadCertManager;
    public static DownloadClearSpaceListener sDownloadClearSpaceListener;
    public static DownloadComplianceDialogCallback sDownloadComplianceDialogCallback;
    public static IDownloadCustomChecker sDownloadCustomChecker;
    public static DownloadEventInterceptFactory sDownloadEventInterceptFactory;
    public static DownloadEventLogger sDownloadEventLogger;
    public static DownloadEventModelFactory sDownloadEventModelFactory;
    public static DownloadLoggerListener sDownloadLoggerListener;
    public static DownloadNetworkFactory sDownloadNetworkFactory;
    public static DownloadPermissionChecker sDownloadPermissionChecker;
    public static DownloadProgressHandleFactory sDownloadProgressHandleFactory;
    public static DownloadPushFactory sDownloadPushFactory;
    public static JSONObject sDownloadReverseExperimentValue;
    public static DownloadSettings sDownloadSettings;
    public static DownloadTLogger sDownloadTLogger;
    public static DownloadTaskQueueHandleFactory sDownloadTaskQueueHandleFactory;
    public static DownloadUIFactory sDownloadUIFactory;
    public static DownloadUserEventLogger sDownloadUserEventLogger;
    public static IDownloaderMonitor sDownloaderMonitor;
    public static IEncryptor sEncryptor;
    public static IAppDownloadMonitorListener sMonitorListener;
    public static IPackageChannelChecker sPackageChannelChecker;
    public static ITTDownloaderMonitor sTTDownloaderMonitor;

    public static String getSdkVersion() {
        return "1.7.0";
    }

    public static IApkUpdateHandler getApkUpdateHandler() {
        return sApkUpdateHandler;
    }

    public static AppInfo getAppInfo() {
        return sAppInfo;
    }

    public static AppStatusChangeListener getAppStatusChangeListener() {
        return sAppStatusChangeListener;
    }

    public static ICleanManager getCleanManager() {
        return sCleanManager;
    }

    public static IAdDownloadActionProvider getDownloadActionFactory() {
        return sAdDownloadActionProvider;
    }

    public static DownloadAutoInstallInterceptListener getDownloadAutoInstallInterceptListener() {
        return mDownloadAutoInstallInterceptListener;
    }

    public static DownloadBusinessInterceptor getDownloadBusinessInterceptor() {
        return sDownloadBusinessInterceptor;
    }

    public static IDownloadCertManager getDownloadCertManager() {
        return sDownloadCertManager;
    }

    public static IAdDownloadCheckerProvider getDownloadCheckerFactory() {
        return sAdDownloadCheckerProvider;
    }

    public static DownloadClearSpaceListener getDownloadClearSpaceListener() {
        return sDownloadClearSpaceListener;
    }

    public static DownloadComplianceDialogCallback getDownloadComplianceDialogCallback() {
        return sDownloadComplianceDialogCallback;
    }

    public static IDownloadCustomChecker getDownloadCustomChecker() {
        return sDownloadCustomChecker;
    }

    public static DownloadEventInterceptFactory getDownloadEventInterceptFactory() {
        return sDownloadEventInterceptFactory;
    }

    public static DownloadEventLogger getDownloadEventLogger() {
        return sDownloadEventLogger;
    }

    public static DownloadEventModelFactory getDownloadEventModelFactory() {
        return sDownloadEventModelFactory;
    }

    public static DownloadLoggerListener getDownloadLoggerListener() {
        return sDownloadLoggerListener;
    }

    public static DownloadNetworkFactory getDownloadNetworkFactory() {
        return sDownloadNetworkFactory;
    }

    public static DownloadPermissionChecker getDownloadPermissionChecker() {
        return sDownloadPermissionChecker;
    }

    public static DownloadProgressHandleFactory getDownloadProgressHandleFactory() {
        return sDownloadProgressHandleFactory;
    }

    public static JSONObject getDownloadReverseExperimentValue() {
        return sDownloadReverseExperimentValue;
    }

    public static DownloadTLogger getDownloadTLogger() {
        return sDownloadTLogger;
    }

    public static DownloadTaskQueueHandleFactory getDownloadTaskQueueHandleFactory() {
        return sDownloadTaskQueueHandleFactory;
    }

    public static DownloadUIFactory getDownloadUIFactory() {
        return sDownloadUIFactory;
    }

    public static DownloadUserEventLogger getDownloadUserEventLogger() {
        return sDownloadUserEventLogger;
    }

    public static IPackageChannelChecker getPackageChannelChecker() {
        return sPackageChannelChecker;
    }

    public static Context getContext() {
        Context context = sContext;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static DownloadBpeaCertFactory getDownloadBpeaCertFactory() {
        DownloadBpeaCertFactory downloadBpeaCertFactory = sDownloadBpeaCertFactory;
        if (downloadBpeaCertFactory == null) {
            return new DownloadBpeaCertFactory() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.7
                @Override // com.ss.android.download.api.config.DownloadBpeaCertFactory
                public void startActivityByBpea(Context context, Intent intent, int i) {
                    throw new IllegalStateException("请注入BPEA能力");
                }
            };
        }
        return downloadBpeaCertFactory;
    }

    public static DownloadPushFactory getDownloadPushFactory() {
        DownloadPushFactory downloadPushFactory = sDownloadPushFactory;
        if (downloadPushFactory == null) {
            return new DownloadPushFactory() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.6
                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushMarketDownloadRetainMessage(DownloadModel downloadModel) {
                    return false;
                }

                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushNonSubjectiveUnInstalledMessage(DownloadModel downloadModel) {
                    return false;
                }

                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushNonSubjectiveUnfinishedMessage(DownloadModel downloadModel) {
                    return false;
                }

                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushOrderDownloadRetainMessage(DownloadModel downloadModel, int i) {
                    return false;
                }

                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushUnInstalledMessage(DownloadModel downloadModel) {
                    return false;
                }

                @Override // com.ss.android.download.api.config.DownloadPushFactory
                public boolean pushUnfinishedMessage(DownloadModel downloadModel) {
                    return false;
                }
            };
        }
        return downloadPushFactory;
    }

    public static JSONObject getDownloadSettings() {
        DownloadSettings downloadSettings = sDownloadSettings;
        if (downloadSettings == null) {
            return EMPTY_JSON;
        }
        JSONObject jSONObject = downloadSettings.get();
        if (jSONObject == null) {
            return EMPTY_JSON;
        }
        return jSONObject;
    }

    public static IDownloaderMonitor getDownloaderMonitor() {
        if (sDownloaderMonitor == null) {
            sDownloaderMonitor = new IDownloaderMonitor() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.2
                @Override // com.ss.android.download.api.config.IDownloaderMonitor
                public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
                }

                @Override // com.ss.android.download.api.config.IDownloaderMonitor
                public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                }

                @Override // com.ss.android.download.api.config.IDownloaderMonitor
                public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
                }
            };
        }
        return sDownloaderMonitor;
    }

    public static IEncryptor getEncryptor() {
        IEncryptor iEncryptor = sEncryptor;
        if (iEncryptor == null) {
            return new IEncryptor() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.3
                @Override // com.ss.android.download.api.config.IEncryptor
                public byte[] encrypt(byte[] bArr, int i) {
                    return bArr;
                }
            };
        }
        return iEncryptor;
    }

    public static IAppDownloadMonitorListener getMonitorListener() {
        if (sMonitorListener == null) {
            sMonitorListener = new IAppDownloadMonitorListener() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.1
                @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener
                public void onAppDownloadMonitorSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
                }
            };
        }
        return sMonitorListener;
    }

    public static ITTDownloaderMonitor getTTMonitor() {
        if (sTTDownloaderMonitor == null) {
            sTTDownloaderMonitor = new ITTDownloaderMonitor() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.4
                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorDataError(String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorDataError(boolean z, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorDataError(boolean z, boolean z2, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorException(Throwable th, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorException(boolean z, Throwable th, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorException(boolean z, boolean z2, Throwable th, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorPathError(String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorPathError(boolean z, String str) {
                }

                @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
                public void monitorPathError(boolean z, boolean z2, String str) {
                }
            };
        }
        return sTTDownloaderMonitor;
    }

    public static boolean initCheck() {
        if (sDownloadEventLogger != null && sDownloadNetworkFactory != null && sDownloadSettings != null && sAppStatusChangeListener != null && sEncryptor != null) {
            return true;
        }
        return false;
    }

    public static void setApkUpdateHandler(IApkUpdateHandler iApkUpdateHandler) {
        sApkUpdateHandler = iApkUpdateHandler;
    }

    public static void setAppInfo(AppInfo appInfo) {
        sAppInfo = appInfo;
    }

    public static void setAppStatusChangeListener(AppStatusChangeListener appStatusChangeListener) {
        sAppStatusChangeListener = appStatusChangeListener;
    }

    public static void setCleanManager(ICleanManager iCleanManager) {
        sCleanManager = iCleanManager;
    }

    public static void setDownloadActionFactory(IAdDownloadActionProvider iAdDownloadActionProvider) {
        sAdDownloadActionProvider = iAdDownloadActionProvider;
    }

    public static void setDownloadAutoInstallInterceptListener(DownloadAutoInstallInterceptListener downloadAutoInstallInterceptListener) {
        mDownloadAutoInstallInterceptListener = downloadAutoInstallInterceptListener;
    }

    public static void setDownloadBpeaCertFactory(DownloadBpeaCertFactory downloadBpeaCertFactory) {
        sDownloadBpeaCertFactory = downloadBpeaCertFactory;
    }

    public static void setDownloadBusinessInterceptor(DownloadBusinessInterceptor downloadBusinessInterceptor) {
        sDownloadBusinessInterceptor = downloadBusinessInterceptor;
    }

    public static void setDownloadCheckerFactory(IAdDownloadCheckerProvider iAdDownloadCheckerProvider) {
        sAdDownloadCheckerProvider = iAdDownloadCheckerProvider;
    }

    public static void setDownloadClearSpaceListener(DownloadClearSpaceListener downloadClearSpaceListener) {
        sDownloadClearSpaceListener = downloadClearSpaceListener;
    }

    public static void setDownloadComplianceDialogCallback(DownloadComplianceDialogCallback downloadComplianceDialogCallback) {
        sDownloadComplianceDialogCallback = downloadComplianceDialogCallback;
    }

    public static void setDownloadCustomChecker(IDownloadCustomChecker iDownloadCustomChecker) {
        sDownloadCustomChecker = iDownloadCustomChecker;
    }

    public static void setDownloadEventInterceptFactory(DownloadEventInterceptFactory downloadEventInterceptFactory) {
        sDownloadEventInterceptFactory = downloadEventInterceptFactory;
    }

    public static void setDownloadEventLogger(DownloadEventLogger downloadEventLogger) {
        sDownloadEventLogger = downloadEventLogger;
    }

    public static void setDownloadEventModelFactory(DownloadEventModelFactory downloadEventModelFactory) {
        sDownloadEventModelFactory = downloadEventModelFactory;
    }

    public static void setDownloadLoggerListener(DownloadLoggerListener downloadLoggerListener) {
        sDownloadLoggerListener = downloadLoggerListener;
    }

    public static void setDownloadNetworkFactory(DownloadNetworkFactory downloadNetworkFactory) {
        sDownloadNetworkFactory = downloadNetworkFactory;
    }

    public static void setDownloadPermissionChecker(DownloadPermissionChecker downloadPermissionChecker) {
        sDownloadPermissionChecker = downloadPermissionChecker;
    }

    public static void setDownloadProgressHandleFactory(DownloadProgressHandleFactory downloadProgressHandleFactory) {
        sDownloadProgressHandleFactory = downloadProgressHandleFactory;
    }

    public static void setDownloadPushFactory(DownloadPushFactory downloadPushFactory) {
        sDownloadPushFactory = downloadPushFactory;
    }

    public static void setDownloadReverseExperimentValue(JSONObject jSONObject) {
        sDownloadReverseExperimentValue = jSONObject;
    }

    public static void setDownloadSettings(DownloadSettings downloadSettings) {
        sDownloadSettings = downloadSettings;
    }

    public static void setDownloadTLogger(DownloadTLogger downloadTLogger) {
        sDownloadTLogger = downloadTLogger;
    }

    public static void setDownloadTaskQueueHandleFactory(DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory) {
        sDownloadTaskQueueHandleFactory = downloadTaskQueueHandleFactory;
    }

    public static void setDownloadUIFactory(DownloadUIFactory downloadUIFactory) {
        sDownloadUIFactory = downloadUIFactory;
    }

    public static void setDownloadUserEventLogger(DownloadUserEventLogger downloadUserEventLogger) {
        sDownloadUserEventLogger = downloadUserEventLogger;
    }

    public static void setDownloaderMonitor(IDownloaderMonitor iDownloaderMonitor) {
        sDownloaderMonitor = iDownloaderMonitor;
    }

    public static void setEncryptor(IEncryptor iEncryptor) {
        sEncryptor = iEncryptor;
    }

    public static void setLogLevel(int i) {
        Logger.setLogLevel(i);
    }

    public static void setMonitorListener(IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        sMonitorListener = iAppDownloadMonitorListener;
    }

    public static void setPackageChannelChecker(IPackageChannelChecker iPackageChannelChecker) {
        sPackageChannelChecker = iPackageChannelChecker;
    }

    public static void setTTDownloaderMonitor(ITTDownloaderMonitor iTTDownloaderMonitor) {
        sTTDownloaderMonitor = iTTDownloaderMonitor;
    }

    public static void setFileProviderAuthority(String str) {
        AppDownloader.getInstance().setFileProviderAuthority(str);
    }

    public static void makeSureContext(Context context) {
        if (sContext == null && context != null && context.getApplicationContext() != null) {
            sContext = context.getApplicationContext();
        }
    }

    public static void setContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            sContext = context.getApplicationContext();
            return;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static void setDownloadCertManager(IDownloadCertManager iDownloadCertManager) {
        sDownloadCertManager = iDownloadCertManager;
        if (iDownloadCertManager != null) {
            AppDownloader.getInstance().setAppDownloadInterceptor(new IAppDownloadInterceptor() { // from class: com.ss.android.downloadlib.addownload.GlobalInfo.5
                @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
                public boolean intercept(AppTaskBuilder appTaskBuilder) {
                    return GlobalInfo.sDownloadCertManager.intercept(appTaskBuilder);
                }
            });
        }
    }
}
