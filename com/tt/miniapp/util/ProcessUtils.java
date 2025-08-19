package com.tt.miniapp.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* loaded from: classes3.dex */
public class ProcessUtils {
    public static String sCurProcessName;
    public static String sIsCurProcessIdentify;
    public static Boolean sIsMainProcess;
    public static Boolean sIsMiniAppProcess;
    public static Boolean sIsMiniGameProcess;

    public static List com_tt_miniapp_util_ProcessUtils_1303510543_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1303510543);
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

    public static List com_tt_miniapp_util_ProcessUtils_2010229350_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(2010229350);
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

    public static String getCurSimpleProcessIdentify() {
        return transformProcessTypeToSimple(getProcessIdentify());
    }

    public static boolean isBdpProcess() {
        if (!isMiniAppProcess() && !isMiniGameProcess()) {
            return false;
        }
        return true;
    }

    public static boolean isMainProcess() {
        Boolean bool = sIsMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        return isMainProcess(BdpBaseApp.getApplication());
    }

    public static boolean isMiniAppProcess() {
        Boolean bool = sIsMiniAppProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(isMiniAppProcess(getCurProcessName(BdpBaseApp.getApplication())));
        sIsMiniAppProcess = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean isMiniGameProcess() {
        Boolean bool = sIsMiniGameProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(isMiniGameProcess(getCurProcessName(BdpBaseApp.getApplication())));
        sIsMiniGameProcess = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static String getCurrentProcessNameByActivityThread() {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.pro28", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", th.toString());
            return null;
        }
    }

    public static String getCurrentProcessNameByApplication() {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                return Application.getProcessName();
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.pro28", "gcuprnabapp2", "java/lang/Throwable", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", th.toString());
            return null;
        }
    }

    public static void killCurrentMiniAppProcess() {
        if (isBdpProcess()) {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "killCurrentMiniAppProcess", "java/lang/InterruptedException", ProfileManager.VERSION);
                BdpLogger.e("MiniAppProcessUtils", e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
        }
    }

    public static String getProcessIdentify() throws IOException {
        String str = sIsCurProcessIdentify;
        if (str != null) {
            return str;
        }
        Application application = BdpBaseApp.getApplication();
        if (isMainProcess(application)) {
            sIsCurProcessIdentify = "hostProcess";
            return "hostProcess";
        }
        String curProcessName = getCurProcessName(application);
        String[] strArrSplit = curProcessName.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(strArrSplit[1]);
            String strRelease = StringBuilderCache.release(sb);
            sIsCurProcessIdentify = strRelease;
            return strRelease;
        }
        if (curProcessName.endsWith(":miniappX")) {
            sIsCurProcessIdentify = ":miniappX";
            return ":miniappX";
        }
        ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(curProcessName);
        if (processMonitorWithProcessName != null) {
            String str2 = processMonitorWithProcessName.processIdentity;
            sIsCurProcessIdentify = str2;
            return str2;
        }
        return sIsCurProcessIdentify;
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
                    if (i <= 0) {
                        break;
                    }
                    sb2.append((char) i);
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("Process", "get processName = ", sb2.toString());
                }
                String string = sb2.toString();
                try {
                    bufferedReader.close();
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", e.toString());
                    return string;
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.tt.m.uti.pro28", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.uti.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.printStacktrace(e2);
                        ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", e2.toString());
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

    public static boolean isMiniAppProcess(String str) {
        if (str != null && str.contains(":miniapp")) {
            return true;
        }
        return false;
    }

    public static boolean isMiniGameProcess(String str) {
        if (str != null && str.contains(":minigame")) {
            return true;
        }
        return false;
    }

    public static String transformProcessTypeToSimple(String str) {
        if (TextUtils.equals("hostProcess", str)) {
            return "main";
        }
        if (str != null) {
            return str.replace(Constants.COLON_SEPARATOR, "");
        }
        return str;
    }

    public static String getCurrentProcessName(Context context) throws IOException {
        String currentProcessNameByApplication = getCurrentProcessNameByApplication();
        sCurProcessName = currentProcessNameByApplication;
        if (!TextUtils.isEmpty(currentProcessNameByApplication)) {
            return sCurProcessName;
        }
        String currentProcessNameByActivityThread = getCurrentProcessNameByActivityThread();
        sCurProcessName = currentProcessNameByActivityThread;
        if (!TextUtils.isEmpty(currentProcessNameByActivityThread)) {
            return sCurProcessName;
        }
        String currentProcessNameByAms = getCurrentProcessNameByAms(context);
        sCurProcessName = currentProcessNameByAms;
        if (!TextUtils.isEmpty(currentProcessNameByAms)) {
            return sCurProcessName;
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        return curProcessNameFromProc;
    }

    public static boolean isMainProcess(Context context) {
        Boolean bool = sIsMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(isMainProcess(context, getCurProcessName(context)));
        sIsMainProcess = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static String getCurProcessName(Context context) throws IOException {
        String str = sCurProcessName;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : com_tt_miniapp_util_ProcessUtils_2010229350_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("MiniAppProcessUtils", "processName = ", runningAppProcessInfo.processName);
                    }
                    String str2 = runningAppProcessInfo.processName;
                    sCurProcessName = str2;
                    return str2;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "getCurProcessName", "java/lang/Exception", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", e.toString());
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        return curProcessNameFromProc;
    }

    public static String getCurrentProcessNameByAms(Context context) {
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : com_tt_miniapp_util_ProcessUtils_1303510543_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    sCurProcessName = str;
                    return str;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "getCurrentProcessNameByAms", "java/lang/Exception", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("MiniAppProcessUtils", e.toString());
            return null;
        }
    }

    public static void killCurrentProcess(Context context) throws InterruptedException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("killing Process: ");
        sb.append(getCurProcessName(context));
        BdpLogger.w("MiniAppProcessUtils", StringBuilderCache.release(sb));
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "killCurrentProcess", "java/lang/InterruptedException", ProfileManager.VERSION);
            BdpLogger.e("MiniAppProcessUtils", e);
        }
        killCurrentAppTask(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
    }

    public static void killCurrentAppTask(Context context) {
        List<ActivityManager.AppTask> appTasks;
        String strReplace;
        try {
            String curProcessName = getCurProcessName(context);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null && appTasks.size() > 0) {
                for (ActivityManager.AppTask appTask : appTasks) {
                    ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
                    if (component != null) {
                        int iIndexOf = curProcessName.indexOf(Constants.COLON_SEPARATOR);
                        if (iIndexOf >= 0) {
                            strReplace = curProcessName.substring(iIndexOf + 1).replace("miniapp", "");
                        } else {
                            strReplace = null;
                        }
                        String className = component.getClassName();
                        BdpLogger.i("MiniAppProcessUtils", "killCurrentAppTask processName", curProcessName, "miniAppProcessIndex", strReplace, "componentClassName", className);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiniappTabActivity");
                        sb.append(strReplace);
                        if (!className.endsWith(StringBuilderCache.release(sb))) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MiniappTabHostStackActivity");
                            sb2.append(strReplace);
                            if (className.endsWith(StringBuilderCache.release(sb2))) {
                            }
                        }
                        BdpLogger.i("MiniAppProcessUtils", "finishAndRemoveMiniAppTask");
                        appTask.finishAndRemoveTask();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.pro28", "killCurrentAppTask", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppProcessUtils", e);
        }
    }

    public static boolean isMainProcess(Context context, String str) {
        if (str != null && str.equals(context.getPackageName())) {
            return true;
        }
        return false;
    }
}
