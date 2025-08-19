package com.bytedance.sysoptimizer.perflock;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes21.dex */
public class TaskScheduler {
    public static volatile boolean sPopulated;

    public static native boolean bind_task_core(String str, int i);

    public static native boolean do_concurrent_optimize(int i, int i2);

    public static native void dump_data();

    public static native int get_thread_tid(String str);

    public static native boolean native_populate(boolean z);

    public static native boolean native_schedule_important_task(int i, int i2, int i3);

    public static native boolean native_schedule_task(String str, int i, int i2);

    public static native boolean set_task_priority(String str, int i);

    public static native void unbind_task_core(String str, boolean z);

    public static boolean isDataPopulated() {
        return sPopulated;
    }

    public static synchronized void dump(Context context) {
        if (sPopulated) {
            dump_data();
        }
    }

    public static synchronized boolean populateDatas(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    if (native_populate(false)) {
                        sPopulated = true;
                    }
                    return sPopulated;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.tas13", "populateDatas", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.tas13", "populateDatas", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static synchronized boolean doConcurrentOptimize(Context context, int i) {
        return doConcurrentOptimize(context, i, -1);
    }

    public static synchronized void unbindTaskCore(String str, boolean z) {
        if (sPopulated) {
            unbind_task_core(str, z);
        }
    }

    public static synchronized boolean bindTaskCore(String str, int i) {
        if (sPopulated) {
            return bind_task_core(str, i);
        }
        return false;
    }

    public static synchronized boolean setTaskPriority(String str, int i) {
        if (sPopulated) {
            return set_task_priority(str, i);
        }
        return false;
    }

    public static synchronized boolean populateDatas(Context context, boolean z) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    if (native_populate(z)) {
                        sPopulated = true;
                    }
                    return sPopulated;
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.tas13", "populateDatas", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                }
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.tas13", "populateDatas", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static int getThreadTid(Context context, String str, boolean z) {
        if (z && !sPopulated) {
            populateDatas(context);
        }
        if (sPopulated) {
            return get_thread_tid(str);
        }
        return -1;
    }

    public static synchronized boolean scheduleTask(String str, int i, int i2) {
        if (sPopulated) {
            return native_schedule_task(str, i, i2);
        }
        return false;
    }

    public static synchronized boolean doConcurrentOptimize(Context context, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    return do_concurrent_optimize(i, i2);
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.tas13", "doConcurrentOptimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.tas13", "doConcurrentOptimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static synchronized boolean scheduleImportantTask(Context context, int i, int i2, int i3) {
        if (i == 1) {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                try {
                    return native_schedule_important_task(i, i2, i3);
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.tas13", "scheduleImportantTask", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.tas13", "scheduleImportantTask", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        } else if (sPopulated) {
            return native_schedule_important_task(i, i2, i3);
        }
        return false;
    }
}
