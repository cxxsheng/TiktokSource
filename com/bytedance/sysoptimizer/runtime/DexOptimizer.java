package com.bytedance.sysoptimizer.runtime;

import X.C1278600jGh;
import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes21.dex */
public class DexOptimizer {
    public static native boolean disable_dex_preload(int i);

    public static native boolean optimize_dexfile_preload();

    public static boolean optimizeDexFilePreload(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                optimize_dexfile_preload();
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.ru.DexOptimizer", "optimizeDexFilePreload", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.ru.DexOptimizer", "optimizeDexFilePreload", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean disableDexPreload(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                disable_dex_preload(i);
                return false;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.ru.DexOptimizer", "disableDexPreload", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.ru.DexOptimizer", "disableDexPreload", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
