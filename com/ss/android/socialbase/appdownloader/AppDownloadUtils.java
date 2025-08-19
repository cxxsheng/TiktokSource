package com.ss.android.socialbase.appdownloader;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.constants.Constants;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadFileUriProvider;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback;
import com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService;
import com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadMonitorHelperService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.SystemUtils;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.lang.ref.SoftReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppDownloadUtils {
    public static SoftReference<Activity> activityRef;
    public static boolean mStatsEnabled;
    public static int sStartViewIntentResult;
    public static Object mStatsLock = new Object();
    public static Map<String, String> mAppInstallStats = new LinkedHashMap();
    public static NotificationChannel mNotificationChannel = null;

    /* renamed from: com_ss_android_socialbase_appdownloader_AppDownloadUtils_-1994879637_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m788x45d61fe7(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1994879637);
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

    /* renamed from: com_ss_android_socialbase_appdownloader_AppDownloadUtils_-967446126_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m789x3c85d56f(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-967446126);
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

    public static String com_ss_android_socialbase_appdownloader_AppDownloadUtils_1080748759_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1080748759);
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

    public static String com_ss_android_socialbase_appdownloader_AppDownloadUtils_1921155078_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1921155078);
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

    public static String com_ss_android_socialbase_appdownloader_AppDownloadUtils_2044683895_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(2044683895);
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

    public static int getPackageInfoFlag() {
        return 16384;
    }

    public static String getAppDownloadPath() {
        return DownloadUtils.getDownloadPath();
    }

    public static boolean isMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static Activity popActivity() {
        Activity activity;
        SoftReference<Activity> softReference = activityRef;
        if (softReference == null) {
            activity = null;
        } else {
            activity = softReference.get();
        }
        activityRef = null;
        return activity;
    }

    public static List<String> getApplicationMimeTypes() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add("application/vnd.android.package-archive");
        arrayList.add("application/ttpatch");
        return arrayList;
    }

    public static void reportStats() {
        synchronized (mStatsLock) {
            if (mAppInstallStats.isEmpty()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reportStats", "Report with schedule");
                for (Map.Entry<String, String> entry : mAppInstallStats.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                AppDownloader.getInstance().getAppInstallMonitorListener().onMonitorSend(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "reportStats", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            mAppInstallStats.clear();
        }
    }

    public static String bytesToHuman(long j) {
        return bytesToHuman(j, true);
    }

    public static void pushActivity(Activity activity) {
        activityRef = new SoftReference<>(activity);
    }

    public static String getAppDownloadPath(Context context) {
        return getAppDownloadPath();
    }

    public static JSONObject createJSONObject(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "cjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean isApkMineType(String str) {
        if (!TextUtils.isEmpty(str) && str.equals("application/vnd.android.package-archive")) {
            return true;
        }
        return false;
    }

    public static void safeFinish(Activity activity) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "safeFinish", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean canNotAutoInstall(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "canNotAutoInstall", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!jSONObject.optBoolean("bind_app", false)) {
            if (jSONObject.optBoolean(Constants.AUTO_INSTALL_WITH_NOTIFICATION, true)) {
                return false;
            }
        }
        return true;
    }

    public static String getNotificationChannelId(Context context) {
        try {
            if (mNotificationChannel == null) {
                NotificationChannel notificationChannel = new NotificationChannel("111111", "channel_appdownloader", 3);
                mNotificationChannel = notificationChannel;
                notificationChannel.setSound(null, null);
                mNotificationChannel.setShowBadge(false);
                ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(mNotificationChannel);
                return "111111";
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "getNotificationChannelId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return "111111";
    }

    public static int getNotificationType(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -2) {
            return 2;
        }
        if (i == 1) {
            return 4;
        }
        if (DownloadStatus.isDownloading(i) || i == 11) {
            return 1;
        }
        if (!DownloadStatus.isDownloadOver(i)) {
            return 0;
        }
        return 3;
    }

    public static String getPackageInfoLog(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return "PackageInfo is null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PackageInfo: packageName:");
        sb.append(m788x45d61fe7(packageInfo));
        sb.append(" versionCode:");
        sb.append(packageInfo.versionCode);
        sb.append(" versionName:");
        sb.append(packageInfo.versionName);
        return StringBuilderCache.release(sb);
    }

    public static boolean isApkValid(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType())) {
            return true;
        }
        if (!TextUtils.isEmpty(downloadInfo.getUrl()) && downloadInfo.getUrl().endsWith(".apk")) {
            return true;
        }
        if (TextUtils.isEmpty(downloadInfo.getName()) || !downloadInfo.getName().endsWith(".apk")) {
            return false;
        }
        return true;
    }

    public static boolean isBindApp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "isBindApp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!new JSONObject(str).optBoolean("bind_app", false)) {
            return false;
        }
        return true;
    }

    public static void beginStats(int i) {
        int iOptInt;
        if (AppDownloader.getInstance().getAppInstallMonitorListener() == null || (iOptInt = DownloadSetting.obtainGlobal().optInt("app_install_report_stats_delay_time_s")) <= 0) {
            return;
        }
        mStatsEnabled = true;
        synchronized (mStatsLock) {
            if (!mAppInstallStats.isEmpty()) {
                if (mAppInstallStats.containsKey(String.valueOf(i))) {
                    return;
                }
                mAppInstallStats.put("reportStats", "Possible concurrent installation");
                reportStats();
            }
            mAppInstallStats.put(String.valueOf(i), "id");
            ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.AppDownloadUtils.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AppDownloadUtils.reportStats();
                }
            }, iOptInt, TimeUnit.SECONDS);
        }
    }

    public static String bytesToHumanOnSpaceError(long j) {
        long[] jArr = {EnvExperiment.COUNT_PENDING_MASK, 1073741824, Config.DEFAULT_MAX_FILE_LENGTH, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0 ");
            sb.append(strArr[4]);
            return StringBuilderCache.release(sb);
        }
        int i = 0;
        do {
            long j2 = jArr[i];
            if (j >= j2) {
                return formatOnSpaceError(j, j2, strArr[i]);
            }
            i++;
        } while (i < 5);
        return null;
    }

    public static boolean isMaterialNotification(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), AppResourceUtils.getNotificationTitleColor());
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AppResourceUtils.getNotificationTitleStyle(), new int[]{AppResourceUtils.getAndroidTextColor(), AppResourceUtils.getAndroidTextSize()});
                if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                    try {
                        typedArrayObtainStyledAttributes.recycle();
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
                        return true;
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
                return false;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.AppDownloadUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                    return false;
                }
                return false;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.soc26.app16.AppDownloadUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isApkInstalled(Context context, DownloadInfo downloadInfo) {
        return isApkInstalled(context, downloadInfo, true);
    }

    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void addStats(String str, String str2) {
        if (mStatsEnabled && str != null && str2 != null) {
            synchronized (mStatsLock) {
                mAppInstallStats.put(str, str2);
            }
        }
    }

    public static String createFileName(AppTaskBuilder appTaskBuilder, boolean z) {
        String url = appTaskBuilder.getUrl();
        String saveName = appTaskBuilder.getSaveName();
        String name = appTaskBuilder.getName();
        if (TextUtils.isEmpty(saveName)) {
            saveName = getValidName(url, name, appTaskBuilder.getMimeType(), z);
        }
        if (saveName.length() > 255) {
            return saveName.substring(saveName.length() - 255);
        }
        return saveName;
    }

    public static PackageInfo getPackageInfo(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, getPackageInfoFlag());
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "gpaci", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            addStats("getPackageInfo", "Error:" + e + " packageName:" + str);
            return null;
        }
    }

    public static boolean isApkInstalledByFile(Context context, DownloadInfo downloadInfo) {
        if (context != null && downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            return isApkInstalled(context, downloadInfo, parseApkFile(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName()));
        }
        return false;
    }

    public static boolean isPackageNameValid(DownloadInfo downloadInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(downloadInfo.getPackageName()) && str.equals(downloadInfo.getPackageName())) {
            return true;
        }
        if (TextUtils.isEmpty(downloadInfo.getName()) || !isPackageNameEqualsWithApk(DownloadComponentManager.getAppContext(), downloadInfo, str)) {
            return false;
        }
        return true;
    }

    public static void reportViaMonitorListener(String str, String str2) throws JSONException {
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "reportViaMonitorListener", "org/json/JSONException", ProfileManager.VERSION);
        }
        downloadMonitorListener.monitorEvent(str, jSONObject, null, null);
    }

    public static void sendInstallPrepareViewResultEvent(DownloadInfo downloadInfo, boolean z) throws JSONException {
        int i;
        if (downloadInfo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        try {
            jSONObject.put("by_user", i);
            jSONObject.put("real_package_name", downloadInfo.getFilePackageName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "sendInstallPrepareViewResultEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onEvent(downloadInfo.getId(), "install_prepare_view_result", jSONObject);
    }

    public static String bytesToHuman(long j, boolean z) {
        long[] jArr = {EnvExperiment.COUNT_PENDING_MASK, 1073741824, Config.DEFAULT_MAX_FILE_LENGTH, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0 ");
            sb.append(strArr[4]);
            return StringBuilderCache.release(sb);
        }
        int i = 0;
        do {
            long j2 = jArr[i];
            if (j >= j2) {
                return format(j, j2, strArr[i], z);
            }
            i++;
        } while (i < 5);
        return null;
    }

    public static int getApkFileVersionCode(Context context, DownloadInfo downloadInfo) {
        if (context != null && downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            int appVersionCode = downloadInfo.getAppVersionCode();
            if (appVersionCode > 0) {
                return appVersionCode;
            }
            try {
                PackageInfo apkFile = parseApkFile(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
                if (apkFile != null) {
                    int i = apkFile.versionCode;
                    downloadInfo.setAppVersionCode(i);
                    return i;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "getApkFileVersionCode", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.pm.PackageInfo getPackageInfo(com.ss.android.socialbase.downloader.model.DownloadInfo r4, java.io.File r5) {
        /*
            if (r4 != 0) goto Lf
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            int r0 = getPackageInfoFlag()
            android.content.pm.PackageInfo r0 = com.ss.android.socialbase.appdownloader.util.package_info.PackageInfoUtils.getPackageInfo(r1, r5, r0)
            return r0
        Lf:
            android.content.pm.PackageInfo r3 = r4.getPackageInfo()
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()
            java.lang.String r0 = "enable_app_package_info_cache"
            int r0 = r1.optInt(r0)
            if (r0 <= 0) goto L2c
            r2 = 1
            if (r3 != 0) goto L56
            android.content.pm.PackageInfo r0 = r4.getPackageInfoWithCache()
            if (r0 == 0) goto L2f
            r4.setPackageInfo(r0)
            return r0
        L2c:
            r2 = 0
            if (r3 != 0) goto L56
        L2f:
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            int r0 = getPackageInfoFlag()
            android.content.pm.PackageInfo r3 = com.ss.android.socialbase.appdownloader.util.package_info.PackageInfoUtils.getPackageInfo(r1, r5, r0)
            r4.setPackageInfo(r3)
            if (r2 == 0) goto L56
            if (r3 == 0) goto L56
            r4.setPackageInfoToCache(r3)
            boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadUtils.isMainThread()
            if (r0 != 0) goto L56
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            com.ss.android.socialbase.downloader.downloader.Downloader r0 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r0)
            r0.updateDownloadInfo(r4)
        L56:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AppDownloadUtils.getPackageInfo(com.ss.android.socialbase.downloader.model.DownloadInfo, java.io.File):android.content.pm.PackageInfo");
    }

    public static String getRedirectDir(String str, DownloadSetting downloadSetting) {
        JSONObject jSONObjectOptJSONObject;
        if (downloadSetting != null && (jSONObjectOptJSONObject = downloadSetting.optJSONObject("download_dir")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("dir_name");
            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("/")) {
                strOptString = strOptString.substring(1);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                if (!strOptString.contains("%s")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strOptString);
                    sb.append(str);
                    strOptString = StringBuilderCache.release(sb);
                } else {
                    try {
                        strOptString = String.format(strOptString, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "getRedirectDir", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                if (strOptString.length() > 255) {
                    return strOptString.substring(strOptString.length() - 255);
                }
                return strOptString;
            }
            return strOptString;
        }
        return "";
    }

    public static boolean isApkInstalledByLaunchIntent(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, str) == null) {
                        return false;
                    }
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "isapkins3blauint2", "java/lang/Exception", ProfileManager.VERSION);
                addStats("isApkInstalledByLaunchIntent", "Error:" + e + " packageName:" + str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static int startPackageInstaller(Context context, Intent intent) {
        if (AppInstallStatsReporter.isEnabled()) {
            AppInstallStatsReporter.report();
        }
        try {
            addStats("startPackageInstaller_1", "Intent:" + intent);
            if (Logger.debug()) {
                Logger.globalDebug("AppDownloadUtils", "startPackageInstaller", "Intent:" + intent);
            }
            if (AppDownloader.getInstance().getInstallAppHandler() != null && AppDownloader.getInstance().getInstallAppHandler().installApp(intent)) {
                addStats("startPackageInstaller_2", "InstallAppHandler");
                return 1;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "startPackageInstaller", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("AppDownloadUtils", "startPackageInstaller", "Error1:" + th);
            addStats("startPackageInstaller_3", "Error:" + th);
        }
        try {
            IDownloadAppInstallHandler appInstallHandler = AppDownloader.getInstance().getAppInstallHandler();
            if (appInstallHandler != null) {
                appInstallHandler.startActivity(context, intent);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
            addStats("startPackageInstaller_4", "Install success");
            return 1;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.AppDownloadUtils", "startPackageInstaller", "java/lang/Throwable", ProfileManager.VERSION);
            addStats("startPackageInstaller_5", "Error:" + th2);
            Logger.globalError("AppDownloadUtils", "startPackageInstaller", "Error2:" + th2);
            return 0;
        }
    }

    public static boolean validateExternalMD5(Context context, DownloadInfo downloadInfo) {
        if (!DownloadFileUtils.isExternalDownloadEnabled() || !DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()) || TextUtils.isEmpty(downloadInfo.getMd5())) {
            return true;
        }
        if (DownloadUtils.isMd5Valid(DownloadUtils.checkMd5Status(downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getMd5()))) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug("AppDownloadUtils", downloadInfo, "realStartViewIntent", "Uri Md5 verification success");
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Uri Md5 verification failed");
        sb.append(downloadInfo.getMd5());
        addStats("validateExternalMD5", StringBuilderCache.release(sb));
        IAppDownloadMonitorListener appDownloadMonitorListener = AppDownloader.getInstance().getAppDownloadMonitorListener();
        if (appDownloadMonitorListener != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Uri Md5 verification failed");
            sb2.append(downloadInfo.getMd5());
            BaseException baseException = new BaseException(2005, StringBuilderCache.release(sb2));
            appDownloadMonitorListener.onAppDownloadMonitorSend(downloadInfo, baseException, baseException.getErrorCode());
        }
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Uri Md5 verification failed ");
            sb3.append(downloadInfo.getMd5());
            Logger.taskDebug("AppDownloadUtils", downloadInfo, "realStartViewIntent", StringBuilderCache.release(sb3));
        }
        downloadInfo.setMd5(null);
        Downloader.getInstance(context).updateDownloadInfo(downloadInfo);
        DownloadUtils.deleteAllDownloadFiles(downloadInfo);
        return false;
    }

    public static String getValidName(String str, String str2, String str3) {
        return getValidName(str, str2, str3, false);
    }

    public static boolean isApkInstalled(Context context, String str, String str2) {
        return isApkInstalled(context, (DownloadInfo) null, parseApkFile(context, null, str, str2));
    }

    public static int startViewIntentInner(Context context, int i, boolean z) {
        if (DownloadSetting.obtain(i).optInt("notification_opt_2") == 1) {
            DownloadNotificationManager.getInstance().cancelNotification(i);
        }
        safeFinish(popActivity());
        return proxyStartViewIntent(context, i, z);
    }

    public static boolean isApkInstalled(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run");
            sb.append(downloadInfo);
            Logger.globalDebug("AppDownloadUtils", "isApkInstalled", StringBuilderCache.release(sb));
        }
        return isApkInstalled(context, downloadInfo, packageInfo, false);
    }

    public static boolean forbidInstallWhenPkgNameError(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        if (packageInfo != null && !com_ss_android_socialbase_appdownloader_AppDownloadUtils_1921155078_android_content_pm_PackageInfo_packageName(packageInfo).equals(downloadInfo.getPackageName())) {
            IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
            if (appDownloadEventHandler != null) {
                appDownloadEventHandler.handleAppInstallError(downloadInfo.getId(), 8, downloadInfo.getPackageName(), com_ss_android_socialbase_appdownloader_AppDownloadUtils_1921155078_android_content_pm_PackageInfo_packageName(packageInfo), "");
                if (appDownloadEventHandler instanceof AbsAppDownloadEventHandler) {
                    if (((AbsAppDownloadEventHandler) appDownloadEventHandler).isForbidInvalidatePackageInstall(downloadInfo)) {
                        return true;
                    }
                } else if (appDownloadEventHandler.isForbidInvalidatePackageInstall()) {
                    return true;
                }
            }
            IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
            if (downloadNotificationEventListener != null) {
                downloadNotificationEventListener.onNotificationEvent(8, downloadInfo, com_ss_android_socialbase_appdownloader_AppDownloadUtils_1921155078_android_content_pm_PackageInfo_packageName(packageInfo), "");
                IAppDownloadDepend appDownloadDepend = AppDownloader.getInstance().getAppDownloadDepend();
                if ((appDownloadDepend instanceof AbsAppDownloadDepend) && ((AbsAppDownloadDepend) appDownloadDepend).isForbiddenInstallForInvalidatePackageName(downloadInfo)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String formatOnSpaceError(long j, long j2, String str) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if ("MB".equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new DecimalFormat("#").format(d));
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(new DecimalFormat("#.##").format(d));
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static boolean isApkInstalled(Context context, DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return false;
        }
        String packageName = downloadInfo.getPackageName();
        int appVersionCode = downloadInfo.getAppVersionCode();
        if (appVersionCode <= 0 && z) {
            return isApkInstalledByFile(context, downloadInfo);
        }
        PackageInfo packageInfo = getPackageInfo(context, packageName);
        if (packageInfo == null || !isApkInstalledByLaunchIntent(context, packageName)) {
            return false;
        }
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("install_with_same_version_code", 0) == 1) {
            if (appVersionCode >= packageInfo.versionCode) {
                return false;
            }
            return true;
        }
        if (appVersionCode > packageInfo.versionCode) {
            return false;
        }
        return true;
    }

    public static void sendInstallViewResultEvent(DownloadInfo downloadInfo, boolean z, int i) throws JSONException {
        int i2;
        if (downloadInfo == null) {
            addStats("sendInstallViewResultEvent_1", "DownloadInfo is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        try {
            jSONObject.put("by_user", i2);
            jSONObject.put("view_result", i);
            jSONObject.put("real_package_name", downloadInfo.getFilePackageName());
            addStats("sendInstallViewResultEvent_2", "Stats:" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "sendInstallViewResultEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            addStats("sendInstallViewResultEvent_2", "Error:" + e);
        }
        DownloadComponentManager.getEventListener().onEvent(downloadInfo.getId(), "install_view_result", jSONObject);
    }

    public static int startViewIntent(final Context context, final int i, final boolean z) {
        beginStats(i);
        if (AppInstallStatsReporter.isEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stack:");
            sb.append(Log.getStackTraceString(new Throwable()));
            AppInstallStatsReporter.addStats(i, "AppDownloadUtils_startViewIntent", StringBuilderCache.release(sb));
        }
        IBeforeAppInstallInterceptor beforeAppInstallInterceptor = AppDownloader.getInstance().getBeforeAppInstallInterceptor();
        if (beforeAppInstallInterceptor == null) {
            addStats("startViewIntent_1", "Run");
            return startViewIntentInner(context, i, z);
        }
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        sStartViewIntentResult = 1;
        addStats("startViewIntent_2", "Run");
        beforeAppInstallInterceptor.intercept(downloadInfo, new IAppInstallInterceptCallback() { // from class: com.ss.android.socialbase.appdownloader.AppDownloadUtils.2
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback
            public void onInterceptFinish() {
                AppDownloadUtils.sStartViewIntentResult = AppDownloadUtils.startViewIntentInner(context, i, z);
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Run res:");
        sb2.append(sStartViewIntentResult);
        addStats("startViewIntent_3", StringBuilderCache.release(sb2));
        return sStartViewIntentResult;
    }

    public static boolean isPackageNameEqualsWithApk(Context context, DownloadInfo downloadInfo, String str) {
        if (context == null) {
            return false;
        }
        try {
            DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
            if (downloadFile.exists()) {
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fileName:");
                    sb.append(downloadInfo.getName());
                    sb.append(" apkFileSize：");
                    sb.append(downloadFile.length());
                    sb.append(" fileUrl：");
                    sb.append(downloadInfo.getUrl());
                    Logger.taskDebug("AppDownloadUtils", downloadInfo, "isPackageNameEqualsWithApk", StringBuilderCache.release(sb));
                }
                PackageInfo packageInfo = getPackageInfo(downloadInfo, downloadFile.getFile());
                if (packageInfo == null || !com_ss_android_socialbase_appdownloader_AppDownloadUtils_1080748759_android_content_pm_PackageInfo_packageName(packageInfo).equals(str)) {
                    return false;
                }
                int i = packageInfo.versionCode;
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, getPackageInfoFlag());
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || i != packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return false;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "isPackageNameEqualsWithApk", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            } else {
                String string = DownloadUtils.getString(downloadInfo.getTempCacheData().get("extra_apk_package_name"), null);
                int i2 = DownloadUtils.getInt(downloadInfo.getTempCacheData().get("extra_apk_version_code"), 0);
                if (string == null || TextUtils.isEmpty(string) || !string.equals(str)) {
                    return false;
                }
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, getPackageInfoFlag());
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2 == null || i2 != packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2.versionCode) {
                        return false;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.soc26.app16.AppDownloadUtils", "isPackageNameEqualsWithApk", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            }
            return true;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.soc26.app16.AppDownloadUtils", "isPackageNameEqualsWithApk", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return false;
        }
    }

    public static boolean silentInstallOnMiui(Context context, int i, File file) {
        if (DownloadSetting.obtain(i).optInt("back_miui_silent_install", 1) == 1) {
            return false;
        }
        if ((RomUtils.isMiuiV10() || RomUtils.isMiuiV11()) && SystemUtils.checkServiceExists(context, "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService")) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"));
            Bundle bundle = new Bundle();
            bundle.putInt("userId", 0);
            bundle.putInt("flag", 256);
            bundle.putString("apkPath", file.getPath());
            bundle.putString("installerPkg", "com.miui.securitycore");
            intent.putExtras(bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Intent:");
            sb.append(intent);
            addStats("silentInstallOnMiui_1", StringBuilderCache.release(sb));
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AppDownloadUtils", "silentInstallOnMiui", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error:");
                sb2.append(e);
                addStats("silentInstallOnMiui_2", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static void createDownloadTask(DownloadInfo downloadInfo, boolean z, boolean z2) {
        boolean z3;
        String monitorScene;
        AppTaskBuilder appTaskBuilder = new AppTaskBuilder(DownloadComponentManager.getAppContext(), downloadInfo.getUrl());
        appTaskBuilder.name(downloadInfo.getTitle());
        appTaskBuilder.saveName(downloadInfo.getName());
        appTaskBuilder.savePath(downloadInfo.getSavePath());
        appTaskBuilder.showNotification(downloadInfo.isShowNotification());
        appTaskBuilder.autoInstallWithoutNotification(downloadInfo.isAutoInstallWithoutNotification());
        if (!downloadInfo.isOnlyWifi() && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        appTaskBuilder.needWifi(z3);
        appTaskBuilder.extra(downloadInfo.getExtra());
        appTaskBuilder.mimeType(downloadInfo.getMimeType());
        appTaskBuilder.headers(downloadInfo.getExtraHeaders());
        appTaskBuilder.autoResumed(true);
        if (downloadInfo.getMonitorScene() == null) {
            monitorScene = "createDownloadTask";
        } else {
            monitorScene = downloadInfo.getMonitorScene();
        }
        appTaskBuilder.monitorScene(monitorScene);
        appTaskBuilder.setCacheLifeTimeMax(downloadInfo.getCacheLifeTimeMax());
        appTaskBuilder.retryCount(downloadInfo.getRetryCount());
        appTaskBuilder.backUpUrlRetryCount(downloadInfo.getBackUpUrlRetryCount());
        appTaskBuilder.backUpUrls(downloadInfo.getBackUpUrls());
        appTaskBuilder.minProgressTimeMsInterval(downloadInfo.getMinProgressTimeMsInterval());
        appTaskBuilder.maxProgressCount(downloadInfo.getMaxProgressCount());
        appTaskBuilder.showNotificationForAutoResumed(z);
        appTaskBuilder.needHttpsToHttpRetry(downloadInfo.isNeedHttpsToHttpRetry());
        appTaskBuilder.packageName(downloadInfo.getPackageName());
        appTaskBuilder.md5(downloadInfo.getMd5());
        appTaskBuilder.expectFileLength(downloadInfo.getExpectFileLength());
        appTaskBuilder.needDefaultHttpServiceBackUp(downloadInfo.isNeedDefaultHttpServiceBackUp());
        appTaskBuilder.needIndependentProcess(downloadInfo.isNeedIndependentProcess());
        appTaskBuilder.enqueueType(downloadInfo.getEnqueueType());
        appTaskBuilder.force(downloadInfo.isForce());
        appTaskBuilder.pcdnUrls(downloadInfo.getPcdnUrls());
        appTaskBuilder.cdnUrls(downloadInfo.getCdnUrls());
        appTaskBuilder.downloadSetting(createJSONObject(downloadInfo.getDownloadSettingString()));
        appTaskBuilder.iconUrl(downloadInfo.getIconUrl());
        appTaskBuilder.executorGroup(downloadInfo.getExecutorGroup());
        appTaskBuilder.autoInstall(downloadInfo.isAutoInstall());
        appTaskBuilder.taskKey(downloadInfo.getTaskKey());
        appTaskBuilder.ignoreInterceptor(downloadInfo.isIgnoreInterceptor());
        AppDownloader.getInstance().addDownloadTask(appTaskBuilder);
    }

    public static int proxyStartViewIntent(Context context, int i, boolean z) throws JSONException {
        beginStats(i);
        if (AppInstallStatsReporter.isEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stack:");
            sb.append(Log.getStackTraceString(new Throwable()));
            AppInstallStatsReporter.addStats(i, "AppDownloadUtils_proxyStartViewIntent", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ByUser:");
        sb2.append(z);
        addStats("proxyStartViewIntent_1", StringBuilderCache.release(sb2));
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        if (downloadInfo != null && !downloadInfo.isHasDoInstallation()) {
            downloadInfo.setHasDoInstallation(true);
            Downloader.getInstance(context).updateDownloadInfo(downloadInfo);
        }
        if (DownloadSetting.obtain(i).optInt("install_prepare_view_result", 1) == 1) {
            sendInstallPrepareViewResultEvent(downloadInfo, z);
        }
        if (isApkValid(downloadInfo)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Run ApkValid url:");
            sb3.append(downloadInfo.getUrl());
            sb3.append(" curBytes:");
            sb3.append(downloadInfo.getCurBytes());
            sb3.append(" totalBytes:");
            sb3.append(downloadInfo.getTotalBytes());
            addStats("proxyStartViewIntent_2", StringBuilderCache.release(sb3));
            if (!TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
                DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                if (downloadFile.exists()) {
                    startInstallView(context, i, z, downloadFile, downloadInfo);
                    return 1;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("File Not Found:");
                sb4.append(downloadInfo.toDetailString());
                addStats("proxyStartViewIntent_5", StringBuilderCache.release(sb4));
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Run ApkValid and info error:");
                sb5.append(downloadInfo.toDetailString());
                addStats("proxyStartViewIntent_3", StringBuilderCache.release(sb5));
            }
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ApkInvalid:");
            sb6.append(downloadInfo);
            addStats("proxyStartViewIntent_4", StringBuilderCache.release(sb6));
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug("AppDownloadUtils", downloadInfo, "installApk", "App invalid");
            }
        }
        sendInstallViewResultEvent(downloadInfo, z, 2);
        return 2;
    }

    public static boolean isApkInstalled(Context context, String str, String str2, boolean z) {
        return isApkInstalled(context, (DownloadInfo) null, parseApkFile(context, null, str, str2), z);
    }

    public static String format(long j, long j2, String str, boolean z) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if (!z && !"GB".equals(str) && !"TB".equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new DecimalFormat("#").format(d));
            sb.append(" ");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(new DecimalFormat("#.##").format(d));
        sb2.append(" ");
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getValidName(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L9
            java.lang.String r0 = ""
            return r0
        L9:
            android.net.Uri r1 = android.net.Uri.parse(r2)
            java.lang.String r2 = "default.apk"
            if (r5 == 0) goto L42
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L25
            java.lang.String r0 = r1.getLastPathSegment()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L53
            java.lang.String r3 = r1.getLastPathSegment()
        L25:
            boolean r0 = isApkMineType(r4)
            if (r0 == 0) goto L41
            java.lang.String r1 = ".apk"
            boolean r0 = r3.endsWith(r1)
            if (r0 != 0) goto L41
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L41:
            return r3
        L42:
            java.lang.String r1 = r1.getLastPathSegment()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L55
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L53
            goto L25
        L53:
            r3 = r2
            goto L25
        L55:
            r3 = r1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AppDownloadUtils.getValidName(java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public static PackageInfo parseApkFile(Context context, DownloadInfo downloadInfo, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        DownloadFile downloadFile = new DownloadFile(str, str2);
        if (!downloadFile.exists()) {
            return null;
        }
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IsApkInstalled apkFileSize：fileName:");
            sb.append(downloadFile.getPath());
            sb.append(" apkFileSize");
            sb.append(downloadFile.length());
            Logger.taskDebug("AppDownloadUtils", downloadInfo, "parseApkFile", StringBuilderCache.release(sb));
        }
        return getPackageInfo(downloadInfo, downloadFile.getFile());
    }

    public static boolean isApkInstalled(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo, boolean z) {
        if (packageInfo == null) {
            return false;
        }
        String strM789x3c85d56f = m789x3c85d56f(packageInfo);
        int i = packageInfo.versionCode;
        if (downloadInfo != null) {
            downloadInfo.setAppVersionCode(i);
        }
        PackageInfo packageInfo2 = getPackageInfo(context, strM789x3c85d56f);
        if (packageInfo2 == null || !isApkInstalledByLaunchIntent(context, strM789x3c85d56f)) {
            return false;
        }
        int i2 = packageInfo2.versionCode;
        if (z) {
            if (i >= i2) {
                return false;
            }
            return true;
        }
        if (downloadInfo != null && DownloadSetting.obtain(downloadInfo.getId()).optInt("install_with_same_version_code", 0) == 1) {
            if (i >= i2) {
                return false;
            }
            return true;
        }
        if (i > i2) {
            return false;
        }
        return true;
    }

    public static void startInstallView(final Context context, final int i, final boolean z, final DownloadFile downloadFile, final DownloadInfo downloadInfo) {
        DownloadComponentManager.submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.AppDownloadUtils.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                ((IDownloadReceiverService) AppDownloadServiceManager.getService(IDownloadReceiverService.class)).tryRegisterTempAppInstallDownloadReceiver(0);
                int iRealStartViewIntent = AppDownloadUtils.realStartViewIntent(context, i, z, downloadInfo, downloadFile.getFile());
                if (iRealStartViewIntent == 1 && AppDownloader.getInstance().getOpenInstallerListener() != null) {
                    AppDownloader.getInstance().getOpenInstallerListener().onOpenInstaller(downloadInfo, null);
                }
                if (Logger.debugScene(downloadInfo)) {
                    DownloadInfo downloadInfo2 = downloadInfo;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Result:");
                    sb.append(iRealStartViewIntent);
                    Logger.taskDebug("AppDownloadUtils", downloadInfo2, "startInstallView", StringBuilderCache.release(sb));
                }
                AppDownloadUtils.sendInstallViewResultEvent(downloadInfo, z, iRealStartViewIntent);
                ((IDownloadMonitorHelperService) DownloadServiceManager.getService(IDownloadMonitorHelperService.class)).monitorDownloadApp(downloadInfo, "install_start_view", iRealStartViewIntent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Intent buildViewIntent(Context context, DownloadInfo downloadInfo, File file, boolean z, int[] iArr) {
        int iInstallIntercept;
        addStats("buildViewIntent_1", "Run");
        Uri uriForFile = getUriForFile(downloadInfo, Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, AppDownloader.getInstance().getFileProviderAuthority(), file);
        if (uriForFile == null) {
            addStats("buildViewIntent_2", "LocalUri is null");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalUri:");
        sb.append(uriForFile);
        addStats("buildViewIntent_3", StringBuilderCache.release(sb));
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        String sysPackageInstaller = RomUtils.getSysPackageInstaller(context);
        if (!TextUtils.isEmpty(sysPackageInstaller)) {
            intent.setPackage(sysPackageInstaller);
        }
        IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
        if (appDownloadEventHandler != null) {
            iInstallIntercept = appDownloadEventHandler.installIntercept(downloadInfo.getId(), z);
        } else {
            iInstallIntercept = 0;
        }
        IDownloadNotificationEventListener downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        int iInterceptAfterNotificationSuccess = iInstallIntercept;
        if (downloadNotificationEventListener != null) {
            iInterceptAfterNotificationSuccess = downloadNotificationEventListener.interceptAfterNotificationSuccess(z);
        }
        iArr[0] = iInterceptAfterNotificationSuccess;
        if (iInterceptAfterNotificationSuccess != 0) {
            addStats("buildViewIntent_4", "Intercept");
            return null;
        }
        return intent;
    }

    public static Uri getUriForFile(DownloadInfo downloadInfo, IDownloadFileUriProvider iDownloadFileUriProvider, Context context, String str, File file) {
        String absolutePath;
        String strOptString = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Authority:");
        sb.append(strOptString);
        sb.append(" apkFile:");
        String absolutePath2 = "null";
        if (file == null) {
            absolutePath = "null";
        } else {
            absolutePath = file.getAbsolutePath();
        }
        sb.append(absolutePath);
        addStats("getUriForFile_1", StringBuilderCache.release(sb));
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Authority:");
            sb2.append(strOptString);
            sb2.append(" apkFile:");
            if (file != null) {
                absolutePath2 = file.getAbsolutePath();
            }
            sb2.append(absolutePath2);
            Logger.taskDebug("AppDownloadUtils", downloadInfo, "getUriForFile", StringBuilderCache.release(sb2));
        }
        if (DownloadFileUtils.isExternalDownloadEnabled() && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())) {
            return Uri.parse(downloadInfo.getSavePath());
        }
        Uri uriForFile = null;
        if (DownloadFileUtils.isScopedStorage()) {
            if (DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()) && DownloadFileUtils.exists(Uri.parse(downloadInfo.getSavePath()))) {
                uriForFile = Uri.parse(downloadInfo.getSavePath());
            }
            if (Build.VERSION.SDK_INT >= 29 && DownloadFileUtils.isFilePathInExternalPublicDir(file.getPath())) {
                uriForFile = DownloadFileUtils.getUriFromFilePath(file.getPath());
            }
            if (uriForFile != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("LocalUri:");
                sb3.append(uriForFile);
                addStats("getUriForFile_2", StringBuilderCache.release(sb3));
                return uriForFile;
            }
        }
        if (iDownloadFileUriProvider != null) {
            try {
                uriForFile = iDownloadFileUriProvider.getUriForFile(strOptString, file.getAbsolutePath());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AppDownloadUtils", "gurifofi", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Error:");
                sb4.append(th);
                addStats("getUriForFile_3", StringBuilderCache.release(sb4));
            }
        } else {
            IAppDownloadFileUriProvider appFileUriProvider = AppDownloader.getInstance().getAppFileUriProvider();
            if (appFileUriProvider != null) {
                try {
                    uriForFile = appFileUriProvider.getUriForFile(downloadInfo.getId(), strOptString, file.getAbsolutePath());
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.AppDownloadUtils", "gurifofi", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Error:");
                    sb5.append(th2);
                    addStats("getUriForFile_4", StringBuilderCache.release(sb5));
                    int id = downloadInfo.getId();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Error for appFileUriProvider:");
                    sb6.append(th2);
                    Logger.taskError("AppDownloadUtils", id, "getUriForFile", StringBuilderCache.release(sb6));
                }
            }
        }
        if (uriForFile == null) {
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 24 && TextUtils.isEmpty(strOptString)) {
                    strOptString = DownloadSetting.obtain(downloadInfo.getId()).optString("file_provider_authority");
                }
                if (i >= 24 && !TextUtils.isEmpty(strOptString)) {
                    uriForFile = FileProvider.getUriForFile(context, strOptString, file);
                } else {
                    uriForFile = Uri.fromFile(file);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.app16.AppDownloadUtils", "gurifofi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Error:");
                sb7.append(th3);
                addStats("getUriForFile_5", StringBuilderCache.release(sb7));
                int id2 = downloadInfo.getId();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("Error for system FileProvider:");
                sb8.append(th3);
                Logger.taskError("AppDownloadUtils", id2, "getUriForFile", StringBuilderCache.release(sb8));
            }
        }
        addStats("getUriForFile_6", "LocalUri" + uriForFile);
        return uriForFile;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int realStartViewIntent(android.content.Context r11, int r12, boolean r13, com.ss.android.socialbase.downloader.model.DownloadInfo r14, java.io.File r15) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AppDownloadUtils.realStartViewIntent(android.content.Context, int, boolean, com.ss.android.socialbase.downloader.model.DownloadInfo, java.io.File):int");
    }
}
