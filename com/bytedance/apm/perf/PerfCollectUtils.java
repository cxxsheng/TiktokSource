package com.bytedance.apm.perf;

import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class PerfCollectUtils {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C437200GyR getCpuRate() {
        /*
            java.lang.String r11 = "1"
            java.lang.String r10 = "getCpuRate"
            java.lang.String r9 = "c.b.apm.per1.PerfCollectUtils"
            X.0GyR r8 = new X.0GyR
            r8.<init>()
            long r14 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L63
            long r2 = com.bytedance.apm.util.CommonMonitorUtil.getAppCPUTime()     // Catch: java.lang.Exception -> L63
            boolean r4 = com.bytedance.apm.util.CommonMonitorUtil.isProcStatCanRead()     // Catch: java.lang.Exception -> L63
            r12 = 0
            if (r4 == 0) goto L20
            long r6 = com.bytedance.apm.util.CommonMonitorUtil.getTotalCPUTime()     // Catch: java.lang.Exception -> L63
            goto L22
        L20:
            r6 = 0
        L22:
            r0 = 360(0x168, double:1.78E-321)
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L28 java.lang.Exception -> L63
            goto L2e
        L28:
            r1 = move-exception
            java.lang.String r0 = "java/lang/InterruptedException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r10, r0, r11)     // Catch: java.lang.Exception -> L63
        L2e:
            long r0 = com.bytedance.apm.util.CommonMonitorUtil.getAppCPUTime()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L44
            long r4 = com.bytedance.apm.util.CommonMonitorUtil.getTotalCPUTime()     // Catch: java.lang.Exception -> L63
            long r4 = r4 - r6
            int r6 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r6 <= 0) goto L44
            float r7 = (float) r0     // Catch: java.lang.Exception -> L63
            float r6 = (float) r2     // Catch: java.lang.Exception -> L63
            float r7 = r7 - r6
            float r6 = (float) r4     // Catch: java.lang.Exception -> L63
            float r7 = r7 / r6
            double r6 = (double) r7     // Catch: java.lang.Exception -> L63
            goto L46
        L44:
            r6 = 0
        L46:
            double r4 = (double) r0     // Catch: java.lang.Exception -> L63
            double r0 = (double) r2     // Catch: java.lang.Exception -> L63
            double r4 = r4 - r0
            r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r4 = r4 * r0
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L63
            long r2 = r2 - r14
            double r0 = (double) r2     // Catch: java.lang.Exception -> L63
            double r4 = r4 / r0
            r0 = 100
            long r2 = com.bytedance.apm.util.CommonMonitorUtil.getScClkTck(r0)     // Catch: java.lang.Exception -> L63
            double r0 = (double) r2     // Catch: java.lang.Exception -> L63
            double r4 = r4 / r0
            r8.LIZ = r6     // Catch: java.lang.Exception -> L63
            r8.LIZIZ = r4     // Catch: java.lang.Exception -> L63
            return r8
        L63:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r10, r0, r11)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm.perf.PerfCollectUtils.getCpuRate():X.0GyR");
    }

    public static MemoryInfo getMemory(Context context) {
        MemoryInfo memoryInfo = new MemoryInfo();
        try {
            long j = Runtime.getRuntime().totalMemory();
            long jFreeMemory = Runtime.getRuntime().freeMemory();
            memoryInfo.javaTotalMemory = j;
            memoryInfo.javaFreeMemory = jFreeMemory;
            memoryInfo.javaUsedMemory = j - jFreeMemory;
            Debug.MemoryInfo pidMemoryInfo = CommonMonitorUtil.getPidMemoryInfo(Process.myPid(), context);
            if (pidMemoryInfo != null) {
                int i = pidMemoryInfo.dalvikPss;
                int i2 = pidMemoryInfo.nativePss;
                int totalPss = pidMemoryInfo.getTotalPss();
                try {
                    memoryInfo.graphics = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.graphics")) * 1024;
                    memoryInfo.javaHeap = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.java-heap")) * 1024;
                    memoryInfo.nativeHeap = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.native-heap")) * 1024;
                    memoryInfo.code = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.code")) * 1024;
                    memoryInfo.stack = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.stack")) * 1024;
                    memoryInfo.privateOther = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.private-other")) * 1024;
                    memoryInfo.system = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.system")) * 1024;
                    memoryInfo.totalPss = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.total-pss")) * 1024;
                    memoryInfo.totalSwap = Integer.parseInt(pidMemoryInfo.getMemoryStat("summary.total-swap")) * 1024;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.per1.PerfCollectUtils", "gmem2", "java/lang/Exception", ProfileManager.VERSION);
                }
                memoryInfo.pssDalvik = i * 1024;
                memoryInfo.pssNative = i2 * 1024;
                memoryInfo.pssTotal = totalPss * 1024;
                memoryInfo.dalvikPrivateDirty = pidMemoryInfo.dalvikPrivateDirty * 1024;
                memoryInfo.dalvikSharedDirty = pidMemoryInfo.dalvikSharedDirty * 1024;
                memoryInfo.otherPss = pidMemoryInfo.otherPss * 1024;
                memoryInfo.otherPrivateDirty = pidMemoryInfo.otherPrivateDirty * 1024;
                memoryInfo.otherSharedDirty = pidMemoryInfo.otherSharedDirty * 1024;
                memoryInfo.totalSwappablePss = pidMemoryInfo.getTotalSwappablePss() * 1024;
                memoryInfo.totalPrivateDirty = pidMemoryInfo.getTotalPrivateDirty() * 1024;
                memoryInfo.totalSharedClean = pidMemoryInfo.getTotalSharedClean() * 1024;
            }
            memoryInfo.vmSize = CommonMonitorUtil.getVmSize() * 1024;
            return memoryInfo;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.per1.PerfCollectUtils", "gmem2", "java/lang/Exception", ProfileManager.VERSION);
            return memoryInfo;
        }
    }
}
