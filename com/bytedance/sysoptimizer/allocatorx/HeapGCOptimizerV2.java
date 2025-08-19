package com.bytedance.sysoptimizer.allocatorx;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.xiaomi.clientreport.data.Config;

/* loaded from: classes21.dex */
public class HeapGCOptimizerV2 {
    public static boolean sInited = false;
    public static int sMaxAPISupport = 33;

    public static native boolean disable_native_alloc_gc(int i);

    public static native boolean disable_request_trim(int i);

    public static native boolean optimize(long j, long j2, long j3, long j4);

    public static native boolean optimize_gc_step(long j, long j2);

    public static native boolean reuse_partial_tlab();

    public static native boolean sched_heap_task_daemon(int i, int i2);

    public static native boolean set_gc_step_diff_value(long j);

    public static native boolean set_max_heap_usage_add_gcdiff(float f);

    public static native boolean set_next_gc_type(int i);

    public static native boolean set_values(long j, long j2, long j3);

    public static synchronized void setHeapOptMaxAPISupport(int i) {
        sMaxAPISupport = i;
    }

    public static synchronized void reusePartialTLAB(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                reuse_partial_tlab();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "reusePartialTLAB", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "reusePartialTLAB", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void setMaxHeapUsageAddGCDiff(Context context, float f) {
        try {
            if (sInited) {
                set_max_heap_usage_add_gcdiff(f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "setMaxHeapUsageAddGCDiff", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static synchronized void disableNativeAllocGC(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                disable_native_alloc_gc(i);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "disableNativeAllocGC", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "disableNativeAllocGC", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void disableRequestTrim(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                disable_request_trim(i);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "disableRequestTrim", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "disableRequestTrim", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void setGCStepDiff(Context context, int i) {
        if (Build.VERSION.SDK_INT > sMaxAPISupport) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                if (sInited) {
                    set_gc_step_diff_value(i * Config.DEFAULT_MAX_FILE_LENGTH);
                }
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "setGCStepDiff", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "setGCStepDiff", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void setNextGCType(Context context, int i) {
        if (Build.VERSION.SDK_INT > sMaxAPISupport) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                if (sInited) {
                    set_next_gc_type(i);
                }
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "setNextGCType", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "setNextGCType", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean shouldSkipHeapOptimize(int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT > sMaxAPISupport || i > 400 || i2 > 32 || i < 0 || i3 < 0) {
            return true;
        }
        return false;
    }

    public static synchronized void schedHeapTaskDaemon(Context context, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                sched_heap_task_daemon(i, i2);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "schedHeapTaskDaemon", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "schedHeapTaskDaemon", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void optimizeOnGCStep(Context context, int i, int i2) {
        if (Build.VERSION.SDK_INT > sMaxAPISupport) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                try {
                    optimize_gc_step(i * Config.DEFAULT_MAX_FILE_LENGTH, i2 * Config.DEFAULT_MAX_FILE_LENGTH);
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "optimizeOnGCStep", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "optimizeOnGCStep", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }

    public static synchronized void optimize(Context context, int i, int i2, int i3) {
        if (shouldSkipHeapOptimize(i, i2, i3)) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                try {
                    if (sInited) {
                        set_values(i * Config.DEFAULT_MAX_FILE_LENGTH, i2 * Config.DEFAULT_MAX_FILE_LENGTH, i3 * Config.DEFAULT_MAX_FILE_LENGTH);
                        return;
                    }
                    if (optimize(i * Config.DEFAULT_MAX_FILE_LENGTH, i2 * Config.DEFAULT_MAX_FILE_LENGTH, i3 * Config.DEFAULT_MAX_FILE_LENGTH, Runtime.getRuntime().maxMemory())) {
                        sInited = true;
                    }
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "optimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                }
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.HeapGCOptimizerV2", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }
}
