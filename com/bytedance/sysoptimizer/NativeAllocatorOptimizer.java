package com.bytedance.sysoptimizer;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class NativeAllocatorOptimizer {
    public static boolean sIsInvoked;
    public static boolean sIsJemalloc;

    public static native boolean do_jemalloc_decay_opt(int i);

    public static native boolean do_jemalloc_purge();

    public static native boolean do_set_extra_graphic_buffer(int i);

    public static native boolean do_set_gui_extra_graphic_buffer(int i);

    public static native boolean do_shrink_native_thread(int i);

    public static native boolean is_jemalloc_allocator();

    public static native boolean optimize(int i);

    public static int getIsJemallocAllocatorFromKeva() {
        return Keva.getRepo("jemalloc_repo").getInt("is_jemalloc_allocator", 0);
    }

    public static boolean doJemallocPurge() {
        try {
            if (do_jemalloc_purge()) {
                return true;
            }
            return false;
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "doJemallocPurge", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            return false;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "doJemallocPurge", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }

    public static void setIsJemallocAllocatorToKeva(int i) {
        Keva.getRepo("jemalloc_repo").storeInt("is_jemalloc_allocator", i);
    }

    public static boolean isJemallocAllocator(Context context) {
        if (sIsInvoked) {
            return sIsJemalloc;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                if (is_jemalloc_allocator()) {
                    sIsJemalloc = true;
                } else {
                    sIsJemalloc = false;
                }
                sIsInvoked = true;
                return sIsJemalloc;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "isJemallocAllocator", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "isJemallocAllocator", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean doJemallocDecayOpt(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                if (do_jemalloc_decay_opt(i)) {
                    return true;
                }
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "doJemallocDecayOpt", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "doJemallocDecayOpt", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean doSetExtraGraphicBuffer(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (do_set_extra_graphic_buffer(i)) {
                    return true;
                }
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "doSetExtraGraphicBuffer", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "doSetExtraGraphicBuffer", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean doSetGUIExtraGraphicBuffer(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (do_set_gui_extra_graphic_buffer(i)) {
                    return true;
                }
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "doSetGUIExtraGraphicBuffer", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "doSetGUIExtraGraphicBuffer", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean doShrinkNativeThread(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                if (do_shrink_native_thread(i)) {
                    return true;
                }
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "doShrinkNativeThread", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "doShrinkNativeThread", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static synchronized void optimize(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                optimize(i);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeAllocatorOptimizer", "optimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NativeAllocatorOptimizer", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }
}
