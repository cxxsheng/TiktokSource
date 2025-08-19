package com.tt.miniapp.report.preload;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.util.ProcessUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class CollectMemoryAndCpuInfo {
    public static long mLastGcTime;
    public static final CollectMemoryAndCpuInfo INSTANCE = new CollectMemoryAndCpuInfo();
    public static final String[] memInfoFilter = {"VmHWM", "VmRSS", "VmData", "VmLib", "Threads"};

    public static List com_tt_miniapp_report_preload_CollectMemoryAndCpuInfo_352476566_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(352476566);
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

    @JvmStatic
    public static /* synthetic */ void getMLastGcTime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMemInfoFilter$annotations() {
    }

    @JvmStatic
    public static final void tryGc() {
        if (SystemClock.elapsedRealtime() - mLastGcTime > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            System.gc();
            mLastGcTime = SystemClock.elapsedRealtime();
        }
    }

    @JvmStatic
    public static final Map<String, Long> getCurProcessMemoryInfo() {
        String simpleProcessName = ProcessUtils.getCurSimpleProcessIdentify();
        CpuUsageUtil.InstantCpuTimes instantCpuTimes = CpuUsageUtil.getInstantCpuTimes();
        int iMyPid = Process.myPid();
        Intrinsics.checkNotNullExpressionValue(simpleProcessName, "simpleProcessName");
        HashMap<String, Long> processMemoryInfo = getProcessMemoryInfo(iMyPid, simpleProcessName, memInfoFilter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleProcessName);
        sb.append("_app_usage_time");
        processMemoryInfo.put(StringBuilderCache.release(sb), Long.valueOf(instantCpuTimes.appUsageTime));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(simpleProcessName);
        sb2.append("_total_usage_time");
        processMemoryInfo.put(StringBuilderCache.release(sb2), Long.valueOf(instantCpuTimes.totalUsageTime));
        long j = 1024;
        long jFreeMemory = Runtime.getRuntime().freeMemory() / j;
        long j2 = Runtime.getRuntime().totalMemory() / j;
        long jMaxMemory = Runtime.getRuntime().maxMemory() / j;
        Long lValueOf = Long.valueOf(jFreeMemory);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(simpleProcessName);
        sb3.append("_runtime_free_memory");
        processMemoryInfo.put(StringBuilderCache.release(sb3), lValueOf);
        Long lValueOf2 = Long.valueOf(j2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(simpleProcessName);
        sb4.append("_runtime_total_memory");
        processMemoryInfo.put(StringBuilderCache.release(sb4), lValueOf2);
        Long lValueOf3 = Long.valueOf(jMaxMemory);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(simpleProcessName);
        sb5.append("_runtime_max_memory");
        processMemoryInfo.put(StringBuilderCache.release(sb5), lValueOf3);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(simpleProcessName);
        sb6.append("_runtime_used_memory");
        processMemoryInfo.put(StringBuilderCache.release(sb6), Long.valueOf(j2 - jFreeMemory));
        return processMemoryInfo;
    }

    @JvmStatic
    public static final Map<String, Long> getHostAndAppXMemoryInfo(Context context) {
        ActivityManager activityManager;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            if (activityManager == null) {
                Map<String, Long> mapEmptyMap = Collections.emptyMap();
                Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap()");
                return mapEmptyMap;
            }
            List<ActivityManager.RunningAppProcessInfo> listCom_tt_miniapp_report_preload_CollectMemoryAndCpuInfo_352476566_android_app_ActivityManager_getRunningAppProcesses = com_tt_miniapp_report_preload_CollectMemoryAndCpuInfo_352476566_android_app_ActivityManager_getRunningAppProcesses(activityManager);
            if (listCom_tt_miniapp_report_preload_CollectMemoryAndCpuInfo_352476566_android_app_ActivityManager_getRunningAppProcesses == null) {
                Map<String, Long> mapEmptyMap2 = Collections.emptyMap();
                Intrinsics.checkNotNullExpressionValue(mapEmptyMap2, "emptyMap()");
                return mapEmptyMap2;
            }
            HashMap map = new HashMap();
            String curSimpleProcessIdentify = ProcessUtils.getCurSimpleProcessIdentify();
            CpuUsageUtil.InstantCpuTimes instantCpuTimes = CpuUsageUtil.getInstantCpuTimes();
            new StringBuilder();
            map.put(O.C(curSimpleProcessIdentify, "_app_usage_time"), Long.valueOf(instantCpuTimes.appUsageTime));
            new StringBuilder();
            map.put(O.C(curSimpleProcessIdentify, "_total_usage_time"), Long.valueOf(instantCpuTimes.totalUsageTime));
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listCom_tt_miniapp_report_preload_CollectMemoryAndCpuInfo_352476566_android_app_ActivityManager_getRunningAppProcesses) {
                if (Intrinsics.areEqual(runningAppProcessInfo.processName, ProcessManager.getHostProcessMonitor().processName) || Intrinsics.areEqual(runningAppProcessInfo.processName, MiniAppLaunchInfoPool.getAppXProcessMonitor().processName)) {
                    if (Intrinsics.areEqual(runningAppProcessInfo.processName, ProcessManager.getHostProcessMonitor().processName)) {
                        str = ProcessManager.getHostProcessMonitor().processIdentity;
                    } else {
                        str = MiniAppLaunchInfoPool.getAppXProcessMonitor().processIdentity;
                    }
                    String simpleProcessName = ProcessUtils.transformProcessTypeToSimple(str);
                    int i = runningAppProcessInfo.pid;
                    Intrinsics.checkNotNullExpressionValue(simpleProcessName, "simpleProcessName");
                    map.putAll(getProcessMemoryInfo(i, simpleProcessName, memInfoFilter));
                }
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pre1.col12", "ghosandappxmem2i", "java/lang/Throwable", ProfileManager.VERSION);
            Map<String, Long> mapEmptyMap3 = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap3, "emptyMap()");
            return mapEmptyMap3;
        }
    }

    @JvmStatic
    public static final HashMap<String, Long> getProcessMemoryInfo(int i, String str, String[] strArr) {
        String str2;
        HashMap<String, Long> map = new HashMap<>();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/status");
            BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
            String line = bufferedReader.readLine();
            while (line != null) {
                String line2 = bufferedReader.readLine();
                int length = strArr.length;
                int i2 = 0;
                while (true) {
                    str2 = null;
                    if (i2 >= length) {
                        break;
                    }
                    String str3 = strArr[i2];
                    if (!StringsKt__StringsJVMKt.startsWith$default(line, str3, false, 2, null)) {
                        i2++;
                    } else {
                        str2 = str3;
                        break;
                    }
                }
                if (str2 != null) {
                    List<String> listSplit = new Regex("\\s+").split(line, 0);
                    if (listSplit.size() >= 2) {
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append('_');
                            sb2.append(str2);
                            map.put(StringBuilderCache.release(sb2), Long.valueOf(Long.parseLong(listSplit.get(1))));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pre1.col12", "gprmem2i", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                line = line2;
            }
            bufferedReader.close();
            return map;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.tt.m.rep1.pre1.col12", "gprmem2i", "java/lang/Throwable", ProfileManager.VERSION);
            return map;
        }
    }
}
