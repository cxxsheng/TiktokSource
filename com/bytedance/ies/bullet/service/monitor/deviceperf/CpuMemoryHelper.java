package com.bytedance.ies.bullet.service.monitor.deviceperf;

import X.C1526980pjJ;
import X.C437200GyR;
import Y.ACallableS8S2100000_31;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CpuMemoryHelper {
    public static final CpuMemoryHelper INSTANCE = new CpuMemoryHelper();
    public static long LIZ = -1;
    public static final ConcurrentHashMap<String, ScheduledExecutorService> LIZIZ = new ConcurrentHashMap<>();

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(1);
        }
        Object[] objArr = {1};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1614129318);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(1);
    }

    public final long getMemorySizeOnWaring() {
        return LIZ;
    }

    public static Map LIZIZ() {
        C437200GyR currentCpuRate = ApmCpuManager.getInstance().getCurrentCpuRate();
        HashMap map = new HashMap();
        map.put("cpu_rate", Double.valueOf(currentCpuRate.LIZ));
        map.put("cpu_speed", Double.valueOf(currentCpuRate.LIZIZ));
        return map;
    }

    public final Map<String, Long> getMemory() {
        HashMap map = new HashMap();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        long j2 = 1024;
        map.put("mem_java_total", Long.valueOf(j / j2));
        map.put("mem_java_free", Long.valueOf(jFreeMemory / j2));
        map.put("mem_java_used", Long.valueOf((j - jFreeMemory) / j2));
        return map;
    }

    public final void setMemorySizeOnWaring(long j) {
        LIZ = j;
    }

    public static void LIZJ(String sessionId) {
        Object obj;
        C1526980pjJ c1526980pjJ;
        Object systemService;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        ComponentName componentName2;
        String shortString;
        BulletContainerContext containerContext;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
        String shortString2 = null;
        if (context != null && (containerContext = context.getContainerContext()) != null) {
            obj = containerContext.LJIIJ;
        } else {
            obj = null;
        }
        if ((obj instanceof C1526980pjJ) && (c1526980pjJ = (C1526980pjJ) obj) != null) {
            AtomicBoolean atomicBoolean = c1526980pjJ.LIZJ;
            if (atomicBoolean != null && !atomicBoolean.get()) {
                return;
            }
            Application application = BulletEnv.Companion.getInstance().getApplication();
            if (application != null) {
                systemService = application.getSystemService("activity");
            } else {
                systemService = null;
            }
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            try {
                runningTaskInfo = (ActivityManager.RunningTaskInfo) LIZ((ActivityManager) systemService).get(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.dev29.cpu9", "recaci", "java/lang/Exception", ProfileManager.VERSION);
                BulletLogger.INSTANCE.printReject(e, "recordActivityInfo exception", "CpuMemoryHelper");
                runningTaskInfo = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (runningTaskInfo != null) {
                componentName = runningTaskInfo.baseActivity;
                componentName2 = runningTaskInfo.topActivity;
            } else {
                componentName = null;
                componentName2 = null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("time:" + jCurrentTimeMillis + ',');
            StringBuilder sb2 = new StringBuilder("Running TaskInfo:topActivity=");
            if (componentName2 != null) {
                shortString = componentName2.toShortString();
            } else {
                shortString = null;
            }
            sb2.append(shortString);
            sb2.append(",baseActivity=");
            if (componentName != null) {
                shortString2 = componentName.toShortString();
            }
            sb2.append(shortString2);
            sb2.append(',');
            sb.append(sb2.toString());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
            c1526980pjJ.LJ = string;
        }
    }

    public static void LIZLLL(String sessionId, String stepName) {
        C1526980pjJ c1526980pjJ;
        BulletContainerContext containerContext;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        final BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
        if (context != null && context.getUseCardMode()) {
            return;
        }
        Object obj = null;
        if (context != null && (containerContext = context.getContainerContext()) != null) {
            obj = containerContext.LJIIJ;
        }
        if ((obj instanceof C1526980pjJ) && (c1526980pjJ = (C1526980pjJ) obj) != null) {
            AtomicBoolean atomicBoolean = c1526980pjJ.LIZJ;
            if (atomicBoolean != null && !atomicBoolean.get()) {
                return;
            }
            long j = LIZ;
            if (j != -1) {
                c1526980pjJ.LIZIZ(j, sessionId, "memory_warning");
            }
            if (Intrinsics.areEqual(stepName, "view_load_cancel")) {
                Task.callInBackground(new ACallableS8S2100000_31(c1526980pjJ, sessionId, stepName, 4)).onSuccess(new Continuation() { // from class: X.0pjN
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        AbsBulletMonitorCallback monitorCallback;
                        BulletContext bulletContext = context;
                        if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                            monitorCallback.LJIIL();
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                Task.callInBackground(new ACallableS8S2100000_31(c1526980pjJ, stepName, sessionId, 5));
            }
        }
    }

    public static boolean LJ(String userInterActiveKey, boolean z) {
        Intrinsics.checkNotNullParameter(userInterActiveKey, "userInterActiveKey");
        if (z) {
            for (String str : LIZIZ.keySet()) {
                ConcurrentHashMap<String, ScheduledExecutorService> concurrentHashMap = LIZIZ;
                ScheduledExecutorService scheduledExecutorService = concurrentHashMap.get(userInterActiveKey);
                if (scheduledExecutorService == null || !scheduledExecutorService.isShutdown()) {
                    ScheduledExecutorService scheduledExecutorService2 = concurrentHashMap.get(str);
                    if (scheduledExecutorService2 != null) {
                        scheduledExecutorService2.shutdownNow();
                    }
                }
            }
            LIZIZ.clear();
            return true;
        }
        ConcurrentHashMap<String, ScheduledExecutorService> concurrentHashMap2 = LIZIZ;
        if (concurrentHashMap2.get(userInterActiveKey) == null) {
            return false;
        }
        ScheduledExecutorService scheduledExecutorService3 = concurrentHashMap2.get(userInterActiveKey);
        if (scheduledExecutorService3 != null && scheduledExecutorService3.isShutdown()) {
            return true;
        }
        ScheduledExecutorService scheduledExecutorService4 = concurrentHashMap2.get(userInterActiveKey);
        if (scheduledExecutorService4 != null) {
            scheduledExecutorService4.shutdownNow();
        }
        concurrentHashMap2.remove(userInterActiveKey);
        return true;
    }
}
