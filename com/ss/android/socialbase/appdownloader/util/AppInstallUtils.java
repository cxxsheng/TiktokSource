package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadMonitorHelperService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class AppInstallUtils {
    public static void startInstall(DownloadInfo downloadInfo) {
        installApk(downloadInfo);
    }

    public static void installApk(final DownloadInfo downloadInfo) {
        final int iStartViewIntent;
        final Context appContext = DownloadComponentManager.getAppContext();
        if (((downloadInfo.isAutoResumed() && !downloadInfo.isShowNotificationForNetworkResumed()) || AppDownloadUtils.canNotAutoInstall(downloadInfo.getExtra()) || !AppDownloadUtils.isApkValid(downloadInfo)) && DownloadSetting.obtain(downloadInfo.getId()).optInt("auto_install_when_resume", 0) != 1) {
            iStartViewIntent = 2;
        } else {
            iStartViewIntent = AppDownloadUtils.startViewIntent(appContext, downloadInfo.getId(), false);
        }
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Status:");
            sb.append(iStartViewIntent);
            Logger.taskDebug("AppInstallUtils", downloadInfo, "installApk", StringBuilderCache.release(sb));
        }
        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.util.AppInstallUtils.1
            public CallbackRunnable _d_p;

            /* renamed from: com_ss_android_socialbase_appdownloader_util_AppInstallUtils$1_-2139250368_android_content_pm_PackageInfo_packageName, reason: not valid java name */
            public static String m793xa5097a9e(PackageInfo packageInfo) {
                if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
                    return packageInfo.packageName;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
                    return packageInfo.packageName;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                extraInfo.setHashTokenValue(-2139250368);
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
                String strM793xa5097a9e;
                ((IDownloadMonitorHelperService) DownloadServiceManager.getService(IDownloadMonitorHelperService.class)).monitorDownloadApp(downloadInfo, "install_start", iStartViewIntent);
                IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
                IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(appContext).getDownloadNotificationEventListener(downloadInfo.getId());
                if (appDownloadEventHandler != null || downloadNotificationEventListener != null) {
                    DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                    if (downloadFile.exists()) {
                        try {
                            PackageInfo packageInfo = AppDownloadUtils.getPackageInfo(downloadInfo, downloadFile.getFile());
                            if (packageInfo != null) {
                                if (iStartViewIntent != 1 && !TextUtils.isEmpty(downloadInfo.getPackageName())) {
                                    strM793xa5097a9e = downloadInfo.getPackageName();
                                } else {
                                    strM793xa5097a9e = m793xa5097a9e(packageInfo);
                                }
                                if (appDownloadEventHandler != null) {
                                    appDownloadEventHandler.handleDownloadEvent(downloadInfo.getId(), 1, strM793xa5097a9e, -3, downloadInfo.getDownloadTime());
                                }
                                if (downloadNotificationEventListener != null) {
                                    downloadNotificationEventListener.onNotificationEvent(1, downloadInfo, strM793xa5097a9e, "");
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.AppInstallUtils$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        });
    }
}
