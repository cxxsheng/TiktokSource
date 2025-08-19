package com.ss.android.socialbase.appdownloader;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.AppGlobalListenerAdaptor;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadFileUriProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallMonitorListener;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.depend.IAppStatusChangeListener;
import com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.socialbase.appdownloader.depend.IDownloadNotificationBuilder;
import com.ss.android.socialbase.appdownloader.depend.IPrivacyPolicyCallback;
import com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener;
import com.ss.android.socialbase.appdownloader.impls.DefaultDownloadLaunchHandler;
import com.ss.android.socialbase.appdownloader.notification.IMockNotificationProgressHandler;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService;
import com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService;
import com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.depend.GlobalListenerAdaptor;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.IInstallAppHandler;
import com.ss.android.socialbase.downloader.depend.IOpenInstallerListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppDownloader {
    public IAppDownloadDepend appDownloadDepend;
    public IAppDownloadEventHandler appDownloadEventHandler;
    public IAppDownloadInterceptor appDownloadInterceptor;
    public IAppDownloadLaunchResumeListener appDownloadLaunchResumeListener;
    public IAppDownloadMonitorListener appDownloadMonitorListener;
    public IDownloadNotificationBuilder appDownloadNotificationBuilder;
    public IAppDownloadFileUriProvider appFileUriProvider;
    public IDownloadAppInstallHandler appInstallHandler;
    public IAppInstallMonitorListener appInstallMonitorListener;
    public IBeforeAppInstallInterceptor beforeAppInstallInterceptor;
    public String fileProviderAuthority;
    public IInstallAppHandler installAppHandler;
    public IAppInstallStatsReporter mAppInstallStatsReporter;
    public Handler mainThreadHandler;
    public IMockNotificationProgressHandler mockNotificationProgressHandler;
    public String notificationChannelId;
    public IOpenInstallerListener openInstallerListener;
    public IPrivacyPolicyCallback privacyPolicyCallback;
    public boolean useReflectParseRes;
    public static final String TAG = "AppDownloader";
    public static volatile AppDownloader instance = null;
    public static boolean isInited = false;
    public static boolean enableAppInstallDownloadReceiver = false;

    public IAppStatusChangeListener getAppStatusChangeListener() {
        return null;
    }

    public void preconnect(int i, String str, String str2, List<HttpHeader> list, boolean z, boolean z2) {
    }

    public void setAppStatusChangeListener(IAppStatusChangeListener iAppStatusChangeListener) {
    }

    public static boolean isEnableAppInstallDownloadReceiver() {
        return enableAppInstallDownloadReceiver;
    }

    public IAppDownloadDepend getAppDownloadDepend() {
        return this.appDownloadDepend;
    }

    public IAppDownloadEventHandler getAppDownloadEventHandler() {
        return this.appDownloadEventHandler;
    }

    public IAppDownloadLaunchResumeListener getAppDownloadLaunchResumeListener() {
        return this.appDownloadLaunchResumeListener;
    }

    public IAppDownloadMonitorListener getAppDownloadMonitorListener() {
        return this.appDownloadMonitorListener;
    }

    public IDownloadNotificationBuilder getAppDownloadNotificationBuilder() {
        return this.appDownloadNotificationBuilder;
    }

    public IAppDownloadFileUriProvider getAppFileUriProvider() {
        return this.appFileUriProvider;
    }

    public IDownloadAppInstallHandler getAppInstallHandler() {
        return this.appInstallHandler;
    }

    public IAppInstallMonitorListener getAppInstallMonitorListener() {
        return this.appInstallMonitorListener;
    }

    public IAppInstallStatsReporter getAppInstallStatsReporter() {
        return this.mAppInstallStatsReporter;
    }

    public IBeforeAppInstallInterceptor getBeforeAppInstallInterceptor() {
        return this.beforeAppInstallInterceptor;
    }

    public String getFileProviderAuthority() {
        return this.fileProviderAuthority;
    }

    public IInstallAppHandler getInstallAppHandler() {
        return this.installAppHandler;
    }

    public IMockNotificationProgressHandler getMockNotificationProgressHandler() {
        return this.mockNotificationProgressHandler;
    }

    public String getNotificationChannelId() {
        return this.notificationChannelId;
    }

    public IOpenInstallerListener getOpenInstallerListener() {
        return this.openInstallerListener;
    }

    public IPrivacyPolicyCallback getPrivacyPolicyCallback() {
        return this.privacyPolicyCallback;
    }

    public boolean useReflectParseRes() {
        return this.useReflectParseRes;
    }

    private void initRetryScheduler() {
        RetryScheduler.getInstance().setRetryScheduleHandler(new RetryScheduler.RetryScheduleHandler() { // from class: com.ss.android.socialbase.appdownloader.AppDownloader.1
            @Override // com.ss.android.socialbase.downloader.impls.RetryScheduler.RetryScheduleHandler
            public void cancelRetry(int i) {
                RetryJobSchedulerService.tryCancelScheduleRetry(i);
            }

            @Override // com.ss.android.socialbase.downloader.impls.RetryScheduler.RetryScheduleHandler
            public void scheduleRetry(DownloadInfo downloadInfo, long j, boolean z, int i) {
                RetryJobSchedulerService.tryStartScheduleRetry(downloadInfo, j, z, i);
            }
        });
    }

    private void registerDownloadReceiver() {
        ((IDownloadReceiverService) AppDownloadServiceManager.getService(IDownloadReceiverService.class)).registerDownloadReceiver();
    }

    public File getGlobalSaveDir() {
        return Downloader.getInstance(DownloadComponentManager.getAppContext()).getGlobalSaveDir();
    }

    public int getMaxFailedNotificationShowCount() {
        return DownloadComponentManager.getDownloadSetting().optInt("failed_resume_max_count", 0);
    }

    public int getMaxUnInstallNotificationShowCount() {
        return DownloadComponentManager.getDownloadSetting().optInt("uninstall_resume_max_count", 0);
    }

    public IReserveWifiStatusListener getReserveWifiStatusListener() {
        return Downloader.getInstance(DownloadComponentManager.getAppContext()).getReserveWifiStatusListener();
    }

    public void unRegisterDownloadReceiver() {
        ((IDownloadReceiverService) AppDownloadServiceManager.getService(IDownloadReceiverService.class)).unRegisterDownloadReceiver();
    }

    public static AppDownloader getInstance() {
        if (instance == null) {
            synchronized (AppDownloader.class) {
                if (instance == null) {
                    instance = new AppDownloader();
                }
            }
        }
        return instance;
    }

    private synchronized Handler getMainThreadHandler() {
        if (this.mainThreadHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppDownloader_getMainThreadHandler_mainThreadHandler");
            this.mainThreadHandler = transmitHandler;
        }
        return this.mainThreadHandler;
    }

    public List<DownloadInfo> getAllAppDownloadInfos() {
        return ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).getDownloadInfosByFilters("application/vnd.android.package-archive", ".apk");
    }

    public long getMinResumeFailedIntervalTime() {
        return ((long) DownloadComponentManager.getDownloadSetting().optDouble("failed_resume_min_hours", 12.0d)) * 3600000;
    }

    public long getMinResumeUnInstallIntervalTime() {
        return ((long) DownloadComponentManager.getDownloadSetting().optDouble("uninstall_resume_min_hours", 12.0d)) * 3600000;
    }

    public static void setEnableAppInstallDownloadReceiver(boolean z) {
        enableAppInstallDownloadReceiver = z;
    }

    public void setAppDownloadNotificationBuilder(IDownloadNotificationBuilder iDownloadNotificationBuilder) {
        this.appDownloadNotificationBuilder = iDownloadNotificationBuilder;
    }

    public void setAppFileUriProvider(IAppDownloadFileUriProvider iAppDownloadFileUriProvider) {
        this.appFileUriProvider = iAppDownloadFileUriProvider;
    }

    public void setAppInstallHandler(IDownloadAppInstallHandler iDownloadAppInstallHandler) {
        this.appInstallHandler = iDownloadAppInstallHandler;
    }

    public void setAppInstallMonitorListener(IAppInstallMonitorListener iAppInstallMonitorListener) {
        this.appInstallMonitorListener = iAppInstallMonitorListener;
    }

    public void setAppInstallStatsReporter(IAppInstallStatsReporter iAppInstallStatsReporter) {
        AppInstallStatsReporter.setReporter(iAppInstallStatsReporter);
    }

    public void setInstallAppHandler(IInstallAppHandler iInstallAppHandler) {
        this.installAppHandler = iInstallAppHandler;
    }

    public void setNotificationChannelId(String str) {
        this.notificationChannelId = str;
    }

    public void setPrivacyPolicyCallback(IPrivacyPolicyCallback iPrivacyPolicyCallback) {
        this.privacyPolicyCallback = iPrivacyPolicyCallback;
    }

    public void setUseReflectParseRes(boolean z) {
        this.useReflectParseRes = z;
    }

    public void setAppDownloadEventHandler(IAppDownloadEventHandler iAppDownloadEventHandler) {
        this.appDownloadEventHandler = AppGlobalListenerAdaptor.addListener(iAppDownloadEventHandler);
    }

    public void setAppDownloadInterceptor(IAppDownloadInterceptor iAppDownloadInterceptor) {
        this.appDownloadInterceptor = AppGlobalListenerAdaptor.addListener(iAppDownloadInterceptor);
    }

    public void setAppDownloadLaunchResumeListener(IAppDownloadLaunchResumeListener iAppDownloadLaunchResumeListener) {
        this.appDownloadLaunchResumeListener = AppGlobalListenerAdaptor.addListener(iAppDownloadLaunchResumeListener);
    }

    public void setAppDownloadMonitorListener(IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        this.appDownloadMonitorListener = AppGlobalListenerAdaptor.addListener(iAppDownloadMonitorListener);
    }

    public void setBeforeAppInstallInterceptor(IBeforeAppInstallInterceptor iBeforeAppInstallInterceptor) {
        this.beforeAppInstallInterceptor = AppGlobalListenerAdaptor.addListener(iBeforeAppInstallInterceptor);
    }

    public void setMockNotificationProgressHandler(IMockNotificationProgressHandler iMockNotificationProgressHandler) {
        this.mockNotificationProgressHandler = AppGlobalListenerAdaptor.addListener(iMockNotificationProgressHandler);
    }

    public void setOpenInstallerListener(IOpenInstallerListener iOpenInstallerListener) {
        this.openInstallerListener = GlobalListenerAdaptor.addListener(iOpenInstallerListener);
    }

    private IDownloadNotificationEventListener createNotificationEventListener(final IAppDownloadEventListener iAppDownloadEventListener) {
        if (iAppDownloadEventListener == null) {
            return null;
        }
        return new IDownloadNotificationEventListener() { // from class: com.ss.android.socialbase.appdownloader.AppDownloader.4
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public String getNotifyProcessName() {
                return iAppDownloadEventListener.getNotifyProcessName();
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public boolean interceptAfterNotificationSuccess(boolean z) {
                return iAppDownloadEventListener.installIntercept(z);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public void onNotificationEvent(int i, DownloadInfo downloadInfo, String str, String str2) {
                if (i != 1 && i != 3) {
                    switch (i) {
                        case 8:
                            iAppDownloadEventListener.onAppInstallError(i, downloadInfo.getPackageName(), str, str2);
                            break;
                        case 9:
                            iAppDownloadEventListener.onAppInstalled(DownloadComponentManager.getAppContext(), str);
                            break;
                        case 10:
                            iAppDownloadEventListener.onAppDownloadCancel(downloadInfo);
                            break;
                    }
                    return;
                }
                iAppDownloadEventListener.onAppDownloadEvent(i, str, downloadInfo.getStatus(), downloadInfo.getDownloadTime());
            }
        };
    }

    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(Context context) {
        return Downloader.getInstance(context).getDownloadingDownloadInfosWithMimeType("application/vnd.android.package-archive");
    }

    public List<DownloadInfo> getUnCompletedDownloadAppInfos(Context context) {
        return Downloader.getInstance(context).getUnCompletedDownloadInfosWithMimeType("application/vnd.android.package-archive");
    }

    public void setAppDownloadDepend(IAppDownloadDepend iAppDownloadDepend) {
        if (iAppDownloadDepend == null) {
            return;
        }
        this.appDownloadDepend = AppGlobalListenerAdaptor.addListener(iAppDownloadDepend);
    }

    public void setAppInstallDetectorListener(IAppInstallDetectorListener iAppInstallDetectorListener) {
        ((IDownloadAppInstallService) AppDownloadServiceManager.getService(IDownloadAppInstallService.class)).setAppInstallDetectorListener(iAppInstallDetectorListener);
    }

    public void setDefaultSavePath(String str) {
        Downloader.getInstance(DownloadComponentManager.getAppContext()).setDefaultSavePath(str);
    }

    public void setDefaultSaveTempPath(String str) {
        Downloader.getInstance(DownloadComponentManager.getAppContext()).setDefaultSaveTempPath(str);
    }

    public void setReserveWifiStatusListener(IReserveWifiStatusListener iReserveWifiStatusListener) {
        Downloader.getInstance(DownloadComponentManager.getAppContext()).setReserveWifiStatusListener(iReserveWifiStatusListener);
    }

    public void setTempAppInstallDownloadReceiverListener(ITempAppInstallDownloadReceiverListener iTempAppInstallDownloadReceiverListener) {
        ((IDownloadReceiverService) AppDownloadServiceManager.getService(IDownloadReceiverService.class)).setTempAppInstallDownloadReceiverListener(iTempAppInstallDownloadReceiverListener);
    }

    public void tryRegisterTempAppInstallDownloadReceiver(int i) {
        ((IDownloadReceiverService) AppDownloadServiceManager.getService(IDownloadReceiverService.class)).tryRegisterTempAppInstallDownloadReceiver(i);
    }

    private void initInner(Context context) {
        if (context != null && !isInited) {
            DownloadConstants.setMimeApk("application/vnd.android.package-archive");
            DownloadComponentManager.setAppContext(context);
            DownloadComponentManager.setDownloadLaunchHandler(new DefaultDownloadLaunchHandler());
            registerDownloadReceiver();
            initRetryScheduler();
            isInited = true;
        }
    }

    public void setMaxResumeFailedNotificationShowCount(int i) throws JSONException {
        if (i < 0) {
            i = 0;
        }
        try {
            DownloadComponentManager.getDownloadSetting().put("failed_resume_max_count", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloader", "setMaxResumeFailedNotificationShowCount", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setMaxResumeUnInstallNotificationShowCount(int i) throws JSONException {
        if (i < 0) {
            i = 0;
        }
        try {
            DownloadComponentManager.getDownloadSetting().put("uninstall_resume_max_count", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloader", "setMaxResumeUnInstallNotificationShowCount", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setFileProviderAuthority(String str) {
        if (Logger.debug()) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileProviderAuthority: ");
            sb.append(str);
            Logger.globalDebug(str2, "setFileProviderAuthority", StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.fileProviderAuthority = str;
    }

    public void setMinResumeFailedIntervalTime(long j) throws JSONException {
        if (j < 0) {
            j = 0;
        }
        try {
            DownloadComponentManager.getDownloadSetting().put("failed_resume_min_hours", j / 3600000.0d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloader", "setMinResumeFailedIntervalTime", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setMinResumeUnInstallIntervalTime(long j) throws JSONException {
        if (j < 0) {
            j = 0;
        }
        try {
            DownloadComponentManager.getDownloadSetting().put("uninstall_resume_min_hours", j / 3600000.0d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloader", "setMinResumeUnInstallIntervalTime", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> putDefaultUa(java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r9) {
        /*
            r8 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r4 = "User-Agent"
            r7 = 0
            if (r9 == 0) goto L54
            int r0 = r9.size()
            if (r0 <= 0) goto L54
            java.util.Iterator r6 = r9.iterator()
        L14:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r3 = r6.next()
            com.ss.android.socialbase.downloader.model.HttpHeader r3 = (com.ss.android.socialbase.downloader.model.HttpHeader) r3
            if (r3 == 0) goto L14
            java.lang.String r0 = r3.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L14
            java.lang.String r0 = r3.getValue()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L14
            java.lang.String r0 = r3.getName()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L41
            r7 = 1
        L41:
            com.ss.android.socialbase.downloader.model.HttpHeader r2 = new com.ss.android.socialbase.downloader.model.HttpHeader
            java.lang.String r1 = r3.getName()
            java.lang.String r0 = r3.getValue()
            r2.<init>(r1, r0)
            r5.add(r2)
            goto L14
        L52:
            if (r7 != 0) goto L5e
        L54:
            com.ss.android.socialbase.downloader.model.HttpHeader r1 = new com.ss.android.socialbase.downloader.model.HttpHeader
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.constants.Constants.DEFAULT_USER_AGENT
            r1.<init>(r4, r0)
            r5.add(r1)
        L5e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AppDownloader.putDefaultUa(java.util.List):java.util.List");
    }

    private void requestNotificationPermission(int i) {
        Context appContext;
        if (Build.VERSION.SDK_INT < 33 || DownloadSetting.obtain(i).optInt("enable_target_34") <= 0 || (appContext = DownloadComponentManager.getAppContext()) == null) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) appContext.getSystemService("notification");
            if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
                Intent intent = new Intent(appContext, (Class<?>) DownloadHandleNotificationActivity.class);
                intent.setAction("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION");
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContext, intent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloader", "requestNotificationPermission", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError(TAG, "requestNotificationPermission", "Error2:" + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0 A[Catch: all -> 0x0186, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0186, blocks: (B:31:0x008e, B:33:0x0096, B:35:0x00a2, B:38:0x00b0, B:55:0x010f, B:57:0x0115, B:62:0x012a, B:64:0x0130, B:66:0x0136, B:68:0x013c, B:69:0x0146, B:72:0x0163, B:75:0x0172, B:76:0x0176, B:78:0x017c, B:50:0x00ec, B:48:0x00de), top: B:152:0x008e, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cd A[Catch: all -> 0x038b, TRY_LEAVE, TryCatch #5 {all -> 0x038b, blocks: (B:96:0x01c5, B:99:0x01cd), top: B:158:0x01c5 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int addDownloadTask(com.ss.android.socialbase.appdownloader.AppTaskBuilder r35) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AppDownloader.addDownloadTask(com.ss.android.socialbase.appdownloader.AppTaskBuilder):int");
    }

    public static Pair<Intent, Boolean> createHandlerIntent(Context context, int i) {
        return createHandlerIntent(context, i, false);
    }

    public void init(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.fileProviderAuthority = str;
        }
        initInner(context);
    }

    public static boolean startInstall(Context context, int i) {
        if (AppInstallStatsReporter.isEnabled()) {
            AppInstallStatsReporter.addStats(i, "AppDownloader_startInstall", "Run");
        }
        if (AppDownloadUtils.startViewIntent(context, i, true) == 1) {
            return true;
        }
        return false;
    }

    public String getMimeType(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str.endsWith(".apk") && !AppDownloadUtils.isApkMineType(str2)) {
            return "application/vnd.android.package-archive";
        }
        return str2;
    }

    public void setAppDownloadEventListener(int i, IAppDownloadEventListener iAppDownloadEventListener) {
        if (iAppDownloadEventListener == null) {
            return;
        }
        Downloader.getInstance(DownloadComponentManager.getAppContext()).setDownloadNotificationEventListener(i, createNotificationEventListener(iAppDownloadEventListener));
    }

    private DownloadInfo getDownloadInfoByUrlWithAntiHijack(Context context, String str) {
        List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(str);
        if (downloadInfoList != null) {
            for (DownloadInfo downloadInfo : downloadInfoList) {
                if (downloadInfo != null && (downloadInfo.isSavePathRedirected() || (DownloadFileUtils.isExternalDownloadEnabled() && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())))) {
                    return downloadInfo;
                }
            }
            return null;
        }
        return null;
    }

    public DownloadInfo getAppDownloadInfo(Context context, String str) {
        DownloadInfo downloadInfoInDir;
        DownloadInfo downloadInfoInDir2;
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                DownloadInfo downloadInfoInDir3 = getDownloadInfoInDir(context, str, DownloadDirUtils.getGlobalSavePath());
                if (downloadInfoInDir3 == null) {
                    if (Build.VERSION.SDK_INT >= 30 || (downloadInfoInDir2 = getDownloadInfoInDir(context, str, DownloadDirUtils.getDefaultExtPublicPath())) == null) {
                        DownloadInfo downloadInfoInDir4 = getDownloadInfoInDir(context, str, DownloadDirUtils.getDefaultExtPrivatePath());
                        if (downloadInfoInDir4 == null) {
                            if (Build.VERSION.SDK_INT >= 30 || (downloadInfoInDir = getDownloadInfoInDir(context, str, DownloadDirUtils.getExtPublicDownloadPath())) == null) {
                                DownloadInfo downloadInfoInDir5 = getDownloadInfoInDir(context, str, DownloadDirUtils.getDefaultDataPath());
                                if (downloadInfoInDir5 == null) {
                                    return getDownloadInfoByUrlWithAntiHijack(context, str);
                                }
                                return downloadInfoInDir5;
                            }
                            return downloadInfoInDir;
                        }
                        return downloadInfoInDir4;
                    }
                    return downloadInfoInDir2;
                }
                return downloadInfoInDir3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloader", "getAppDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError(TAG, "getAppDownloadInfo", "Error: " + th);
            }
        }
        return null;
    }

    public int getDownloadId(Context context, String str) {
        String path;
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                DownloadInfo appDownloadInfo = getAppDownloadInfo(context, str);
                if (appDownloadInfo != null) {
                    return appDownloadInfo.getId();
                }
                try {
                    path = AppDownloadUtils.getAppDownloadPath();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloader", "getDownloadId", "java/lang/Throwable", ProfileManager.VERSION);
                    path = null;
                }
                if (TextUtils.isEmpty(path)) {
                    path = DownloadDirUtils.getFilesDir(context, false).getPath();
                }
                return Downloader.getInstance(context).getDownloadId(str, path);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.AppDownloader", "getDownloadId", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError(TAG, "getDownloadId", "Error: " + th2);
            }
        }
        return 0;
    }

    public void startAppInstallDetector(Context context, PackageInfo packageInfo, JSONObject jSONObject) {
        ((IDownloadAppInstallService) AppDownloadServiceManager.getService(IDownloadAppInstallService.class)).startAppInstallDetector(context, packageInfo, jSONObject);
    }

    private DownloadInfo getDownloadInfoInDir(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return Downloader.getInstance(context).getDownloadInfo(str, str2);
        }
        return null;
    }

    public static PendingIntent getHandlerPendingIntent(Context context, Pair<Intent, Boolean> pair, int i) {
        if (((Boolean) pair.second).booleanValue()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, (Intent) pair.first, 201326592);
        }
        return PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }

    public static Pair<Intent, Boolean> createHandlerIntent(Context context, int i, boolean z) {
        Pair<Intent, Boolean> pair;
        if (Build.VERSION.SDK_INT >= 31 && DownloadSetting.obtain(i).optInt("enable_target_34") > 0 && !z) {
            pair = new Pair<>(new Intent(context, (Class<?>) DownloadHandleNotificationActivity.class), Boolean.TRUE);
        } else {
            pair = new Pair<>(new Intent(context, (Class<?>) DownloadHandlerService.class), Boolean.FALSE);
        }
        if (DownloadUtils.optimizeMultiProcess() && !DownloadHelper.isMainProcess()) {
            ((Intent) pair.first).putExtra("extra_notification_pid", DownloadUtils.getPid());
        }
        return pair;
    }

    public void handleStatusClick(Context context, int i, int i2) {
        try {
            if (i2 != -4) {
                if (i2 != -3) {
                    if (i2 != -2) {
                        if (i2 != -1) {
                            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5 && i2 != 8) {
                                return;
                            }
                            Downloader.getInstance(context).pause(i);
                            return;
                        }
                    } else {
                        Downloader.getInstance(context).resume(i);
                        return;
                    }
                } else {
                    if (AppInstallStatsReporter.isEnabled()) {
                        AppInstallStatsReporter.addStats(i, "AppDownloader_handleStatusClick", "Run");
                    }
                    AppDownloadUtils.startViewIntent(context, i, true);
                    return;
                }
            }
            Downloader.getInstance(context).restart(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloader", "hstacl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void handleIntercept(AppTaskBuilder appTaskBuilder, DownloadTask downloadTask, final IDownloadListener iDownloadListener, final IDownloadListener iDownloadListener2) {
        final DownloadInfo downloadInfoBuildDownloadInfo = downloadTask.buildDownloadInfo();
        downloadInfoBuildDownloadInfo.setStatus(-1);
        downloadInfoBuildDownloadInfo.setInterceptFlag(0);
        if (Logger.debugScene(downloadInfoBuildDownloadInfo)) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Intercept: ");
            sb.append(appTaskBuilder.getUrl());
            Logger.taskDebug(str, downloadInfoBuildDownloadInfo, "handleIntercept", StringBuilderCache.release(sb));
        }
        getMainThreadHandler().post(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.AppDownloader.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IDownloadListener iDownloadListener3;
                IDownloadListener iDownloadListener4 = iDownloadListener;
                if (iDownloadListener4 != null) {
                    iDownloadListener4.onFailed(downloadInfoBuildDownloadInfo, new BaseException(1085, "AppDownloader Intercept"));
                }
                if ((downloadInfoBuildDownloadInfo.canShowNotification() || downloadInfoBuildDownloadInfo.isAutoInstallWithoutNotification()) && (iDownloadListener3 = iDownloadListener2) != null) {
                    iDownloadListener3.onFailed(downloadInfoBuildDownloadInfo, new BaseException(1085, "AppDownloader Intercept"));
                }
            }
        });
    }

    public void init(Context context, String str, IAppDownloadDepend iAppDownloadDepend, IAppDownloadEventHandler iAppDownloadEventHandler, IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        if (iAppDownloadDepend != null) {
            setAppDownloadDepend(iAppDownloadDepend);
        }
        if (iAppDownloadEventHandler != null) {
            setAppDownloadEventHandler(iAppDownloadEventHandler);
        }
        if (iAppDownloadMonitorListener != null) {
            setAppDownloadMonitorListener(iAppDownloadMonitorListener);
        }
        initInner(context);
    }

    private void startDownload(DownloadTask downloadTask, int i, boolean z, String str, String str2, String str3) throws JSONException {
        if (downloadTask == null) {
            return;
        }
        downloadTask.download();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            downloadInfo.setInstallBizType(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            downloadInfo.setInstallCertId(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            downloadInfo.setInstallBizParamsJson(str3);
        }
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            downloadInfo.updateSpData();
        }
        downloadInfo.setAntiHijackErrorCode(i);
        if (z) {
            downloadInfo.setSavePathRedirected(z);
        }
    }
}
