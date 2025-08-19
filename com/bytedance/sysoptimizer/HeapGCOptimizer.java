package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.clientreport.data.Config;
import java.io.IOException;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes14.dex */
public class HeapGCOptimizer {
    public static long currentRegionSpaces = 0;
    public static boolean sGlobalSwitchOff = false;
    public static boolean sInited = false;
    public static int sMaxAPISupport = 33;
    public static boolean sShrinkInited;
    public static Timer sVssCheckTimer;
    public static final Pattern numPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^0-9]");
    public static VssConfig sVssConfig = new VssConfig();

    public static class VssConfig {
        public int firstDelay = 30;
        public int periodOfCheck = 30;
        public float periodOfShrink = 0.65f;
        public float periodOfLessMemoryUsage = 0.45f;
        public int shrinkStep = 125;
        public int lowerLimit = 384;
    }

    public static native long getCurrentRegionSpaceSize();

    public static native boolean heap_expand(int i, boolean z);

    public static native boolean init(int i);

    public static native boolean init_4shrink_region_space(int i);

    public static native boolean init_shrink_region_space_step_size(long j);

    public static native boolean optimize(int i, float f, float f2, float f3);

    public static native boolean shrink_regionspace_vss(long j);

    public static class VssCheckAndShrinkTask extends TransmitTimerTask {
        public CallbackRunnable _d_p;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay(this);
                com_bytedance_sysoptimizer_HeapGCOptimizer$VssCheckAndShrinkTask_fork_by_async_run();
            } finally {
                StackCarrier.restore(this);
            }
        }

        public VssCheckAndShrinkTask() {
        }

        public void com_bytedance_sysoptimizer_HeapGCOptimizer$VssCheckAndShrinkTask_fork_by_async_run() throws IOException {
            long j = HeapGCOptimizer.currentRegionSpaces;
            VssConfig vssConfig = HeapGCOptimizer.sVssConfig;
            if (j - vssConfig.shrinkStep < vssConfig.lowerLimit) {
                HeapGCOptimizer.stopVssCheckTimer();
                return;
            }
            long vssSize = HeapGCOptimizer.readVssSize();
            if (vssSize < 0) {
                HeapGCOptimizer.stopVssCheckTimer();
                return;
            }
            float f = vssSize / 4.2949673E9f;
            if (f < 1.0d) {
                if (f > HeapGCOptimizer.sVssConfig.periodOfShrink) {
                    if (!HeapGCOptimizer.shrink_regionspace_vss(r1.shrinkStep * Config.DEFAULT_MAX_FILE_LENGTH)) {
                        HeapGCOptimizer.stopVssCheckTimer();
                        return;
                    } else {
                        HeapGCOptimizer.currentRegionSpaces -= HeapGCOptimizer.sVssConfig.shrinkStep;
                        HeapGCOptimizer.startVssCheckTimer(-1, HeapGCOptimizer.sVssConfig.periodOfCheck / 2);
                        return;
                    }
                }
                VssConfig vssConfig2 = HeapGCOptimizer.sVssConfig;
                if (f < vssConfig2.periodOfLessMemoryUsage) {
                    HeapGCOptimizer.startVssCheckTimer(-1, vssConfig2.periodOfCheck * 2);
                }
            }
        }
    }

    public static boolean shouldSkipHeapOptimize() {
        if (Build.VERSION.SDK_INT <= sMaxAPISupport && !sGlobalSwitchOff) {
            return false;
        }
        return true;
    }

    public static void stopVssCheckTimer() {
        Timer timer = sVssCheckTimer;
        if (timer != null) {
            timer.cancel();
            sVssCheckTimer = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0045, code lost:
    
        r2 = java.lang.Integer.parseInt(com.bytedance.sysoptimizer.HeapGCOptimizer.numPattern.matcher(r1).replaceAll("").trim()) * 1024;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long readVssSize() throws java.io.IOException {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "readVssSize"
            java.lang.String r4 = "c.b.sys2.HeapGCOptimizer"
            r2 = -1
            r10 = 0
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L69
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L69
            r1.append(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "/status"
            r1.append(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L69
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L69
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L66
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L66
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L66
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L66
        L33:
            java.lang.String r0 = r8.readLine()     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.toLowerCase()     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "vmsize"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L33
            java.util.regex.Pattern r0 = com.bytedance.sysoptimizer.HeapGCOptimizer.numPattern     // Catch: java.lang.Throwable -> L64
            java.util.regex.Matcher r1 = r0.matcher(r1)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = ""
            java.lang.String r0 = r1.replaceAll(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L64
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L64
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L64
            r0 = 1024(0x400, double:5.06E-321)
            long r2 = r2 * r0
        L5d:
            r9.close()     // Catch: java.io.IOException -> L7c
            r8.close()     // Catch: java.io.IOException -> L7c
            return r2
        L64:
            r1 = move-exception
            goto L6c
        L66:
            r1 = move-exception
            r8 = r10
            goto L6c
        L69:
            r1 = move-exception
            r8 = r10
            r9 = r8
        L6c:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L84
            if (r9 == 0) goto L76
            r9.close()     // Catch: java.io.IOException -> L7c
        L76:
            if (r8 == 0) goto L83
            r8.close()     // Catch: java.io.IOException -> L7c
            return r2
        L7c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L83:
            return r2
        L84:
            r1 = move-exception
            if (r9 == 0) goto L8a
            r9.close()     // Catch: java.io.IOException -> L90
        L8a:
            if (r8 == 0) goto L97
            r8.close()     // Catch: java.io.IOException -> L90
            throw r1
        L90:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.HeapGCOptimizer.readVssSize():long");
    }

    public static synchronized void heapOptimizeSwitchOff(boolean z) {
        sGlobalSwitchOff = z;
    }

    public static synchronized void setHeapOptMaxAPISupport(int i) {
        sMaxAPISupport = i;
    }

    public static void startVssCheckTimer(int i, int i2) {
        if (sVssCheckTimer != null) {
            stopVssCheckTimer();
        }
        if (i2 <= 0) {
            return;
        }
        PthreadTimer pthreadTimer = new PthreadTimer("HeapGCOptimizer");
        sVssCheckTimer = pthreadTimer;
        if (i > 0 && i > i2) {
            pthreadTimer.schedule(new VssCheckAndShrinkTask(), i * 1000, i2 * 1000);
            return;
        }
        long j = i2 * 1000;
        pthreadTimer.schedule(new VssCheckAndShrinkTask(), j, j);
    }

    public static synchronized void initOptimizeRegionSpaceVSS(Context context, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26 && !sGlobalSwitchOff) {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                try {
                    if (!sShrinkInited && init_4shrink_region_space(i2)) {
                        sShrinkInited = true;
                    }
                    if (sShrinkInited) {
                        init_shrink_region_space_step_size(i);
                    }
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.HeapGCOptimizer", "initOptimizeRegionSpaceVSS", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.HeapGCOptimizer", "initOptimizeRegionSpaceVSS", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        }
    }

    public static synchronized void optimizeRegionSpaceVSS(Context context, VssConfig vssConfig) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && !sGlobalSwitchOff) {
            if (Process.is64Bit()) {
                return;
            }
            sVssConfig = vssConfig;
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                try {
                    if (!sShrinkInited && init_4shrink_region_space(i)) {
                        sShrinkInited = true;
                    }
                    if (sShrinkInited) {
                        if (sVssConfig.periodOfCheck == -1) {
                            shrink_regionspace_vss(r4.shrinkStep * Config.DEFAULT_MAX_FILE_LENGTH);
                        } else {
                            currentRegionSpaces = getCurrentRegionSpaceSize() / Config.DEFAULT_MAX_FILE_LENGTH;
                            startVssCheckTimer(vssConfig.firstDelay, sVssConfig.periodOfCheck);
                        }
                    }
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.HeapGCOptimizer", "optimizeRegionSpaceVSS", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.HeapGCOptimizer", "optimizeRegionSpaceVSS", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        }
    }

    public static synchronized void heapExpand(Context context, int i, boolean z) {
        if (shouldSkipHeapOptimize()) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (!sInited && init(i2)) {
                        sInited = true;
                    }
                    if (sInited) {
                        heap_expand(i, z);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.HeapGCOptimizer", "heapExpand", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.HeapGCOptimizer", "heapExpand", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void optimize(Context context, float f, float f2, float f3) {
        if (shouldSkipHeapOptimize()) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    int i = Build.VERSION.SDK_INT;
                    if (!sInited && init(i)) {
                        sInited = true;
                    }
                    if (sInited) {
                        optimize(i, f, f2, f3);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.HeapGCOptimizer", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.HeapGCOptimizer", "optimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }
}
