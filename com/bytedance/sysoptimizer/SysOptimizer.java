package com.bytedance.sysoptimizer;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class SysOptimizer {
    public static volatile boolean mOptimzerLibLoaded;
    public static ArrayList<UnsatisfiedLinkError> mLoadError = new ArrayList<>();
    public static boolean mHookRefreshed = false;

    public static native void refreshHook();

    public static native void reservedForJniOffset();

    public static ArrayList<UnsatisfiedLinkError> getLoadLibraryError() {
        return mLoadError;
    }

    public static synchronized void hookOptimizerEnable() {
        if (mOptimzerLibLoaded && !mHookRefreshed) {
            try {
                refreshHook();
                mHookRefreshed = true;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.SysOptimizer", "hookOptimizerEnable", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean activeMethod(Method method) {
        if ((method.getModifiers() & 8) != 0) {
            if (method.getParameterCount() == 0) {
                try {
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{0});
                    return true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.SysOptimizer", "activeMethod", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                    return true;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sys2.SysOptimizer", "activeMethod", "java/lang/Throwable", ProfileManager.VERSION);
                    return true;
                }
            }
        }
        return true;
    }

    public static boolean loadOptimizerLibrary(Context context) {
        if (mOptimzerLibLoaded) {
            return true;
        }
        synchronized (SysOptimizer.class) {
            if (mOptimzerLibLoaded) {
                return true;
            }
            try {
                if (context == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("sysoptimizer");
                } else {
                    Librarian.LJ(context, "sysoptimizer");
                }
                reservedForJniOffset();
                mOptimzerLibLoaded = true;
                return true;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.SysOptimizer", "loadOptimizerLibrary", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                mLoadError.add(e);
                return false;
            } catch (OverlappingFileLockException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.SysOptimizer", "loadOptimizerLibrary", "java/nio/channels/OverlappingFileLockException", ProfileManager.VERSION);
                return false;
            }
        }
    }
}
