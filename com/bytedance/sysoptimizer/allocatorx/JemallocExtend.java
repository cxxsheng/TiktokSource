package com.bytedance.sysoptimizer.allocatorx;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes49.dex */
public class JemallocExtend {
    public static native boolean art_extend_arena(int i);

    public static native boolean extend_arena();

    public static native boolean extend_arena_specific(String str, int i);

    public static native boolean extend_arena_specific_2(String str, int i);

    public static native boolean extend_multi_arena_to_auto(int i, int i2);

    public static native String get_jemalloc_stats();

    public static native boolean hwui_purge_control(int i);

    public static native boolean other_core_libs_extend_arena(int i);

    public static native boolean player_lib_extend_arena(int i);

    public static native boolean renderthread_extend_arena();

    public static boolean extendArena(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!extend_arena()) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "extendArena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "extendArena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static String getJemallocStats(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return get_jemalloc_stats();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "getJemallocStats", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return null;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "getJemallocStats", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean renderThreadExtendArena(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!renderthread_extend_arena()) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "renderThreadExtendArena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "renderThreadExtendArena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean artThreadExtendArena(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!art_extend_arena(i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "artThreadExtendArena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "artThreadExtendArena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean hwuiPurgeCtl(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!hwui_purge_control(i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "hwuiPurgeCtl", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "hwuiPurgeCtl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean otherCoreLibsExtendArena(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!other_core_libs_extend_arena(i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "otherCoreLibsExtendArena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "otherCoreLibsExtendArena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean playerExtendArena(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!player_lib_extend_arena(i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "playerExtendArena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "playerExtendArena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean extendArenaSpecific(Context context, String str, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!extend_arena_specific(str, i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "extendArenaSpecific", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "extendArenaSpecific", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean extendArenaSpecific2(Context context, String str, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!extend_arena_specific_2(str, i)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "extendArenaSpecific2", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "extendArenaSpecific2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean extendMultiArenaToAuto(Context context, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (!extend_multi_arena_to_auto(i, i2)) {
                    return false;
                }
                return true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.allocatorx.JemallocExtend", "extendMultiArenaToAuto", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.allocatorx.JemallocExtend", "extendMultiArenaToAuto", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
