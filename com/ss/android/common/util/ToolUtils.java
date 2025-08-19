package com.ss.android.common.util;

import O.O;
import X.C0HJF;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public final class ToolUtils {
    public static String mMsgProcessSuffix = ":push";
    public static boolean sCanSetStatusBar = true;
    public static String sCurProcessName;
    public static boolean sIsInited;
    public static boolean sIsMiui;
    public static String systemProperty;

    /* renamed from: com_ss_android_common_util_ToolUtils_-1366503666_android_app_ActivityManager_getRunningServices, reason: not valid java name */
    public static List m761x62e2ac48(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101302, activityManager)) {
            return activityManager.getRunningServices(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101302, activityManager, objArr)) {
            return activityManager.getRunningServices(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1366503666);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101302, "android/app/ActivityManager", "getRunningServices", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningServices(i);
    }

    /* renamed from: com_ss_android_common_util_ToolUtils_-1366503666_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m762x806a3d5a(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1366503666);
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

    /* renamed from: com_ss_android_common_util_ToolUtils_-1730191436_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m763x895047c4(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1730191436);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    /* renamed from: com_ss_android_common_util_ToolUtils_-177414163_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m764xe2744f7e(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-177414163);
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

    /* renamed from: com_ss_android_common_util_ToolUtils_-569684601_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m765x59436ca3(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-569684601);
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

    public static String com_ss_android_common_util_ToolUtils_1554518136_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1554518136);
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

    public static String getCurProcessName(Context context) {
        return com_ss_android_common_util_ToolUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_ToolUtils(context);
    }

    public static String getEmuiInfo() {
        return getSystemProperty("ro.build.version.emui");
    }

    public static boolean isFlyme() {
        String str = Build.DISPLAY;
        if (StringUtils.isEmpty(str) || str.indexOf("Flyme") < 0) {
            if (!StringUtils.isEmpty(Build.USER) && Build.USER.equals("flyme")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean isHuaweiDevice() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "isHuaweiDevice", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isMiui() {
        if (!sIsInited) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    sIsMiui = true;
                    sIsInited = true;
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            sIsInited = true;
        }
        return sIsMiui;
    }

    public static String getCurProcessNameFromProc() throws IOException {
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
                    if (i > 0) {
                        sb2.append((char) i);
                    } else {
                        Logger.debug();
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static void setCanSetStatusBar(boolean z) {
        sCanSetStatusBar = z;
    }

    public static void setMessageProcessSuffix(String str) {
        mMsgProcessSuffix = str;
    }

    public static String com_ss_android_common_util_ToolUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_ToolUtils(Context context) {
        if (TextUtils.isEmpty(ProcessNameLancet.getProcessNameFromLocal())) {
            ProcessNameLancet.sProcessName = com_ss_android_common_util_ToolUtils__getCurProcessName$___twin___(context);
        }
        return ProcessNameLancet.sProcessName;
    }

    public static boolean isMainProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName == null || curProcessName.contains(Constants.COLON_SEPARATOR) || !curProcessName.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static long isMainProcessRetId(Context context) {
        if (isMainProcess(context)) {
            return ThreadMethodProxy.currentThread().getId();
        }
        return 0L;
    }

    public static boolean isMessageProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName != null && curProcessName.endsWith(mMsgProcessSuffix)) {
            return true;
        }
        return false;
    }

    public static boolean isNoDexProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName != null && curProcessName.endsWith(":nodex")) {
            return true;
        }
        return false;
    }

    public static void clearDir(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    removeDir(fileArrListFiles[i].getAbsolutePath());
                } else if (fileArrListFiles[i].isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
        }
    }

    public static String handleZipEntryGetNameLeak(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            Logger.debug();
            str = str.replaceAll(O.C("..", File.separator), "");
            Logger.debug();
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "handleZipEntryGetNameLeak", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static boolean isEmui(String str) {
        if (TextUtils.isEmpty(str)) {
            str = getEmuiInfo();
        }
        if ((!TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) || isHuaweiDevice()) {
            return true;
        }
        return false;
    }

    public static void removeDir(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        removeDir(fileArrListFiles[i].getAbsolutePath());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void trySetStatusBarWithFullScreen(Window window) {
        if (window == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 1792);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "trySetStatusBarWithFullScreen", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static int areNotificationsEnabled(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Reflect reflectOn = Reflect.on(appOpsManager);
            Class<?> cls = Integer.TYPE;
            if (((Integer) reflectOn.call("checkOpNoThrow", new Class[]{cls, cls, String.class}, Integer.valueOf(((Integer) reflectOn.field(NotificationManagerCompat.OP_POST_NOTIFICATION, cls).get()).intValue()), Integer.valueOf(i), packageName).get()).intValue() == 0) {
                return 1;
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "are2not6ena2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static String com_ss_android_common_util_ToolUtils__getCurProcessName$___twin___(Context context) throws IOException {
        String str = sCurProcessName;
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : m765x59436ca3((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    Logger.debug();
                    String str2 = runningAppProcessInfo.processName;
                    sCurProcessName = str2;
                    return str2;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "com_ss_android_common_util_ToolUtils__getCurProcessName$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        return curProcessNameFromProc;
    }

    public static String getCacheDirPath(Context context) {
        if (context != null) {
            String path = null;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context) != null) {
                    path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath();
                } else {
                    File dir = context.getDir(O.C("/data/data/", context.getPackageName(), "/cache/"), 0);
                    if (dir != null) {
                        path = dir.getPath();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "getCacheDirPath", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!StringUtils.isEmpty(path)) {
                return path;
            }
            throw new NullPointerException("Cannot Create Cache Dir");
        }
        throw new NullPointerException("Context is NUll");
    }

    public static String getFilesDirPath(Context context) {
        if (context != null) {
            String path = null;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) != null) {
                    path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
                } else {
                    File dir = context.getDir(O.C("/data/data/", context.getPackageName(), "/files/"), 0);
                    if (dir != null) {
                        path = dir.getPath();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "getFilesDirPath", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!StringUtils.isEmpty(path)) {
                return path;
            }
            throw new NullPointerException("Cannot Create Files Dir");
        }
        throw new NullPointerException("Context is NUll");
    }

    public static String getSystemProperty(String str) throws IOException {
        String str2;
        BufferedReader bufferedReader;
        if (!StringUtils.isEmpty(systemProperty)) {
            return systemProperty;
        }
        BufferedReader bufferedReader2 = null;
        String line = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
        } catch (Throwable th) {
            th = th;
            str2 = null;
        }
        try {
            line = bufferedReader.readLine();
            bufferedReader.close();
            systemProperty = line;
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                return line;
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = line;
            bufferedReader2 = bufferedReader;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        return str2;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        return str2;
                    }
                }
                return str2;
            } catch (Throwable th3) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th3;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.com.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }

    public static String getUserSerial(Context context) {
        Object systemService;
        if (context == null || (systemService = context.getSystemService("user")) == null) {
            return null;
        }
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Process.class.getMethod("myUserHandle", null), Process.class, null);
            return String.valueOf(((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(systemService.getClass().getMethod("getSerialNumberForUser", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass()), systemService, new Object[]{objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke})).longValue());
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "getUserSerial", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            return null;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "getUserSerial", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return null;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.com.uti.ToolUtils", "getUserSerial", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            return null;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.com.uti.ToolUtils", "getUserSerial", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "getUserSerial", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isSubProcess(Context context, String str) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName != null && curProcessName.endsWith(str)) {
            return true;
        }
        return false;
    }

    public static boolean isApplicationForeground(Context context, String str) {
        return ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    public static boolean isInstalledApp(Context context, Intent intent) {
        List listM763x895047c4;
        if (intent == null || (listM763x895047c4 = m763x895047c4(context.getPackageManager(), intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) == null || listM763x895047c4.size() <= 0) {
            return false;
        }
        return true;
    }

    public static void addImageMedia(Context context, String str) {
        try {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(str))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "addImageMedia", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void addImageMedia2(Context context, String str) {
        try {
            C0HJF c0hjf = new C0HJF(context, str);
            MediaScannerConnection mediaScannerConnection = c0hjf.LIZ;
            if (mediaScannerConnection != null && mediaScannerConnection.isConnected()) {
                c0hjf.LIZ.disconnect();
            }
            MediaScannerConnection mediaScannerConnection2 = new MediaScannerConnection(context, c0hjf);
            c0hjf.LIZ = mediaScannerConnection2;
            mediaScannerConnection2.connect();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "addImageMedia2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Intent getLaunchIntentForPackage(Context context, String str) {
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
        }
        if (!intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setPackage(null);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(2097152);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
    }

    public static String getProviderAuthority(Context context, String str) {
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static boolean isInstalledApp(Context context, String str) {
        if (context == null || StringUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void openInstalledApp(Context context, String str) {
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
                intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "openInstalledApp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void setFlymeStatusBarDarkMode(boolean z, Window window) {
        try {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            if (z) {
                declaredField.set(attributes, Integer.valueOf(declaredField.getInt(attributes) | 512));
            } else {
                declaredField.set(attributes, Integer.valueOf(declaredField.getInt(attributes) & (-513)));
            }
            window.setAttributes(attributes);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "setFlymeStatusBarDarkMode", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void startPhoneScreen(Context context, String str) {
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(O.C("tel:", Uri.encode(str))));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "stphoscr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void clearDir(String str, Set<String> set) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    removeDir(fileArrListFiles[i].getAbsolutePath(), set);
                } else if (fileArrListFiles[i].isFile()) {
                    String name = fileArrListFiles[i].getName();
                    if (set == null || !set.contains(name)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
        }
    }

    public static long getDirectorySize(File file, boolean z) {
        long length;
        long j = 0;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "getDirectorySize", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!file.exists() && file.isDirectory()) {
            return 0L;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    length = getDirectorySize(file2, z);
                } else if (file2.isFile()) {
                    length = file2.length();
                }
                j += length;
            }
        }
        return j;
    }

    public static void installShortcut(Context context, String str) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        CharSequence applicationLabel;
        int i;
        if (context == null) {
            return;
        }
        try {
            Intent launchIntentForPackage = getLaunchIntentForPackage(context, str);
            if (launchIntentForPackage == null) {
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 0);
            Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
            String resourceName = resourcesForApplication.getResourceName(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.icon);
            try {
                i = packageManager.getActivityInfo(launchIntentForPackage.getComponent(), 0).labelRes;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "installShortcut", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                applicationLabel = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
            }
            if (i > 0) {
                applicationLabel = resourcesForApplication.getString(i);
                if (applicationLabel != null) {
                    Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                    intent.putExtra("android.intent.extra.shortcut.NAME", applicationLabel);
                    intent.putExtra("android.intent.extra.shortcut.INTENT", launchIntentForPackage);
                    intent.putExtra("launch_from", 1);
                    Intent.ShortcutIconResource shortcutIconResource = new Intent.ShortcutIconResource();
                    shortcutIconResource.packageName = str;
                    shortcutIconResource.resourceName = resourceName;
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", shortcutIconResource);
                    intent.putExtra("duplicate", false);
                    context.sendBroadcast(intent);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "installShortcut", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean isApkInstalled(Context context, String str) {
        PackageInfo packageArchiveInfo;
        if (context != null && str != null && !StringUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1)) == null) {
                    return false;
                }
                String strCom_ss_android_common_util_ToolUtils_1554518136_android_content_pm_PackageInfo_packageName = com_ss_android_common_util_ToolUtils_1554518136_android_content_pm_PackageInfo_packageName(packageArchiveInfo);
                int i = packageArchiveInfo.versionCode;
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), strCom_ss_android_common_util_ToolUtils_1554518136_android_content_pm_PackageInfo_packageName, 1);
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i <= packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "isapkins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "isapkins3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return false;
    }

    public static void removeDir(String str, Set<String> set) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        removeDir(fileArrListFiles[i].getAbsolutePath(), set);
                    } else {
                        String name = fileArrListFiles[i].getName();
                        if (set == null || !set.contains(name)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                        }
                    }
                }
            }
        }
    }

    public static void setMiuiStatusBarDarkMode(boolean z, Window window) {
        int i;
        try {
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            int i2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls2, cls2);
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, objArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "semiustabardarmod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void deleteShortCut(Context context, Intent intent, String str) {
        if (context != null && intent != null && !StringUtils.isEmpty(str)) {
            try {
                Intent intent2 = new Intent("com.android.launcher.action.UNINSTALL_SHORTCUT");
                intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                intent2.putExtra("android.intent.extra.shortcut.NAME", str);
                intent2.putExtra("duplicate", false);
                context.sendBroadcast(intent2);
                Logger.debug();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "deleteShortCut", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static boolean isPackageMatchApk(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        if (context != null && !StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            try {
                File file = new File(str);
                if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1)) == null || !m764xe2744f7e(packageArchiveInfo).equals(str2)) {
                    return false;
                }
                int i = packageArchiveInfo.versionCode;
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str2, 1);
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i == packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "isPackageMatchApk", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "isPackageMatchApk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return false;
    }

    public static boolean isServiceRunning(Context context, String str, String str2) {
        if (context != null && !StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            try {
                List<ActivityManager.RunningServiceInfo> listM761x62e2ac48 = m761x62e2ac48((ActivityManager) context.getSystemService("activity"), UserPublishActiveness.INVALID_VALUE);
                if (listM761x62e2ac48 != null && listM761x62e2ac48.size() > 0) {
                    for (ActivityManager.RunningServiceInfo runningServiceInfo : listM761x62e2ac48) {
                        if (str.equals(m762x806a3d5a(runningServiceInfo.service)) && str2.equals(runningServiceInfo.service.getClassName())) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "isServiceRunning", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void runApplication(Context context, String str, String str2) {
        Intent launchIntentForPackage;
        if (!StringUtils.isEmpty(str) && isInstalledApp(context, str) && (launchIntentForPackage = getLaunchIntentForPackage(context, str)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, launchIntentForPackage);
            return;
        }
        if (!StringUtils.isEmpty(str2)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.ToolUtils", "runApplication", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!StringUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(O.C("market://details?id=", str)));
            intent.addFlags(268435456);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.ToolUtils", "runApplication", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void trySetStatusBar(Context context, Window window, int i, boolean z) {
        if (context != null && window != null) {
            try {
                if (!sCanSetStatusBar) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, Integer.MIN_VALUE);
                    return;
                }
                if (isMiui()) {
                    if (!z) {
                        setMiuiStatusBarDarkMode(true, window);
                    } else {
                        setMiuiStatusBarDarkMode(false, window);
                    }
                } else if (isFlyme()) {
                    if (z) {
                        setFlymeStatusBarDarkMode(false, window);
                    } else {
                        setFlymeStatusBarDarkMode(true, window);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.ToolUtils", "trsestabar", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
