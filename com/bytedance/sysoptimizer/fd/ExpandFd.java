package com.bytedance.sysoptimizer.fd;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.SysOptimizer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ExpandFd {
    public static final AtomicBoolean mInitFlag = new AtomicBoolean(false);

    public static native long expandKernelFdLimitNative();

    public static native boolean expandLibcFdLimitNative(long j);

    public static native boolean is64BitNative();

    public static synchronized boolean apply(Context context) {
        if (mInitFlag.get()) {
            return true;
        }
        if (Build.VERSION.SDK_INT > 28) {
            return false;
        }
        try {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                if (ShadowHook.init(c1278600jGh.LIZ()) == 0) {
                    try {
                        if (!is64BitNative()) {
                            return false;
                        }
                        long jExpandKernelFdLimitNative = expandKernelFdLimitNative();
                        mInitFlag.set(true);
                        if (jExpandKernelFdLimitNative == 0) {
                            return false;
                        }
                        return expandLibcFdLimitNative(jExpandKernelFdLimitNative);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.fd.ExpandFd", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sys2.fd.ExpandFd", "app1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
