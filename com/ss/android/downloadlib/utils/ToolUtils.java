package com.ss.android.downloadlib.utils;

import X.C12VK;
import X.C19809912Vy;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.download.api.runtime.IAdPermissionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdMarketOpenSubManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ToolUtils {
    public static PackageInfo hostPackageInfo;
    public static PackageManager pm;
    public static String sPACKAGE_NAME;
    public static Object[] EMPTY = new Object[0];
    public static Object[] sCache = new Object[73];
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-1104503621_android_os_StatFs_getTotalBytes, reason: not valid java name */
    public static long m775xc3278cb2(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104021, statFs)) {
            return statFs.getTotalBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
            return statFs.getTotalBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1104503621);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long totalBytes = statFs.getTotalBytes();
        heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, Long.valueOf(totalBytes), extraInfo, true);
        return totalBytes;
    }

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-1745448787_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m776xff7e05d1(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1745448787);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-192671514_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m777xd4e7e20d(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-192671514);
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

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-528288215_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m778xc7f0780e(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-528288215);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-528294266_android_content_pm_PackageInfo_lastUpdateTime, reason: not valid java name */
    public static long m779x9c37babe(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-528294266);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    /* renamed from: com_ss_android_downloadlib_utils_ToolUtils_-960722087_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m780xcd9b6ff4(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-960722087);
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

    public static String com_ss_android_downloadlib_utils_ToolUtils_1539260785_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1539260785);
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

    public static List com_ss_android_downloadlib_utils_ToolUtils_1988055839_android_content_pm_PackageManager_queryIntentActivities(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1988055839);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static String com_ss_android_downloadlib_utils_ToolUtils_2023414146_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(2023414146);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static List com_ss_android_downloadlib_utils_ToolUtils_407599414_android_app_ActivityManager_getRunningTasks(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(407599414);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(i);
    }

    public static String com_ss_android_downloadlib_utils_ToolUtils_407599414_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(407599414);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static List com_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(552749213);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(i);
    }

    public static int idealByteArraySize(int i) {
        int i2 = 4;
        do {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
            i2++;
        } while (i2 < 32);
        return i;
    }

    public static boolean checkWhetherWifi() {
        DeviceBandwidthSampler.updateNetworkStatus();
        return DeviceBandwidthSampler.isWifi();
    }

    public static boolean isMainThread() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    public static long getTodayMillis() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean checkWritePermission() {
        if (PermissionUtils.whetherNeedOptReadWritePermission()) {
            if (!PermissionUtils.hasPermission("android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.hasPermission("android.permission.READ_MEDIA_AUDIO") && !PermissionUtils.hasPermission("android.permission.READ_MEDIA_VIDEO")) {
                return false;
            }
            return true;
        }
        return PermissionUtils.hasPermission("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static String getPackageName() {
        if (TextUtils.isEmpty(sPACKAGE_NAME) && GlobalInfo.getContext() != null) {
            try {
                sPACKAGE_NAME = GlobalInfo.getContext().getPackageName();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getPackageName", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return sPACKAGE_NAME;
    }

    public static void tryMoveAppToFront() {
        IAdPermissionProvider iAdPermissionProvider = (IAdPermissionProvider) DownloadAdRuntimeProvider.getInnerService(IAdPermissionProvider.class);
        if (iAdPermissionProvider != null) {
            try {
                if (!iAdPermissionProvider.hasPermissions(GlobalInfo.getContext(), Arrays.asList("android.permission.REORDER_TASKS"))) {
                    ActivityManager activityManager = (ActivityManager) GlobalInfo.getContext().getSystemService("activity");
                    for (ActivityManager.RunningTaskInfo runningTaskInfo : com_ss_android_downloadlib_utils_ToolUtils_407599414_android_app_ActivityManager_getRunningTasks(activityManager, 20)) {
                        if (GlobalInfo.getContext().getPackageName().equals(com_ss_android_downloadlib_utils_ToolUtils_407599414_android_content_ComponentName_getPackageName(runningTaskInfo.topActivity))) {
                            activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "tryMoveAppToFront", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean whetherNeedOptScopedStoragePermission() {
        ApplicationInfo applicationInfo;
        try {
            if (pm == null) {
                pm = GlobalInfo.getContext().getPackageManager();
            }
            if (hostPackageInfo == null) {
                hostPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(pm, GlobalInfo.getContext().getPackageName(), 0);
            }
            PackageInfo packageInfo = hostPackageInfo;
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.targetSdkVersion < 30) {
                    return false;
                }
                return true;
            }
            AdEventHandler.getInstance().sendUserEvent("bdal_get_application_info_failed", null, null);
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "whetherNeedOptScopedStoragePermission", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean whetherTopActivitySingleTask() {
        ActivityManager activityManager = (ActivityManager) GlobalInfo.getContext().getSystemService("activity");
        PackageManager packageManager = GlobalInfo.getContext().getPackageManager();
        List listCom_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks = com_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks(activityManager, 1);
        if (listCom_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks != null) {
            try {
                if (listCom_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks.size() > 0) {
                    Iterator it = com_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks(activityManager, ((ActivityManager.RunningTaskInfo) listCom_ss_android_downloadlib_utils_ToolUtils_552749213_android_app_ActivityManager_getRunningTasks.get(0)).numActivities).iterator();
                    while (it.hasNext()) {
                        if (packageManager.getActivityInfo(((ActivityManager.RunningTaskInfo) it.next()).topActivity, 128).launchMode == 2) {
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "whetherTopActivitySingleTask", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static JSONObject copyJson(JSONObject jSONObject) {
        return com.ss.android.download.api.utils.ToolUtils.copyJson(jSONObject);
    }

    public static String getNotEmptyStr(String... strArr) {
        return com.ss.android.download.api.utils.ToolUtils.getNotEmptyStr(strArr);
    }

    public static long getReportableSpaceMB(long j) {
        return DownloadUtils.getReportableSpaceMB(j);
    }

    public static String hexToString(String str) {
        return DownloadUtils.hexToString(str);
    }

    public static JSONObject mergeJson(JSONObject... jSONObjectArr) {
        return com.ss.android.download.api.utils.ToolUtils.mergeJson(jSONObjectArr);
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static String getFilteredDownloadUrl(String str) {
        return Uri.parse(str).getLastPathSegment();
    }

    public static int idealLongArraySize(int i) {
        return idealByteArraySize(i * 8) / 8;
    }

    public static boolean exists(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new File(str).exists();
        }
        return false;
    }

    public static long getExternalAvailableSpaceBytes(long j) {
        try {
            return getAvailableSpaceBytes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(GlobalInfo.getContext()), j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getExternalAvailableSpaceBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }

    public static File getExternalStorageFile(Context context) {
        if (!whetherNeedOptScopedStoragePermission()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
        }
        if (context == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
    }

    public static <T> T getNonNull(T... tArr) {
        if (tArr != null) {
            for (T t2 : tArr) {
                if (t2 != null) {
                    return t2;
                }
            }
            throw new IllegalArgumentException("args is null");
        }
        throw new IllegalArgumentException("args is null");
    }

    public static int getRealFunnelType(NativeDownloadModel nativeDownloadModel) {
        if (AdMarketOpenSubManager.getInstance().canOpenMarket(nativeDownloadModel, true, null)) {
            return 2;
        }
        if (nativeDownloadModel.getController().getDownloadMode() == 4) {
            return 5;
        }
        return nativeDownloadModel.getFunnelType();
    }

    public static boolean isDownloadFileExist(String str) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return false;
        }
        return true;
    }

    public static boolean checkFromStar(NativeDownloadModel nativeDownloadModel) {
        JSONObject extra = nativeDownloadModel.getModel().getExtra();
        if (extra == null) {
            return false;
        }
        try {
            String strOptString = extra.optString("star_atlas_log_extra");
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            return new JSONObject(strOptString).optBoolean("is_star");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "checkFromStar", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorDataError(false, true, "解析星图场景数据时发生异常");
            return false;
        }
    }

    public static PackageInfo getApkFilePackageInfo(NativeDownloadModel nativeDownloadModel) {
        DownloadInfo downloadInfo;
        if (nativeDownloadModel == null || (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId())) == null) {
            return null;
        }
        try {
            return AppDownloadUtils.parseApkFile(GlobalInfo.getContext(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.ToolUtils", "getApkFilePackageInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static int getTargetSdkVersion(Context context) {
        int i = 0;
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.targetSdkVersion;
            return i;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getTargetSdkVersion", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static long getTotalSpaceBytes(File file) {
        long jM775xc3278cb2 = -1;
        if (file == null) {
            return -1L;
        }
        try {
            jM775xc3278cb2 = m775xc3278cb2(new StatFs(file.getAbsolutePath()));
            return jM775xc3278cb2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.ToolUtils", "getTotalSpaceBytes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jM775xc3278cb2;
        }
    }

    public static boolean isInstalledApp(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return false;
        }
        return getInstalledAppInfo(downloadModel.getPackageName(), downloadModel.getVersionCode(), downloadModel.getVersionName()).isInstall();
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isNoSpaceLeftStatus(BaseException baseException) {
        if (baseException == null) {
            return false;
        }
        int errorCode = baseException.getErrorCode();
        String message = baseException.getMessage();
        if (errorCode != 1006 && errorCode != 1052) {
            if ((errorCode != 1023 && errorCode != 1039 && errorCode != 1040 && errorCode != 1036) || TextUtils.isEmpty(message) || !message.contains("ENOSPC (No space left on device)")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean isOpenUrlValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (pm == null) {
            pm = GlobalInfo.getContext().getPackageManager();
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        try {
            PackageManager packageManager = pm;
            if (packageManager != null) {
                if (intent.resolveActivity(packageManager) != null) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.ToolUtils", "isOpenUrlValid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static HashMap<String, String> jsonToMap(JSONObject jSONObject) {
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "jtma", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    public static String md5Hex(String str) throws NoSuchAlgorithmException {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return toHexString(messageDigest.digest());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String bytesToHuman(long j) {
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
                return format(j, j2, strArr[i]);
            }
            i++;
        } while (i < 5);
        return null;
    }

    public static boolean checkWritePermission(boolean z) {
        if (z) {
            if (!PermissionUtils.hasPermission("android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.hasPermission("android.permission.READ_MEDIA_AUDIO") && !PermissionUtils.hasPermission("android.permission.READ_MEDIA_VIDEO")) {
                return false;
            }
            return true;
        }
        return PermissionUtils.hasPermission("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static String getSizeStr(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= 1073741824) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j / 1073741824);
            sb.append("G");
            return StringBuilderCache.release(sb);
        }
        if (j >= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j / Config.DEFAULT_MAX_FILE_LENGTH);
            sb2.append("M");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(decimalFormat.format(j / 1048576.0f));
        sb3.append("M");
        return StringBuilderCache.release(sb3);
    }

    public static boolean isAppActivatedByUrl(String str) {
        String strM778xc7f0780e;
        if (pm == null) {
            pm = GlobalInfo.getContext().getPackageManager();
        }
        ComponentName componentNameResolveActivity = new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(pm);
        if (componentNameResolveActivity != null && m778xc7f0780e(componentNameResolveActivity) != null) {
            strM778xc7f0780e = m778xc7f0780e(componentNameResolveActivity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity.resolvePackageName-->");
            sb.append(strM778xc7f0780e);
            Logger.d("ToolUtils", StringBuilderCache.release(sb));
        } else {
            strM778xc7f0780e = null;
        }
        return isAppActivatedByPKG(strM778xc7f0780e);
    }

    public static boolean isInstalledApp(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return false;
        }
        return getInstalledAppInfo(nativeDownloadModel.getPackageName(), nativeDownloadModel.getVersionCode(), nativeDownloadModel.getVersionName()).isInstall();
    }

    public static Uri jointIgnoreInterceptInMarketScheme(Uri uri) {
        if (uri != null && DownloadSetting.obtainGlobal().optInt("joint_ignore_intercept_in_scheme", 0) == 1) {
            String packageNameFromUri = MarketUriUtils.getPackageNameFromUri(uri);
            if (packageNameFromUri == null) {
                TTDownloaderMonitor.inst().monitorDataError(false, true, "jointIgnoreIntercept package = null");
                return uri;
            }
            DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(packageNameFromUri);
            if (downloadModel == null) {
                TTDownloaderMonitor.inst().monitorDataError(false, true, "jointIgnoreIntercept downloadModel = null");
                return uri;
            }
            if (DownloadInsideHelper.callSceneIsAdComplianceData(downloadModel)) {
                return uri.buildUpon().appendQueryParameter("ignoreIntercept", ProfileManager.VERSION).build();
            }
            return uri;
        }
        return uri;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0055: MOVE (r10 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17104981), block:B:31:0x0055 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String md5Hex(java.io.File r11) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "mdhex"
            java.lang.String r3 = "c.s.a.dow1.ut.ToolUtils"
            r10 = 0
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r9 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            if (r9 != 0) goto L12
            return r10
        L12:
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r8.<init>(r11)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r7 = 8192(0x2000, float:1.14794E-41)
            byte[] r2 = new byte[r7]     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L54
        L1b:
            r1 = 0
            int r0 = r8.read(r2, r1, r7)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L54
            if (r0 <= 0) goto L26
            r9.update(r2, r1, r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L54
            goto L1b
        L26:
            byte[] r0 = r9.digest()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L54
            java.lang.String r1 = toHexString(r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L54
            r8.close()     // Catch: java.io.IOException -> L32
            goto L3a
        L32:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L3a:
            return r1
        L3b:
            r1 = move-exception
            goto L41
        L3d:
            r1 = move-exception
            goto L56
        L3f:
            r1 = move-exception
            r8 = r10
        L41:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L54
            if (r8 == 0) goto L53
            r8.close()     // Catch: java.io.IOException -> L4c
            return r10
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L53:
            return r10
        L54:
            r1 = move-exception
            r10 = r8
        L56:
            if (r10 == 0) goto L63
            r10.close()     // Catch: java.io.IOException -> L5c
            throw r1
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L63:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.utils.ToolUtils.md5Hex(java.io.File):java.lang.String");
    }

    public static boolean isAppActivatedByPKG(String str) {
        File file;
        Context context = GlobalInfo.getContext();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (TextUtils.isEmpty(str) || !isInstalledApp(context, str)) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29 && iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("get_ext_dir_mode") == 1) {
                file = getExtDir(context, str);
            } else {
                String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("android/data/");
                sb.append(str);
                file = new File(path, StringBuilderCache.release(sb));
            }
            if (!file.exists()) {
                return false;
            }
            long lastModifiedTime = FileUtils.getLastModifiedTime(file);
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (m779x9c37babe(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo) < lastModifiedTime) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isAppActivatedByPKG", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public static boolean isUpdateAppForGame(NativeDownloadModel nativeDownloadModel) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (nativeDownloadModel == null) {
            return false;
        }
        try {
            String packageName = nativeDownloadModel.getPackageName();
            int versionCode = nativeDownloadModel.getVersionCode();
            String versionName = nativeDownloadModel.getVersionName();
            DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
            if (TextUtils.isEmpty(packageName)) {
                return false;
            }
            if (pm == null) {
                pm = GlobalInfo.getContext().getPackageManager();
            }
            if (isInstalledApp(GlobalInfo.getContext(), packageName) && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(pm, packageName, 0)) != null) {
                downloadInstallInfo.setVersionCode(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL);
                IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
                if (iAdDownloadCheckerProvider != null) {
                    if (iAdDownloadCheckerProvider.isOpenUpgradeChecker() && !isAppNewVersion(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, versionCode, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, versionName)) {
                        downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE);
                    }
                } else {
                    IAdDownloadCheckerProvider downloadCheckerFactory = GlobalInfo.getDownloadCheckerFactory();
                    if (downloadCheckerFactory != null && downloadCheckerFactory.isOpenUpgradeChecker() && !isAppNewVersion(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, versionCode, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, versionName)) {
                        downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE);
                    }
                }
            }
            return downloadInstallInfo.isInstall();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isUpdateAppForGame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static NativeDownloadModel transferDownloadInfoIntoNativeDownloadModel(DownloadInfo downloadInfo) {
        try {
            AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
            builder.setId(downloadInfo.getUrl().hashCode());
            builder.setDownloadUrl(downloadInfo.getUrl());
            builder.setPackageName(downloadInfo.getPackageName());
            int i = 0;
            builder.setIsAd(false);
            builder.setVersionCode(downloadInfo.getAppVersionCode());
            builder.setMimeType(downloadInfo.getMimeType());
            builder.setAppName(downloadInfo.getName());
            builder.setAppIcon(downloadInfo.getIconUrl());
            builder.setIgnoreIntercept(downloadInfo.isIgnoreInterceptor());
            builder.setInstalledDate(downloadInfo.getInstalledTimeStamp());
            if (downloadInfo.isHasDoInstallation()) {
                i = 1;
            }
            builder.setHasDoInstallation(i);
            AdDownloadModel adDownloadModelBuild = builder.build();
            if (downloadInfo.getExtra() != null && downloadInfo.getExtra() != "") {
                JSONObject jSONObject = new JSONObject(downloadInfo.getExtra());
                adDownloadModelBuild.setExtra(jSONObject);
                if (jSONObject.optString("business_type") != "") {
                    adDownloadModelBuild.setModelType(Integer.parseInt(jSONObject.optString("business_type")));
                }
            }
            if (downloadInfo.getDownloadSettingString() != null && downloadInfo.getDownloadSettingString() != "") {
                adDownloadModelBuild.setDownloadSettings(new JSONObject(downloadInfo.getDownloadSettingString()));
            }
            AdDownloadEventConfig adDownloadEventConfigBuild = new AdDownloadEventConfig.Builder().build();
            AdDownloadController.Builder builder2 = new AdDownloadController.Builder();
            builder2.setLinkMode(downloadInfo.getLinkMode());
            return new NativeDownloadModel(adDownloadModelBuild, adDownloadEventConfigBuild, builder2.build(), downloadInfo.getId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "transferDownloadInfoIntoNativeDownloadModel", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject getBaseJson(NativeDownloadModel nativeDownloadModel) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (nativeDownloadModel == null) {
            return jSONObject;
        }
        try {
            copyJson(nativeDownloadModel.getExtra(), jSONObject);
            copyJson(nativeDownloadModel.getEventExtra(), jSONObject);
            jSONObject.putOpt("ttdownloader", 1);
            jSONObject.putOpt("download_url", nativeDownloadModel.getDownloadUrl());
            jSONObject.putOpt(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("rom_name", RomUtils.getName());
            jSONObject.putOpt("rom_version", RomUtils.getVersion());
            jSONObject.putOpt("funnel_type", Integer.valueOf(getRealFunnelType(nativeDownloadModel)));
            jSONObject.putOpt("os", RomUtils.getOs());
            jSONObject.putOpt("call_scene", Integer.valueOf(nativeDownloadModel.getCallScene()));
            jSONObject.putOpt("download_scene", Integer.valueOf(nativeDownloadModel.getDownloadScene()));
            jSONObject.putOpt("download_mode", Integer.valueOf(nativeDownloadModel.getDownloadMode()));
            if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().length() > 0) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("settings_enable", Integer.valueOf(i));
            jSONObject.putOpt("is_order_download", Integer.valueOf(nativeDownloadModel.getIsOrderDownload()));
            EventAppendUtils.appendDownloadSdkBasicInfo(jSONObject);
            EventAppendUtils.appendDownloadKeyStrategyInfo(jSONObject, nativeDownloadModel);
            if (getRealFunnelType(nativeDownloadModel) == 2) {
                EventAppendUtils.appendMarketParams(jSONObject, nativeDownloadModel);
            }
            if (RomUtils.isHarmony()) {
                EventAppendUtils.appendHarmonyOsInfo(jSONObject);
            } else {
                EventAppendUtils.appendPureModeSupportInfo(jSONObject);
            }
            if (RomUtils.isMiui()) {
                EventAppendUtils.appendMIUIPureModeInfo(jSONObject);
            }
            if (nativeDownloadModel.getComplianceItem() != null) {
                EventAppendUtils.appendComplianceInfo(jSONObject, nativeDownloadModel);
            }
            if (nativeDownloadModel.getDownloadScene() == 0) {
                EventAppendUtils.appendFeedPkgInfo(jSONObject, nativeDownloadModel);
            }
            EventAppendUtils.appendOrderDownloadInfo(jSONObject, nativeDownloadModel);
            EventAppendUtils.appendExtraUserInfo(jSONObject);
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("disable_tag_and_refer_in_ad_extra_data", 0) == 1) {
                jSONObject.remove("tag");
                jSONObject.remove("refer");
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "gbasj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "getBaseJson");
        }
        return jSONObject;
    }

    public static JSONObject copyJson(JSONObject jSONObject, JSONObject jSONObject2) {
        com.ss.android.download.api.utils.ToolUtils.copyJson(jSONObject, jSONObject2);
        return jSONObject2;
    }

    public static long optLong(JSONObject jSONObject, String str) {
        return com.ss.android.download.api.utils.ToolUtils.optLong(jSONObject, str);
    }

    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2dp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static long getAvailableSpaceBytes(File file, long j) {
        if (file == null) {
            return j;
        }
        try {
            j = DownloadUtils.getAvailableSpaceBytes(file.getAbsolutePath());
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getAvailableSpaceBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }

    public static String getFixLengthString(String str, int i) {
        if (i == 0) {
            return "";
        }
        if (!TextUtils.isEmpty(str) && str.length() > i) {
            return str.substring(0, i);
        }
        return str;
    }

    public static String getPackageNameFromApk(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
            if (packageArchiveInfo != null) {
                return com_ss_android_downloadlib_utils_ToolUtils_2023414146_android_content_pm_ApplicationInfo_packageName(packageArchiveInfo.applicationInfo);
            }
            return "";
        }
        return null;
    }

    public static Signature[] getSignaturesByApkFilePath(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 64);
            if (packageArchiveInfo != null) {
                return packageArchiveInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.ToolUtils", "getSignaturesByApkFilePath", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static boolean isApkFileInstalled(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String packageNameFromApk = getPackageNameFromApk(context, str);
        if (TextUtils.isEmpty(packageNameFromApk) || !isInstalledApp(context, packageNameFromApk)) {
            return false;
        }
        return true;
    }

    public static boolean isInstalledApp(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        List listM776xff7e05d1 = m776xff7e05d1(context.getPackageManager(), intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (listM776xff7e05d1 == null || listM776xff7e05d1.size() <= 0) {
            return false;
        }
        return true;
    }

    public static JSONObject generateAppLinkDataReport(C12VK c12vk, AppLinkEventConfig appLinkEventConfig) {
        JSONObject jSONObject = new JSONObject();
        if (c12vk != null) {
            jSONObject = mergeJson(jSONObject, c12vk.LIZ());
        }
        if (appLinkEventConfig != null) {
            return mergeJson(jSONObject, appLinkEventConfig.LIZ());
        }
        return jSONObject;
    }

    public static Drawable getApkIconFromApk(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getApkIconFromApk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static Drawable getAppIcon(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 0).loadIcon(packageManager);
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getAppIcon", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static String getAppNameFromApK(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context == null || TextUtils.isEmpty(str) || (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return applicationInfo.loadLabel(packageManager).toString();
    }

    public static String getDownloadAppPackageName(Context context, String str) {
        String strM780xcd9b6ff4 = "";
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
                    if (packageArchiveInfo == null) {
                        return "";
                    }
                    strM780xcd9b6ff4 = m780xcd9b6ff4(packageArchiveInfo);
                    return strM780xcd9b6ff4;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getDownloadAppPackageName", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strM780xcd9b6ff4;
    }

    public static Intent getLaunchIntentForPackage(Context context, String str) {
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            return null;
        }
        if (!intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setPackage(null);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(2097152);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
    }

    public static Signature[] getSignaturesByPackageName(Context context, String str) {
        if (context != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.ToolUtils", "getSignaturesByPackageName", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    public static int getVersionCode(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                }
                return -1;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "gvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static String getVersionName(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
                }
                return "";
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "gvena", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public static boolean isColorSimilar(int i, int i2) {
        if (i == i2) {
            return true;
        }
        int i3 = i | ViewCompat.MEASURED_STATE_MASK;
        int i4 = i2 | ViewCompat.MEASURED_STATE_MASK;
        int iRed = Color.red(i3) - Color.red(i4);
        int iGreen = Color.green(i3) - Color.green(i4);
        int iBlue = Color.blue(i3) - Color.blue(i4);
        if (Math.sqrt((iRed * iRed) + (iGreen * iGreen) + (iBlue * iBlue)) < 120.0d) {
            return true;
        }
        return false;
    }

    public static boolean isGameUnionLive(JSONObject jSONObject, long j) {
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("product_type"), "live_union")) {
            return true;
        }
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && nativeDownloadModel.isFromGameUnionLive()) {
            return true;
        }
        return false;
    }

    public static boolean isIntentAvailable(Context context, Intent intent) {
        if (context != null) {
            try {
                List listCom_ss_android_downloadlib_utils_ToolUtils_1988055839_android_content_pm_PackageManager_queryIntentActivities = com_ss_android_downloadlib_utils_ToolUtils_1988055839_android_content_pm_PackageManager_queryIntentActivities(context.getPackageManager(), intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                if (listCom_ss_android_downloadlib_utils_ToolUtils_1988055839_android_content_pm_PackageManager_queryIntentActivities == null) {
                    return false;
                }
                if (listCom_ss_android_downloadlib_utils_ToolUtils_1988055839_android_content_pm_PackageManager_queryIntentActivities.isEmpty()) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isIntentAvailable", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isSignatureMatch(Signature[] signatureArr, Signature[] signatureArr2) {
        if (signatureArr == signatureArr2) {
            return true;
        }
        if (signatureArr == null || signatureArr2 == null || signatureArr.length != signatureArr2.length) {
            return false;
        }
        for (int i = 0; i < signatureArr.length; i++) {
            Signature signature = signatureArr[i];
            if (signature == null) {
                if (signatureArr2[i] != null) {
                    return false;
                }
            } else {
                if (!signature.equals(signatureArr2[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int compareVersion(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return -2;
            }
            if (str.equals(str2)) {
                return 0;
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
            int i = 0;
            int i2 = 0;
            while (i < iMin) {
                i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                if (i2 != 0) {
                    break;
                }
                i++;
            }
            if (i2 == 0) {
                for (int i3 = i; i3 < strArrSplit.length; i3++) {
                    if (Integer.parseInt(strArrSplit[i3]) > 0) {
                        return 1;
                    }
                }
                while (i < strArrSplit2.length) {
                    if (Integer.parseInt(strArrSplit2[i]) > 0) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
            if (i2 <= 0) {
                return -1;
            }
            return 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "com13ve", "java/lang/Exception", ProfileManager.VERSION);
            return -2;
        }
    }

    public static File getExtDir(Context context, String str) {
        String parent = null;
        File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getParentFile();
        if (parentFile != null) {
            parent = parentFile.getParent();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parent);
        sb.append(File.separator);
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getExtDir: file.toString()-->");
        sb2.append(file.toString());
        Logger.d("ToolUtils", StringBuilderCache.release(sb2));
        return file;
    }

    public static String getQueryMap(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str.contains("?") && str.indexOf("?") < str.length()) {
            str = str.substring(str.indexOf("?") + 1);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
        }
        String[] strArrSplit = str.split("&");
        HashMap map = new HashMap();
        for (String str3 : strArrSplit) {
            map.put(str3.split("=")[0], str3.split("=")[1]);
        }
        return (String) map.get(str2);
    }

    public static boolean isApkInstalled(Context context, String str) {
        PackageInfo packageArchiveInfo;
        if (context != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                    return false;
                }
                String strCom_ss_android_downloadlib_utils_ToolUtils_1539260785_android_content_pm_PackageInfo_packageName = com_ss_android_downloadlib_utils_ToolUtils_1539260785_android_content_pm_PackageInfo_packageName(packageArchiveInfo);
                int i = packageArchiveInfo.versionCode;
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), strCom_ss_android_downloadlib_utils_ToolUtils_1539260785_android_content_pm_PackageInfo_packageName, 0);
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i <= packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isapkins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dow1.ut.ToolUtils", "isapkins3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return false;
    }

    public static boolean isInstalledApp(Context context, String str) {
        boolean z;
        boolean z2;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) != null) {
            z = true;
        } else {
            z = false;
        }
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("fix_app_installed_check", 1) == 1) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 != z) {
                    try {
                        TTDownloaderMonitor.inst().monitorDataError(false, true, "app installed incorrect");
                        return z2;
                    } catch (Exception e2) {
                        e = e2;
                        z = z2;
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
                        TTDownloaderMonitor.inst().monitorException(true, false, e, e.getMessage());
                        return z;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return z;
    }

    public static boolean isInstalledApp(String str, int i, String str2) {
        return getInstalledAppInfo(str, i, str2).isInstall();
    }

    public static boolean isInstalledAppNeedUpgrade(String str, int i, String str2) {
        return getInstalledAppInfo(str, i, str2).isNeedUpgrade();
    }

    public static boolean isInstalledPackageMatch(Context context, String str, String str2) {
        if (!isPackageMatchApk(context, str, str2) && !isInstalledApp(context, str2)) {
            return false;
        }
        return true;
    }

    public static void safePut(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.putOpt(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String format(long j, long j2, String str) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new DecimalFormat("#.##").format(d));
        sb.append(" ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static int getInstalledAppStatus(String str, int i, String str2) {
        int i2 = DownloadInstallInfo.DOWNLOAD_INSTALL_DEFAULT;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        try {
            if (pm == null) {
                pm = GlobalInfo.getContext().getPackageManager();
            }
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(pm, str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                i2 = DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL;
                if (!isAppNewVersion(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, i, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, str2)) {
                    i2 = DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE;
                    return i2;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getInstalledAppStatus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return i2;
    }

    public static JSONObject generateTLoggerReport(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        JSONObject jSONObject = new JSONObject();
        if (downloadModel instanceof AdDownloadModel) {
            jSONObject = mergeJson(jSONObject, ((AdDownloadModel) downloadModel).toJson());
        }
        if (downloadController instanceof AdDownloadController) {
            jSONObject = mergeJson(jSONObject, ((AdDownloadController) downloadController).toJson());
        }
        if (downloadEventConfig instanceof AdDownloadEventConfig) {
            return mergeJson(jSONObject, ((AdDownloadEventConfig) downloadEventConfig).toJson());
        }
        return jSONObject;
    }

    public static String getTagValue(String str, String str2, NativeDownloadModel nativeDownloadModel) {
        String notEmptyStr;
        if (nativeDownloadModel.getExtra() != null) {
            notEmptyStr = getNotEmptyStr(str, nativeDownloadModel.getEventTag(), nativeDownloadModel.getExtra().optString("tag"), "embeded_ad");
        } else {
            notEmptyStr = getNotEmptyStr(str, nativeDownloadModel.getEventTag(), "embeded_ad");
        }
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (!"click".equals(str2)) {
            Regex regex = C19809912Vy.LIZ;
            if ((C19809912Vy.LIZIZ(nativeDownloadModel.getLogExtra()) || (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableDefaultTag() == 1)) && !"live_ad".equals(notEmptyStr)) {
                return "embeded_ad";
            }
            return notEmptyStr;
        }
        return notEmptyStr;
    }

    public static boolean isPackageMatchApk(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                File file = new File(str);
                if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !m777xd4e7e20d(packageArchiveInfo).equals(str2)) {
                    return false;
                }
                int i = packageArchiveInfo.versionCode;
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str2, 0);
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i == packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "isPackageMatchApk", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dow1.ut.ToolUtils", "isPackageMatchApk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return false;
    }

    public static String toHexString(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i >= 0 && i + i2 <= bArr.length) {
                int i3 = i2 * 2;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = bArr[i5 + i] & 255;
                    int i7 = i4 + 1;
                    char[] cArr2 = HEX_CHARS;
                    cArr[i4] = cArr2[i6 >> 4];
                    i4 = i7 + 1;
                    cArr[i7] = cArr2[i6 & 15];
                }
                return new String(cArr, 0, i3);
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("bytes is null");
    }

    public static DownloadInstallInfo getInstalledAppInfo(String str, int i, String str2) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
        if (TextUtils.isEmpty(str)) {
            return downloadInstallInfo;
        }
        try {
            if (pm == null) {
                pm = GlobalInfo.getContext().getPackageManager();
            }
            if (isInstalledApp(GlobalInfo.getContext(), str) && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(pm, str, 0)) != null) {
                downloadInstallInfo.setVersionCode(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL);
                IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
                if (iAdDownloadCheckerProvider != null) {
                    if (iAdDownloadCheckerProvider.isOpenUpgradeChecker() && !isAppNewVersion(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, i, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, str2)) {
                        downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE);
                        return downloadInstallInfo;
                    }
                } else {
                    TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
                    IAdDownloadCheckerProvider downloadCheckerFactory = GlobalInfo.getDownloadCheckerFactory();
                    if (downloadCheckerFactory != null && downloadCheckerFactory.isOpenUpgradeChecker() && tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixUpdateDelete() == 1 && !isAppNewVersion(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, i, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, str2)) {
                        downloadInstallInfo.setInstallStatus(DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE);
                        return downloadInstallInfo;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.ToolUtils", "getInstalledAppInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return downloadInstallInfo;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.ut.ToolUtils", "getInstalledAppInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return downloadInstallInfo;
    }

    public static boolean isAppNewVersion(int i, int i2, String str, String str2) {
        if (i2 == 0) {
            if (TextUtils.isEmpty(str2)) {
                return true;
            }
        } else if (i2 > 0 && i >= i2) {
            return true;
        }
        if (compareVersion(str, str2) >= 0) {
            return true;
        }
        return false;
    }
}
