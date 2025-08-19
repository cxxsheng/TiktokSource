package com.ss.android.downloadlib;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.DownloadConfigure;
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
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.OriginUrlCache;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.downloader.ApkUpdateManager;
import com.ss.android.downloadlib.event.SdkEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadFileUriProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.appdownloader.util.SecurityUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.DownloaderBuilder;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadConfigureImpl implements DownloadConfigure {
    public static final String TAG = "DownloadConfigureImpl";

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setInstallGuideViewListener(IInstallGuideViewListener iInstallGuideViewListener) {
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public void configEnd() {
        if (!GlobalInfo.initCheck()) {
            TTDownloaderMonitor.inst().monitorDataError("ttdownloader init error");
        }
        GlobalInfo.setTTDownloaderMonitor(TTDownloaderMonitor.inst());
        AppDownloader.getInstance().setOpenInstallerListener(AdDownloadCompletedEventHandlerImpl.getInstance());
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.DownloadConfigureImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RomUtils.check("");
                if (RomUtils.aboveMiuiV12()) {
                    com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.setNotAutoRebootService(true);
                }
                if (GlobalInfo.getDownloadSettings().optInt("enable_exclude_security_utils_init", 0) == 0) {
                    SecurityUtils.init(GlobalInfo.getContext());
                }
                DownloadConfigureImpl.this.reportSdkSessionLaunch();
            }
        });
        OrderDownloader.getInstance();
        if (GlobalInfo.getDownloadSettings().optInt("pre_init_origincache", 0) == 1) {
            OriginUrlCache.getInstance();
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.DownloadConfigureImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadAdRuntimeInitializer.INSTANCE.innerInit(GlobalInfo.getDownloadSettings());
            }
        }, 8000L);
    }

    public void reportSdkSessionLaunch() {
        String appVersion;
        String versionCode;
        AppInfo appUserInfo;
        try {
            JSONObject jSONObject = new JSONObject();
            IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
            if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
                appVersion = appUserInfo.getAppVersion();
                versionCode = appUserInfo.getVersionCode();
            } else {
                appVersion = "0";
                versionCode = "0";
            }
            ToolUtils.safePut(jSONObject, "sdk_aid", 6103);
            ToolUtils.safePut(jSONObject, "sdk_version", "5.2.0");
            ToolUtils.safePut(jSONObject, Constants.EXTRA_KEY_APP_VERSION, appVersion);
            ToolUtils.safePut(jSONObject, "update_version_code", versionCode);
            ToolUtils.safePut(jSONObject, "os_version", RomUtils.getVersion());
            SdkEventHandler.getInstance().sendV3Event("sdk_session_launch", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.DownloadConfigureImpl", "reportSdkSessionLaunch", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "DownloadConfigureImpl reportSdkSessionLaunch");
        }
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setApkUpdateHandler(IApkUpdateHandler iApkUpdateHandler) {
        GlobalInfo.setApkUpdateHandler(iApkUpdateHandler);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setAppInfo(AppInfo appInfo) {
        GlobalInfo.setAppInfo(appInfo);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setCleanManager(ICleanManager iCleanManager) {
        GlobalInfo.setCleanManager(iCleanManager);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadActionFactory(IAdDownloadActionProvider iAdDownloadActionProvider) {
        GlobalInfo.setDownloadActionFactory(iAdDownloadActionProvider);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadAutoInstallInterceptListener(DownloadAutoInstallInterceptListener downloadAutoInstallInterceptListener) {
        GlobalInfo.setDownloadAutoInstallInterceptListener(downloadAutoInstallInterceptListener);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadBpeaCertFactory(DownloadBpeaCertFactory downloadBpeaCertFactory) {
        GlobalInfo.setDownloadBpeaCertFactory(downloadBpeaCertFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadBusinessInterceptor(DownloadBusinessInterceptor downloadBusinessInterceptor) {
        GlobalInfo.setDownloadBusinessInterceptor(downloadBusinessInterceptor);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadCertManager(IDownloadCertManager iDownloadCertManager) {
        GlobalInfo.setDownloadCertManager(iDownloadCertManager);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadCheckerFactory(IAdDownloadCheckerProvider iAdDownloadCheckerProvider) {
        GlobalInfo.setDownloadCheckerFactory(iAdDownloadCheckerProvider);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadClearSpaceListener(DownloadClearSpaceListener downloadClearSpaceListener) {
        GlobalInfo.setDownloadClearSpaceListener(downloadClearSpaceListener);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadComplianceDialogCallback(DownloadComplianceDialogCallback downloadComplianceDialogCallback) {
        GlobalInfo.setDownloadComplianceDialogCallback(downloadComplianceDialogCallback);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadEventInterceptFactory(DownloadEventInterceptFactory downloadEventInterceptFactory) {
        GlobalInfo.setDownloadEventInterceptFactory(downloadEventInterceptFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadEventModelFactory(DownloadEventModelFactory downloadEventModelFactory) {
        GlobalInfo.setDownloadEventModelFactory(downloadEventModelFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadLoggerListener(DownloadLoggerListener downloadLoggerListener) {
        GlobalInfo.setDownloadLoggerListener(downloadLoggerListener);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadNetworkFactory(DownloadNetworkFactory downloadNetworkFactory) {
        GlobalInfo.setDownloadNetworkFactory(downloadNetworkFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadPermissionChecker(DownloadPermissionChecker downloadPermissionChecker) {
        GlobalInfo.setDownloadPermissionChecker(downloadPermissionChecker);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadProgressHandleFactory(DownloadProgressHandleFactory downloadProgressHandleFactory) {
        GlobalInfo.setDownloadProgressHandleFactory(downloadProgressHandleFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadPushFactory(DownloadPushFactory downloadPushFactory) {
        GlobalInfo.setDownloadPushFactory(downloadPushFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadSettings(DownloadSettings downloadSettings) {
        GlobalInfo.setDownloadSettings(downloadSettings);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadTLogger(DownloadTLogger downloadTLogger) {
        GlobalInfo.setDownloadTLogger(downloadTLogger);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadTaskQueueHandleFactory(DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory) {
        GlobalInfo.setDownloadTaskQueueHandleFactory(downloadTaskQueueHandleFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadUIFactory(DownloadUIFactory downloadUIFactory) {
        GlobalInfo.setDownloadUIFactory(downloadUIFactory);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadUserEventLogger(DownloadUserEventLogger downloadUserEventLogger) {
        GlobalInfo.setDownloadUserEventLogger(downloadUserEventLogger);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloaderMonitor(IDownloaderMonitor iDownloaderMonitor) {
        GlobalInfo.setDownloaderMonitor(iDownloaderMonitor);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setEncryptor(IEncryptor iEncryptor) {
        GlobalInfo.setEncryptor(iEncryptor);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setEventLogger(DownloadEventLogger downloadEventLogger) {
        GlobalInfo.setDownloadEventLogger(downloadEventLogger);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setFileProviderAuthority(String str) {
        GlobalInfo.setFileProviderAuthority(str);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setLogLevel(int i) {
        GlobalInfo.setLogLevel(i);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setPackageChannelChecker(IPackageChannelChecker iPackageChannelChecker) {
        GlobalInfo.setPackageChannelChecker(iPackageChannelChecker);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setAppDownloadFileUriProvider(IAppDownloadFileUriProvider iAppDownloadFileUriProvider) {
        AppDownloader.getInstance().setAppFileUriProvider(iAppDownloadFileUriProvider);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setUseReflectParseRes(boolean z) {
        AppDownloader.getInstance().setUseReflectParseRes(z);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setAppStatusChangeListener(final AppStatusChangeListener appStatusChangeListener) {
        GlobalInfo.setAppStatusChangeListener(appStatusChangeListener);
        AppStatusManager.getInstance().setInnerAppStatusChangeCaller(new AppStatusManager.InnerAppStatusChangeCaller() { // from class: com.ss.android.downloadlib.DownloadConfigureImpl.1
            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.InnerAppStatusChangeCaller
            public boolean isAppInBackground() {
                return appStatusChangeListener.isAppInBackground();
            }
        });
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure setDownloadMonitorListener(IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        GlobalInfo.setMonitorListener(iAppDownloadMonitorListener);
        AppDownloader.getInstance().setAppDownloadMonitorListener(iAppDownloadMonitorListener);
        return this;
    }

    @Override // com.ss.android.download.api.DownloadConfigure
    public DownloadConfigure initDownloader(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder.getNotificationClickCallback() == null) {
            downloaderBuilder.notificationClickCallback(new INotificationClickCallback() { // from class: com.ss.android.downloadlib.DownloadConfigureImpl.2
                @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                public boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
                    return false;
                }

                private boolean handleJumpWhenUnSuccess(DownloadInfo downloadInfo) {
                    String notificationJumpUrl;
                    IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
                    if (iAdDownloadActionProvider != null) {
                        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                        if (nativeModelByInfo != null && nativeModelByInfo.isAd()) {
                            notificationJumpUrl = DownloadSetting.obtain(downloadInfo.getId()).optString("ad_notification_jump_url", null);
                        } else {
                            notificationJumpUrl = DownloadInsideHelper.getNotificationJumpUrl(downloadInfo);
                        }
                        if (!TextUtils.isEmpty(notificationJumpUrl)) {
                            return iAdDownloadActionProvider.openUrl(GlobalInfo.getContext(), notificationJumpUrl);
                        }
                        return false;
                    }
                    return false;
                }

                @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                public boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
                    if (downloadInfo == null) {
                        return false;
                    }
                    NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                    if (nativeModelByInfo != null) {
                        TTDownloaderLogger.INSTANCE.innerLogD(DownloadConfigureImpl.TAG, "onClickWhenInstalled", "通知栏调起,命中调起融合实验");
                        AdInstalledAppOpenSubManager.getInstance().tryAppLink(nativeModelByInfo, 2, downloadInfo.getPackageName(), GlobalInfo.getContext());
                    } else {
                        OpenAppUtils.tryOpenByPackage(downloadInfo.getPackageName());
                    }
                    DownloadNotificationManager.getInstance().cancelNotification(downloadInfo.getId());
                    return true;
                }

                @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                public boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
                    DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
                    if (downloadSettingObtain.optInt("notification_opt_2") == 1) {
                        if (downloadInfo.getStatus() == -2) {
                            DownloadHandlerService.handleActionClickWithoutType(GlobalInfo.getContext(), downloadInfo, AppDownloader.getInstance().getAppDownloadEventHandler(), Downloader.getInstance(GlobalInfo.getContext()).getDownloadNotificationEventListener(downloadInfo.getId()));
                        }
                        return true;
                    }
                    boolean zHandleJumpWhenUnSuccess = handleJumpWhenUnSuccess(downloadInfo);
                    if (downloadSettingObtain.optInt("disable_delete_dialog", 0) == 1) {
                        return true;
                    }
                    return zHandleJumpWhenUnSuccess;
                }
            });
        }
        downloaderBuilder.addDownloadCompleteHandler(new ApkUpdateManager());
        Downloader.initOrCover(downloaderBuilder, true);
        return this;
    }
}
