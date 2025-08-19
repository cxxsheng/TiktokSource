package com.ss.android.socialbase.downloader.utils;

import O.O;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadUtils {
    public static ConnectivityManager connectivityManager;
    public static final String TAG = "DownloadUtils";
    public static volatile boolean ENABLE_APP_DOWNLOADER = true;
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static String sCurProcessName = null;
    public static volatile AtomicInteger sMultiProcessMode = new AtomicInteger(-1);
    public static volatile int sPid = -1;

    public static int com_ss_android_socialbase_downloader_utils_DownloadUtils_1477635660_android_os_StatFs_getAvailableBlocks(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1477635660);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    public static long com_ss_android_socialbase_downloader_utils_DownloadUtils_1477635660_android_os_StatFs_getAvailableBytes(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104013, statFs)) {
            return statFs.getAvailableBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104013, statFs, objArr)) {
            return statFs.getAvailableBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1477635660);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBytes = statFs.getAvailableBytes();
        heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, Long.valueOf(availableBytes), extraInfo, true);
        return availableBytes;
    }

    public static List com_ss_android_socialbase_downloader_utils_DownloadUtils_2093243877_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(2093243877);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static String getCurProcessName(Context context) {
        return com_ss_android_socialbase_downloader_utils_DownloadUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_downloader(context);
    }

    public static boolean isChunkedTask(long j) {
        return j == -1;
    }

    public static boolean isMd5Valid(int i) {
        return i == 0 || i == 2;
    }

    public static String getDownloadPath() {
        return DownloadDirUtils.getDownloadPath();
    }

    public static int getPid() {
        if (sPid == -1) {
            sPid = Process.myPid();
        }
        return sPid;
    }

    public static boolean isMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static boolean isMultiProcessDBMode() {
        if (sMultiProcessMode.get() == 2) {
            return true;
        }
        return false;
    }

    public static boolean isMultiProcessNoDBMode() {
        if (sMultiProcessMode.get() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isNoWifiAndInNet() {
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext != null && !isWifi(appContext) && isNetworkConnected(appContext)) {
            return true;
        }
        return false;
    }

    public static boolean optimizeMultiProcess() {
        sMultiProcessMode.compareAndSet(-1, 0);
        if (sMultiProcessMode.get() <= 0) {
            return false;
        }
        return true;
    }

    public static String getCurProcessNameByApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                String processName = Application.getProcessName();
                if (Logger.debug() && !TextUtils.isEmpty(processName)) {
                    Logger.globalDebug(TAG, "getCurProcessNameByApplication", O.C("ProcessName: ", processName));
                }
                return processName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "getCurProcessNameByApplication", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static String getCurProcessNameByActivityThread() {
        String str = null;
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                String str2 = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                try {
                    if (Logger.debug() && !TextUtils.isEmpty(str2)) {
                        Logger.globalDebug(TAG, "getCurProcessNameByActivityThread", O.C("ProcessName: ", str2));
                    }
                    return str2;
                } catch (Throwable th) {
                    th = th;
                    str = str2;
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "getCurProcessNameByActivityThread", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return str;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    public static String getCurProcessNameFromProc() {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i <= 0) {
                        break;
                    }
                    sb2.append((char) i);
                }
                if (Logger.debug()) {
                    String str = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ProcessName: ");
                    sb3.append(sb2.toString());
                    Logger.globalDebug(str, "getCurProcessNameFromProc", StringBuilderCache.release(sb3));
                }
                String string = sb2.toString();
                safeClose(bufferedReader);
                return string;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                safeClose(bufferedReader);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static boolean cacheExpired(DownloadInfo downloadInfo) {
        return cacheExpiredWithHttp(downloadInfo, false);
    }

    public static void deleteAllDownloadFiles(DownloadInfo downloadInfo) {
        deleteAllDownloadFiles(downloadInfo, true);
    }

    public static String getLoggerTag(String str) {
        return Logger.downloaderTag(str);
    }

    public static String com_ss_android_socialbase_downloader_utils_DownloadUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_downloader(Context context) {
        String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return com_ss_android_socialbase_downloader_utils_DownloadUtils__getCurProcessName$___twin___(context);
        }
        return curProcessNameWithCache;
    }

    public static void ensureDirExists(String str) {
        if (str == null) {
            return;
        }
        ensureDirExists(new File(str));
    }

    public static ConnectivityManager getConnectivityManager(Context context) {
        ConnectivityManager connectivityManager2 = connectivityManager;
        if (connectivityManager2 == null) {
            ConnectivityManager connectivityManager3 = (ConnectivityManager) context.getSystemService("connectivity");
            connectivityManager = connectivityManager3;
            return connectivityManager3;
        }
        return connectivityManager2;
    }

    public static long getReportableSpaceMB(long j) {
        long j2 = 50;
        return ((j / Config.DEFAULT_MAX_FILE_LENGTH) / j2) * j2;
    }

    public static boolean isFileDownloaded(DownloadInfo downloadInfo) {
        return isFileDownloaded(downloadInfo, downloadInfo.isForce(), downloadInfo.getMd5());
    }

    public static void ensureDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static String getTempFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.tp", str);
    }

    public static String getThrowableMsg(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.ut.DownloadUtils", "getThrowableMsg", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return "throwable getMsg error";
        }
    }

    public static boolean isNetworkConnected(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(getConnectivityManager(context));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "isNetworkConnected", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isResponseCode304Error(Throwable th) {
        if (((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getTTNetHandler().getResponseCode(th) == 304) {
            return true;
        }
        return false;
    }

    public static String parseTTNetIp(String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR)) <= 0) {
            return "";
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String toHexString(byte[] bArr) {
        if (bArr != null) {
            return toHexString(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String com_ss_android_socialbase_downloader_utils_DownloadUtils__getCurProcessName$___twin___(Context context) {
        String str = sCurProcessName;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String curProcessNameByApplication = getCurProcessNameByApplication();
        sCurProcessName = curProcessNameByApplication;
        if (!TextUtils.isEmpty(curProcessNameByApplication)) {
            return sCurProcessName;
        }
        String curProcessNameByActivityThread = getCurProcessNameByActivityThread();
        sCurProcessName = curProcessNameByActivityThread;
        if (!TextUtils.isEmpty(curProcessNameByActivityThread)) {
            return sCurProcessName;
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        if (!TextUtils.isEmpty(curProcessNameFromProc)) {
            return sCurProcessName;
        }
        String curProcessNameByActivityManager = getCurProcessNameByActivityManager(context);
        sCurProcessName = curProcessNameByActivityManager;
        return curProcessNameByActivityManager;
    }

    public static long getContentLength(IDownloadHeadHttpConnection iDownloadHeadHttpConnection) {
        if (iDownloadHeadHttpConnection == null) {
            return -1L;
        }
        String respHeadFieldIgnoreCase = getRespHeadFieldIgnoreCase(iDownloadHeadHttpConnection, "Content-Length");
        if (TextUtils.isEmpty(respHeadFieldIgnoreCase)) {
            return parseContentLengthFromContentRange(iDownloadHeadHttpConnection);
        }
        try {
            return Long.parseLong(respHeadFieldIgnoreCase);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "gcon2len", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static String getEncodedStr(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 31 && cCharAt < 127) {
                sb.append(cCharAt);
            } else {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        return sb.toString();
    }

    public static int getNetworkType(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        if (context == null) {
            return 0;
        }
        try {
            ConnectivityManager connectivityManager2 = getConnectivityManager(context);
            if (connectivityManager2 == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager2)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return 0;
            }
            if (1 == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return 1;
            }
            return 2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static boolean isProcessNameSame(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String curProcessName = getCurProcessName(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext());
        if (curProcessName != null && curProcessName.equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(getConnectivityManager(context));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String listToJsonString(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (String str : list) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
                return jSONArray.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "listToJsonString", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return "";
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
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String parseDevicePostfix(String str) {
        try {
            if (!TextUtils.isEmpty(str) && TextUtils.isDigitsOnly(str)) {
                return String.valueOf(Long.valueOf(str).longValue() % 100);
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "parseDevicePostfix", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static void safeClose(Cursor... cursorArr) {
        if (cursorArr == null) {
            return;
        }
        for (Cursor cursor : cursorArr) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public static void clearAntiHijackDir(DownloadInfo downloadInfo) {
        DownloadSetting downloadSettingObtain;
        JSONObject jSONObjectOptJSONObject;
        if (downloadInfo != null && (jSONObjectOptJSONObject = (downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId())).optJSONObject("download_dir")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("ins_desc");
            if (!TextUtils.isEmpty(strOptString)) {
                deleteFile(downloadInfo.getSavePath(), strOptString);
            }
            String title = downloadInfo.getTitle();
            if (TextUtils.isEmpty(title)) {
                title = downloadInfo.getName();
            }
            String redirectSavePath = getRedirectSavePath(title, downloadSettingObtain);
            String savePath = downloadInfo.getSavePath();
            if (!TextUtils.isEmpty(redirectSavePath) && !TextUtils.isEmpty(savePath)) {
                File file = new File(redirectSavePath);
                File file2 = new File(savePath);
                while (file2.isDirectory() && TextUtils.equals(file.getName(), file2.getName())) {
                    deleteDirIfEmpty(file2.getPath());
                    file = file.getParentFile();
                    file2 = file2.getParentFile();
                    if (file == null || file2 == null) {
                        return;
                    }
                }
            }
        }
    }

    public static boolean deleteDirIfEmpty(String str) {
        if (Logger.debug()) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread:");
            sb.append(ThreadMethodProxy.currentThread());
            Logger.globalDebug(str2, "deleteDirIfEmpty", StringBuilderCache.release(sb));
        }
        if (DownloadFileUtils.getTypeByUri(str) == 1 && DownloadDirUtils.isSavePathSecurity(str) && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.isDirectory()) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                    return true;
                }
                if (Logger.debug()) {
                    Logger.globalDebug(TAG, "deleteDirIfEmpty", "Delete Failed");
                }
                return false;
            }
        }
        return false;
    }

    public static long getAvailableSpaceBytes(String str) throws BaseException {
        try {
            if (DownloadFileUtils.isMediaUri(str)) {
                str = new File(DownloadFileUtils.getFilePathFromUri(Uri.parse(str))).getParent();
            }
            return com_ss_android_socialbase_downloader_utils_DownloadUtils_1477635660_android_os_StatFs_getAvailableBytes(new StatFs(str));
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "getAvailableSpaceBytes", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            throw new BaseException(1050, e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "getAvailableSpaceBytes", "java/lang/Throwable", ProfileManager.VERSION);
            throw new BaseException(1052, th);
        }
    }

    public static String getCurProcessNameByActivityManager(Context context) {
        if (context == null) {
            return null;
        }
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : com_ss_android_socialbase_downloader_utils_DownloadUtils_2093243877_android_app_ActivityManager_getRunningAppProcesses(activityManager)) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (Logger.debug()) {
                            String str = TAG;
                            new StringBuilder();
                            Logger.globalDebug(str, "getCurProcessNameByActivityManager", O.C("ProcessName: ", runningAppProcessInfo.processName));
                        }
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "getCurProcessNameByActivityManager", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public static boolean hasDownloadCacheHeader(List<HttpHeader> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (HttpHeader httpHeader : list) {
            if (httpHeader != null && !TextUtils.isEmpty(httpHeader.getName()) && !TextUtils.isEmpty(httpHeader.getValue()) && "download-tc21-1-15".equals(httpHeader.getName()) && "download-tc21-1-15".equals(httpHeader.getValue())) {
                return true;
            }
        }
        return false;
    }

    public static String hexToString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "hexToString", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            return new String(bArr, "utf-8");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.ut.DownloadUtils", "hexToString", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return str;
        }
    }

    public static boolean isInsufficientSpaceError(Throwable th) {
        if (th == null) {
            return false;
        }
        if (th instanceof BaseException) {
            BaseException baseException = (BaseException) th;
            int errorCode = baseException.getErrorCode();
            if (errorCode == 1006) {
                return true;
            }
            if (errorCode != 1023 && errorCode != 1039 && errorCode != 1040 && errorCode != 1054 && errorCode != 1064) {
                return false;
            }
            String message = baseException.getMessage();
            if (TextUtils.isEmpty(message) || !message.contains("ENOSPC")) {
                return false;
            }
            return true;
        }
        if (!(th instanceof IOException)) {
            return false;
        }
        String throwableMsg = getThrowableMsg(th);
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("ENOSPC")) {
            return false;
        }
        return true;
    }

    public static boolean isNetworkError(Throwable th) {
        if (th == null || !(th instanceof BaseException)) {
            return false;
        }
        int errorCode = ((BaseException) th).getErrorCode();
        if (errorCode >= 2000) {
            if (errorCode < 3000) {
                return true;
            }
        } else if (errorCode == 1075 || errorCode == 1078 || errorCode == 1079 || errorCode == 1055 || errorCode == 1023 || errorCode == 1041 || errorCode == 1022 || errorCode == 1048 || errorCode == 1056 || errorCode == 1057 || errorCode == 1058 || errorCode == 1059 || errorCode == 1060 || errorCode == 1061 || errorCode == 1067 || errorCode == 1049 || errorCode == 1047 || errorCode == 1051 || errorCode == 1004 || errorCode == 1011 || errorCode == 1002 || errorCode == 1013) {
            return true;
        }
        return false;
    }

    public static List<String> jsonStringTolist(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "jsonStringTolist", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static long parseContentLengthFromContentRange(IDownloadHeadHttpConnection iDownloadHeadHttpConnection) throws NumberFormatException {
        if (iDownloadHeadHttpConnection == null) {
            return -1L;
        }
        String respHeadFieldIgnoreCase = getRespHeadFieldIgnoreCase(iDownloadHeadHttpConnection, "Content-Range");
        if (TextUtils.isEmpty(respHeadFieldIgnoreCase)) {
            return -1L;
        }
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("bytes (\\d+)-(\\d+)/\\d+").matcher(respHeadFieldIgnoreCase);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "parseContentLengthFromContentRange", "java/lang/Exception", ProfileManager.VERSION);
            Logger.globalError(TAG, "parseContentLengthFromContentRange", "Exception:" + e);
        }
        return -1L;
    }

    public static void safeClose(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public static String getMd5StatusMsg(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmd5 check code = ");
        sb.append(i);
        sb.append(", ");
        String strRelease = StringBuilderCache.release(sb);
        if (i != 99) {
            switch (i) {
                case 0:
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("md5 match");
                    return StringBuilderCache.release(sb2);
                case 1:
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("md5 not match");
                    return StringBuilderCache.release(sb3);
                case 2:
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("md5 empty");
                    return StringBuilderCache.release(sb4);
                case 3:
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append("ttmd5 version not support");
                    return StringBuilderCache.release(sb5);
                case 4:
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append("ttmd5 tag parser error");
                    return StringBuilderCache.release(sb6);
                case 5:
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease);
                    sb7.append("file not exist");
                    return StringBuilderCache.release(sb7);
                case 6:
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease);
                    sb8.append("get file md5 error");
                    return StringBuilderCache.release(sb8);
                default:
                    return strRelease;
            }
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(strRelease);
        sb9.append("unknown error");
        return StringBuilderCache.release(sb9);
    }

    public static int checkMd5Status(File file, String str) {
        return TTMd5.checkMd5(str, file);
    }

    public static boolean checkMd5Valid(DownloadFile downloadFile, String str) {
        return isMd5Valid(checkMd5Status(downloadFile, str));
    }

    public static String getString(Object obj, String str) {
        try {
            return (String) obj;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "gstr", "java/lang/ClassCastException", ProfileManager.VERSION);
            return str;
        }
    }

    public static boolean checkFileLength(DownloadInfo downloadInfo, DownloadFile downloadFile) {
        if (downloadInfo.getTotalBytes() > 0 && downloadFile.length() < downloadInfo.getTotalBytes()) {
            return false;
        }
        return true;
    }

    public static boolean checkMd5Valid(File file, String str) {
        return isMd5Valid(TTMd5.checkMd5(str, file));
    }

    public static String generateDistinctDirectory(String str, String str2) throws NoSuchAlgorithmException {
        if (!TextUtils.isEmpty(str)) {
            String strMd5Hex = md5Hex(str2);
            if (!TextUtils.isEmpty(strMd5Hex) && !str.contains(strMd5Hex)) {
                return new File(str, strMd5Hex).getAbsolutePath();
            }
            return str;
        }
        return str;
    }

    public static boolean getBoolean(Object obj, boolean z) {
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "gboo", "java/lang/ClassCastException", ProfileManager.VERSION);
            return z;
        }
    }

    public static String getErrorMsgWithTagPrefix(Throwable th, String str) {
        if (str == null) {
            return getThrowableMsg(th);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(getThrowableMsg(th));
        return StringBuilderCache.release(sb);
    }

    public static int getInt(Object obj, int i) {
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "gint3", "java/lang/ClassCastException", ProfileManager.VERSION);
            return i;
        }
    }

    public static String getTempFileSavePath(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return str;
    }

    public static boolean isWaitWifiAndInNet(BaseException baseException, DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.isOnlyWifi() && isNetworkConnected(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext())) {
            return true;
        }
        return false;
    }

    public static int checkMd5Status(DownloadFile downloadFile, String str) {
        if (downloadFile.isTypeFile()) {
            return TTMd5.checkMd5(str, downloadFile.getFile());
        }
        try {
            return TTMd5.checkMd5(str, downloadFile.getFile(), new DownloadFileRandomAccess(downloadFile.obtainInputStream()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "checkMd5Status", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 5;
        }
    }

    public static void deleteFile(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            DownloadFile downloadFile = new DownloadFile(str, str2, false, true);
            if (downloadFile.exists()) {
                if (Logger.debug()) {
                    String str3 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Path: ");
                    sb.append(downloadFile.getAbsolutePath());
                    Logger.globalDebug(str3, "deleteFile", StringBuilderCache.release(sb));
                }
                downloadFile.delete();
            }
        }
    }

    public static String getRespHeadFieldIgnoreCase(IDownloadHeadHttpConnection iDownloadHeadHttpConnection, String str) {
        if (iDownloadHeadHttpConnection != null && !TextUtils.isEmpty(str)) {
            String responseHeaderField = iDownloadHeadHttpConnection.getResponseHeaderField(str);
            if (TextUtils.isEmpty(responseHeaderField)) {
                responseHeaderField = iDownloadHeadHttpConnection.getResponseHeaderField(str.toLowerCase());
            }
            if (TextUtils.isEmpty(responseHeaderField)) {
                return iDownloadHeadHttpConnection.getResponseHeaderField(str.toUpperCase());
            }
            return responseHeaderField;
        }
        return null;
    }

    public static String getTargetFilePath(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (DownloadFileUtils.isMediaUri(str) && !DownloadFileUtils.checkUriInsert(str)) {
            return null;
        }
        return new DownloadFile(str, str2).getPath();
    }

    public static boolean isFileExist(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (DownloadFileUtils.isMediaUri(str) && !DownloadFileUtils.checkUriInsert(str)) {
            return false;
        }
        return new DownloadFile(str, str2).exists();
    }

    public static void securityDeleteFile(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            DownloadFile downloadFile = new DownloadFile(str, str2, true, true);
            if (downloadFile.exists()) {
                if (Logger.debug()) {
                    String str3 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Path: ");
                    sb.append(downloadFile.getAbsolutePath());
                    Logger.globalDebug(str3, "deleteFile", StringBuilderCache.release(sb));
                }
                downloadFile.delete();
            }
        }
    }

    public static void deleteAllDownloadFiles(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (downloadInfo.isForce() && !DownloadDirUtils.isSavePathSecurity(downloadInfo.getSavePath())) {
            z = false;
        } else if (z) {
            try {
                deleteFile(downloadInfo.getSavePath(), downloadInfo.getName());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "deleteAllDownloadFiles", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        deleteFile(downloadInfo.getTempPath(), downloadInfo.getTempName());
        if (downloadInfo.isSavePathRedirected()) {
            clearAntiHijackDir(downloadInfo);
        }
        if (z) {
            String strMd5Hex = md5Hex(downloadInfo.getUrl());
            if (!TextUtils.isEmpty(strMd5Hex) && !TextUtils.isEmpty(downloadInfo.getSavePath()) && downloadInfo.getSavePath().contains(strMd5Hex)) {
                deleteDirIfEmpty(downloadInfo.getSavePath());
            }
        }
    }

    public static String getRedirectSavePath(String str, DownloadSetting downloadSetting) {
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
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "getRedirectSavePath", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static boolean cacheExpiredWithHttp(DownloadInfo downloadInfo, boolean z) {
        boolean z2 = false;
        if (!downloadInfo.isDeleteCacheIfCheckFailed() && TextUtils.isEmpty(downloadInfo.getLastModified())) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug(TAG, downloadInfo, "cacheExpiredWithHttp", "Modify is empty, so just return cache");
            }
        } else {
            if (Logger.debugScene(downloadInfo)) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Curt=");
                sb.append(System.currentTimeMillis());
                sb.append(" expired=");
                sb.append(downloadInfo.getCacheExpiredTime());
                Logger.taskDebug(str, downloadInfo, "cacheExpiredWithHttp", StringBuilderCache.release(sb));
            }
            if (System.currentTimeMillis() > downloadInfo.getCacheExpiredTime() || z) {
                z2 = true;
            }
        }
        if (Logger.debugScene(downloadInfo)) {
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Name=");
            sb2.append(downloadInfo.getName());
            sb2.append(" expired=");
            sb2.append(z2);
            Logger.taskDebug(str2, downloadInfo, "cacheExpiredWithHttp", StringBuilderCache.release(sb2));
        }
        return z2;
    }

    public static String readStreamToString(InputStream inputStream, int i) {
        BufferedReader bufferedReader;
        String line;
        StringBuilder sb = new StringBuilder();
        if (inputStream != null && i > 0) {
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            } catch (Throwable th) {
                th = th;
            }
            do {
                try {
                    line = bufferedReader.readLine();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadUtils", "readStreamToString", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        safeClose(bufferedReader2);
                        safeClose(inputStream);
                        return sb.toString();
                    } catch (Throwable th3) {
                        safeClose(bufferedReader2);
                        safeClose(inputStream);
                        throw th3;
                    }
                }
                if (line != null) {
                    sb.append(line);
                } else {
                    safeClose(bufferedReader);
                    safeClose(inputStream);
                    return sb.toString();
                }
            } while (sb.length() <= i);
            String strSubstring = sb.substring(0, i);
            safeClose(bufferedReader);
            safeClose(inputStream);
            return strSubstring;
        }
        safeClose(inputStream);
        return sb.toString();
    }

    public static boolean isFileDownloaded(String str, String str2, boolean z) {
        return isFileDownloaded(str, str2, null, z);
    }

    public static int checkMd5Status(String str, String str2, String str3) {
        return checkMd5Status(new DownloadFile(str, str2), str3);
    }

    public static boolean isDownloadSuccessAndFileNotExist(int i, String str, String str2) {
        if (i == -3 && !isFileExist(str, str2)) {
            return true;
        }
        return false;
    }

    public static void clearDownloadFile(String str, String str2, String str3) {
        String str4 = String.format("%s.tp", str3);
        securityDeleteFile(str, str3);
        if (str2 != null) {
            str = str2;
        }
        securityDeleteFile(str, str4);
    }

    public static void setMultiProcessMode(int i, String str, boolean z) {
        if (z && !TextUtils.isEmpty(str) && str.endsWith(":downloader")) {
            return;
        }
        sMultiProcessMode.compareAndSet(-1, i);
    }

    public static boolean checkMd5Valid(String str, String str2, String str3) {
        return isMd5Valid(checkMd5Status(new DownloadFile(str, str2), str3));
    }

    public static String getTempFilePath(String str, String str2, String str3) {
        String targetFilePath;
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            targetFilePath = getTargetFilePath(str2, str3);
        } else {
            targetFilePath = getTargetFilePath(str, str3);
        }
        if (TextUtils.isEmpty(targetFilePath)) {
            return null;
        }
        return String.format("%s.tp", targetFilePath);
    }

    public static boolean isFileDownloaded(DownloadInfo downloadInfo, boolean z, String str) {
        if (!z && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            try {
                DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                if (DownloadFileUtils.existsAndNotEmpty(downloadFile) && checkFileLength(downloadInfo, downloadFile)) {
                    if (checkMd5Valid(downloadFile, str)) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "isFileDownloaded", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static boolean isFileDownloaded(String str, String str2, String str3, boolean z) {
        if (!z && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                DownloadFile downloadFile = new DownloadFile(str, str2);
                if (DownloadFileUtils.existsAndNotEmpty(downloadFile)) {
                    if (checkMd5Valid(downloadFile, str3)) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadUtils", "isFileDownloaded", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
