package com.tt.miniapp.monitor.performance.until;

import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessHelper {
    public static final ProcessHelper INSTANCE = new ProcessHelper();

    public static List com_tt_miniapp_monitor_performance_until_ProcessHelper_1505938947_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1505938947);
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
    public static final int getMainProcessPid(Context context) {
        int i = -1;
        if (context == null) {
            return -1;
        }
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        String packageName = context.getPackageName();
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : com_tt_miniapp_monitor_performance_until_ProcessHelper_1505938947_android_app_ActivityManager_getRunningAppProcesses(activityManager)) {
                if (Intrinsics.areEqual(runningAppProcessInfo.processName, packageName)) {
                    i = runningAppProcessInfo.pid;
                    return i;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.mon.pe.unt.pro226", "gmaiprpid", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMainProcessPid error:");
            sb.append(th.getMessage());
            BdpLogger.e("ProcessHelper", StringBuilderCache.release(sb));
        }
        return i;
    }
}
