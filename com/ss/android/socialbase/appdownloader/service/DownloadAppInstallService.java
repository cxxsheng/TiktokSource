package com.ss.android.socialbase.appdownloader.service;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener;
import com.ss.android.socialbase.appdownloader.util.ApkInstallDetector;
import com.ss.android.socialbase.appdownloader.util.AppInstallUtils;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadMonitorHelperService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadAppInstallService implements IDownloadAppInstallService {
    /* renamed from: com_ss_android_socialbase_appdownloader_service_DownloadAppInstallService_-359017626_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m791x6385f29c(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-359017626);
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

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService
    public void startInstall(DownloadInfo downloadInfo) {
        AppInstallUtils.startInstall(downloadInfo);
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService
    public void setAppInstallDetectorListener(IAppInstallDetectorListener iAppInstallDetectorListener) {
        ApkInstallDetector.getInstance().setAppInstallDetectorListener(iAppInstallDetectorListener);
    }

    private void reverseOrder(List<DownloadInfo> list) {
        Collections.sort(list, new Comparator<DownloadInfo>() { // from class: com.ss.android.socialbase.appdownloader.service.DownloadAppInstallService.2
            @Override // java.util.Comparator
            public int compare(DownloadInfo downloadInfo, DownloadInfo downloadInfo2) {
                if (downloadInfo.getDownloadFinishTimeStamp() > downloadInfo2.getDownloadFinishTimeStamp()) {
                    return -1;
                }
                if (downloadInfo.getDownloadFinishTimeStamp() == downloadInfo2.getDownloadFinishTimeStamp()) {
                    return 0;
                }
                return 1;
            }
        });
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService
    public void handleApkInstalled(String str) {
        if (Logger.debug()) {
            Logger.globalDebug("DownloadAppInstallService", "handleApkInstalled", "PackageName:" + str);
        }
        try {
            handleApkInstalledImpl(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.se.DownloadAppInstallService", "handleApkInstalled", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("DownloadAppInstallService", "handleApkInstalled", "Error:" + th);
        }
    }

    private void handleApkInstalledImpl(String str) {
        DownloadInfo next;
        Context appContext = DownloadComponentManager.getAppContext();
        IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
        int iOptInt = DownloadSetting.obtainGlobal().optInt("delete_apk_duration_install_time_delay_s");
        List<DownloadInfo> downloadInfosByFileExtension = Downloader.getInstance(appContext).getDownloadInfosByFileExtension(".apk");
        if (downloadInfosByFileExtension != null && !downloadInfosByFileExtension.isEmpty()) {
            reverseOrder(downloadInfosByFileExtension);
            Iterator<DownloadInfo> it = downloadInfosByFileExtension.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next != null && next.getStatus() == -3 && AppDownloadUtils.isPackageNameValid(next, str)) {
                    if (next.getInstalledTimeStamp() <= 0) {
                        next.setInstalledTimeStamp(System.currentTimeMillis());
                        Downloader.getInstance(appContext).updateDownloadInfo(next);
                    }
                    if (iOptInt > 0) {
                        deleteInstallApkFile(next, iOptInt);
                        iOptInt = 0;
                    }
                }
            }
            next = null;
        } else {
            next = null;
        }
        if (appDownloadEventHandler != null) {
            if (appDownloadEventHandler instanceof AbsAppDownloadEventHandler) {
                ((AbsAppDownloadEventHandler) appDownloadEventHandler).handleAppInstalled(next, appContext, str);
            } else {
                appDownloadEventHandler.handleAppInstalled(appContext, str);
            }
        }
        List<DownloadInfo> successedDownloadInfosWithMimeType = Downloader.getInstance(appContext).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive");
        if (successedDownloadInfosWithMimeType != null && !successedDownloadInfosWithMimeType.isEmpty()) {
            reverseOrder(successedDownloadInfosWithMimeType);
            for (final DownloadInfo downloadInfo : successedDownloadInfosWithMimeType) {
                if (downloadInfo != null && AppDownloadUtils.isPackageNameValid(downloadInfo, str)) {
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug("DownloadAppInstallService", downloadInfo, "handleApkInstalledImpl", "Callback");
                    }
                    IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(appContext).getDownloadNotificationEventListener(downloadInfo.getId());
                    if (downloadNotificationEventListener != null && DownloadUtils.isProcessNameSame(downloadNotificationEventListener.getNotifyProcessName())) {
                        downloadNotificationEventListener.onNotificationEvent(9, downloadInfo, str, "");
                    }
                    AbsNotificationItem notificationItem = DownloadNotificationManager.getInstance().getNotificationItem(downloadInfo.getId());
                    if (notificationItem != null) {
                        notificationItem.updateNotification(null, false);
                    }
                    ((IDownloadMonitorHelperService) DownloadServiceManager.getService(IDownloadMonitorHelperService.class)).monitorDownloadApp(downloadInfo, "install_finish", 3);
                    if (iOptInt > 0) {
                        deleteInstallApkFile(downloadInfo, iOptInt);
                    }
                    DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.service.DownloadAppInstallService.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (downloadInfo.isSavePathRedirected()) {
                                    DownloadUtils.clearAntiHijackDir(downloadInfo);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.se.DownloadAppInstallService$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
            }
        }
    }

    public static void deleteInstallApkFile(final DownloadInfo downloadInfo, int i) {
        if (DownloadDirUtils.isSavePathSecurity(downloadInfo.getSavePath()) || (DownloadFileUtils.isExternalDownloadEnabled() && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()))) {
            DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.service.DownloadAppInstallService.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (Logger.debug()) {
                        Logger.taskDebug("DownloadAppInstallService", downloadInfo, "deleteInstallApkFile", "Run");
                    }
                    DownloadUtils.deleteAllDownloadFiles(downloadInfo);
                }
            }, i, TimeUnit.SECONDS);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService
    public void startAppInstallDetector(Context context, PackageInfo packageInfo, JSONObject jSONObject) throws NoSuchAlgorithmException {
        if (packageInfo != null && !TextUtils.isEmpty(m791x6385f29c(packageInfo))) {
            DownloadInfo downloadInfo = new DownloadInfo();
            String strMd5Hex = DownloadUtils.md5Hex(m791x6385f29c(packageInfo));
            if (TextUtils.isEmpty(strMd5Hex)) {
                downloadInfo.setId(0);
            } else {
                downloadInfo.setId(strMd5Hex.hashCode());
            }
            ApkInstallDetector.getInstance().start(context, downloadInfo, packageInfo, jSONObject);
        }
    }
}
