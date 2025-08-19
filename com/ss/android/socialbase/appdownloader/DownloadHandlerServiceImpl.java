package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity;
import com.ss.android.socialbase.appdownloader.view.MultiProcessDownloadTaskDeleteActivity;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class DownloadHandlerServiceImpl {
    public static void onStartCommand(Context context, Intent intent) throws JSONException {
        handleIntent(context, intent);
    }

    public static void cancelReserveWifi(Context context, DownloadInfo downloadInfo) throws JSONException {
        if (DownloadUtils.isWifi(context.getApplicationContext()) && downloadInfo.isPauseReserveOnWifi()) {
            downloadInfo.stopPauseReserveOnWifi();
        }
    }

    public static boolean handleIntent(Context context, Intent intent) throws JSONException {
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return false;
        }
        int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
        IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
        IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(intExtra);
        if (intent.getBooleanExtra("extra_from_notification", false) && DownloadSetting.obtain(intExtra).optInt("notification_opt_2") == 1) {
            DownloadNotificationManager.getInstance().cancelNotification(intExtra);
        }
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(intExtra);
        if (downloadInfo == null) {
            return false;
        }
        if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT")) {
            handleClickNonBtnAreaWhenUnSuccess(context, downloadInfo, appDownloadEventHandler, downloadNotificationEventListener);
        } else {
            if (action.equals("android.ss.intent.action.DOWNLOAD_OPEN")) {
                handleActionClickWithoutType(context, downloadInfo, appDownloadEventHandler, downloadNotificationEventListener);
                return false;
            }
            if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_BTN")) {
                if (downloadInfo.getStatus() == 0) {
                    return false;
                }
                handleActionClickWithoutType(context, downloadInfo, appDownloadEventHandler, downloadNotificationEventListener);
                if (downloadInfo.isDownloadOverStatus() && DownloadSetting.obtain(intExtra).optInt("no_hide_notification", 0) == 0) {
                    if (DownloadSetting.obtain(intExtra).optInt("enable_notification_ui") >= 2 && downloadInfo.getStatus() == -1) {
                        return false;
                    }
                    DownloadNotificationManager.getInstance().hideNotification(intExtra);
                    DownloadNotificationManager.getInstance().cancelNotification(intExtra);
                    return false;
                }
            } else {
                if (action.equals("android.ss.intent.action.DOWNLOAD_DELETE")) {
                    handleDelete(context, downloadInfo, appDownloadEventHandler, downloadNotificationEventListener);
                    return false;
                }
                if (action.equals("android.ss.intent.action.DOWNLOAD_HIDE")) {
                    DownloadNotificationManager.getInstance().hideNotification(intExtra);
                    return false;
                }
                if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                    DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadHandlerServiceImpl.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add("application/vnd.android.package-archive");
                                arrayList.add("mime_type_plg");
                                Downloader.getInstance(DownloadComponentManager.getAppContext()).restartAllFailedDownloadTasks(arrayList);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.DownloadHandlerServiceImpl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    return true;
                }
            }
        }
        return false;
    }

    public static void handleClickNotificationInstall(Context context, final IAppDownloadEventHandler iAppDownloadEventHandler, final DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        final IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        if (iAppDownloadEventHandler == null && downloadNotificationEventListener == null) {
            return;
        }
        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadHandlerServiceImpl.2
            public CallbackRunnable _d_p;

            public static String com_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
                if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
                    return packageInfo.packageName;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
                    return packageInfo.packageName;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                extraInfo.setHashTokenValue(1133772650);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String str = packageInfo.packageName;
                heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
                return str;
            }

            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageInfo;
                String strCom_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName;
                try {
                    DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                    if (downloadFile.exists()) {
                        try {
                            if (DownloadComponentManager.getAppContext() == null || (packageInfo = AppDownloadUtils.getPackageInfo(downloadInfo, downloadFile.getFile())) == null) {
                                strCom_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName = "";
                            } else {
                                strCom_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName = com_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName(packageInfo);
                            }
                            IAppDownloadEventHandler iAppDownloadEventHandler2 = iAppDownloadEventHandler;
                            if (iAppDownloadEventHandler2 != null) {
                                iAppDownloadEventHandler2.handleDownloadEvent(downloadInfo.getId(), 3, strCom_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName, -3, downloadInfo.getDownloadTime());
                            }
                            IDownloadNotificationEventListener iDownloadNotificationEventListener = downloadNotificationEventListener;
                            if (iDownloadNotificationEventListener != null) {
                                iDownloadNotificationEventListener.onNotificationEvent(3, downloadInfo, strCom_ss_android_socialbase_appdownloader_DownloadHandlerServiceImpl$2_1133772650_android_content_pm_PackageInfo_packageName, "");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.DownloadHandlerServiceImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.soc26.app16.DownloadHandlerServiceImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        });
    }

    public static void handleClickNonBtnAreaWhenUnSuccess(Context context, DownloadInfo downloadInfo, IAppDownloadEventHandler iAppDownloadEventHandler, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        Intent intent;
        int id = downloadInfo.getId();
        INotificationClickCallback notificationClickCallback = ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).getNotificationClickCallback(id);
        if (notificationClickCallback != null) {
            try {
                if (notificationClickCallback.onClickWhenUnSuccess(downloadInfo)) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.DownloadHandlerServiceImpl", "handleClickNonBtnAreaWhenUnSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (DownloadUtils.optimizeMultiProcess()) {
            intent = new Intent(context, (Class<?>) MultiProcessDownloadTaskDeleteActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        }
        intent.putExtra("extra_click_download_ids", id);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        DownloadNotificationManager.getInstance().hideNotification(id);
        downloadInfo.updateDownloadTime();
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleDownloadEvent(id, 7, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
        }
        if (iDownloadNotificationEventListener != null) {
            iDownloadNotificationEventListener.onNotificationEvent(7, downloadInfo, "", "");
        }
    }

    public static void handleDelete(Context context, DownloadInfo downloadInfo, IAppDownloadEventHandler iAppDownloadEventHandler, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        Intent intent;
        int id = downloadInfo.getId();
        if (DownloadUtils.optimizeMultiProcess()) {
            intent = new Intent(context, (Class<?>) MultiProcessDownloadTaskDeleteActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        }
        intent.putExtra("extra_click_download_ids", id);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        DownloadNotificationManager.getInstance().hideNotification(id);
        downloadInfo.updateDownloadTime();
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleDownloadEvent(id, 7, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
        }
        if (iDownloadNotificationEventListener != null) {
            iDownloadNotificationEventListener.onNotificationEvent(7, downloadInfo, "", "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void openDownload(android.content.Context r6, int r7, boolean r8, java.lang.String r9) {
        /*
            r5 = 0
            if (r8 == 0) goto L2f
            java.lang.Class<com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService> r0 = com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService.class
            java.lang.Object r0 = com.ss.android.socialbase.downloader.service.DownloadServiceManager.getService(r0)
            com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService r0 = (com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService) r0
            com.ss.android.socialbase.downloader.depend.INotificationClickCallback r1 = r0.getNotificationClickCallback(r7)
            if (r1 == 0) goto L2f
            com.ss.android.socialbase.downloader.downloader.Downloader r0 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r6)     // Catch: java.lang.Throwable -> L20
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r0.getDownloadInfo(r7)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L2f
            boolean r0 = r1.onClickWhenSuccess(r0)     // Catch: java.lang.Throwable -> L20
            goto L30
        L20:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.soc26.app16.DownloadHandlerServiceImpl"
            java.lang.String r0 = "openDownload"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L2f:
            r0 = 0
        L30:
            java.lang.String r1 = "Run"
            if (r0 == 0) goto L40
            boolean r0 = com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter.isEnabled(r9)
            if (r0 == 0) goto L3f
            java.lang.String r0 = "DownloadHandlerServiceImpl_openDownload1"
            com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter.addStats(r7, r0, r1)
        L3f:
            return
        L40:
            boolean r0 = com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter.isEnabled(r9)
            if (r0 == 0) goto L4b
            java.lang.String r0 = "DownloadHandlerServiceImpl_openDownload2"
            com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter.addStats(r7, r0, r1)
        L4b:
            r0 = 1
            int r0 = com.ss.android.socialbase.appdownloader.AppDownloadUtils.startViewIntent(r6, r7, r0)
            if (r0 != 0) goto L5b
            java.lang.String r0 = "Open Fail!"
            android.widget.Toast r0 = android.widget.Toast.makeText(r6, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.DownloadHandlerServiceImpl.openDownload(android.content.Context, int, boolean, java.lang.String):void");
    }

    public static void handleActionClickWithoutType(Context context, DownloadInfo downloadInfo, IAppDownloadEventHandler iAppDownloadEventHandler, IDownloadNotificationEventListener iDownloadNotificationEventListener) throws JSONException {
        AbsNotificationItem notificationItem;
        int id = downloadInfo.getId();
        INotificationClickCallback notificationClickCallback = ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).getNotificationClickCallback(id);
        if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType()) && notificationClickCallback != null && AppDownloadUtils.isApkInstalled(context, downloadInfo, false) && ((DownloadSetting.obtain(id).optInt("fix_notification_apk_click") <= 0 || downloadInfo.getStatus() == -3) && notificationClickCallback.onClickWhenInstalled(downloadInfo))) {
            if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                AppInstallStatsReporter.addStats(id, "DownloadHandlerServiceImpl_handleActionClickWithoutType", "Run");
            }
            return;
        }
        switch (downloadInfo.getStatus()) {
            case DownloadStatus.CANCELED /* -4 */:
            case -1:
                if (DownloadSetting.obtain(id).optInt("enable_notification_ui") >= 2 && downloadInfo.isOnlyWifi()) {
                    downloadInfo.setOnlyWifi(false);
                }
                Downloader.getInstance(context).restart(id);
                break;
            case -3:
                openDownload(DownloadComponentManager.getAppContext(), id, true, downloadInfo.getMonitorScene());
                handleClickNotificationInstall(context, iAppDownloadEventHandler, downloadInfo);
                if (DownloadSetting.obtain(id).optInt("notification_click_install_auto_cancel", 1) == 0 && (notificationItem = DownloadNotificationManager.getInstance().getNotificationItem(id)) != null) {
                    notificationItem.recordClickInstall();
                    notificationItem.refreshStatus(-3, null, false, true);
                    break;
                } else {
                    DownloadNotificationManager.getInstance().hideNotification(id);
                    break;
                }
                break;
            case -2:
                if (((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).canResume(id)) {
                    Downloader.getInstance(context).resume(id);
                } else {
                    AppDownloadUtils.createDownloadTask(downloadInfo, true, false);
                }
                if (iAppDownloadEventHandler != null) {
                    iAppDownloadEventHandler.handleDownloadEvent(id, 6, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
                }
                if (iDownloadNotificationEventListener != null) {
                    iDownloadNotificationEventListener.onNotificationEvent(6, downloadInfo, "", "");
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                downloadInfo.setPauseByNotification(true);
                Downloader.getInstance(context).pause(id);
                cancelReserveWifi(context, downloadInfo);
                if (iAppDownloadEventHandler != null) {
                    iAppDownloadEventHandler.handleDownloadEvent(id, 5, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
                }
                if (iDownloadNotificationEventListener != null) {
                    iDownloadNotificationEventListener.onNotificationEvent(5, downloadInfo, "", "");
                    break;
                }
                break;
        }
    }
}
