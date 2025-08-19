package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class NativeBitmap {
    public static boolean mEnabled;
    public static boolean mStarted;

    public static native boolean start(int i);

    public static double getJavaHeapUtilizaiton() {
        return (Runtime.getRuntime().totalMemory() * 1.0d) / Runtime.getRuntime().maxMemory();
    }

    public static synchronized boolean enable(Context context) {
        if (Build.VERSION.SDK_INT > 25) {
            return false;
        }
        return realStart(context);
    }

    public static synchronized boolean realStart(Context context) {
        if (mEnabled) {
            return true;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                boolean zStart = start(Build.VERSION.SDK_INT);
                mEnabled = zStart;
                return zStart;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.NativeBitmap", "rea1st", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static synchronized boolean enable(final Context context, final long j, final double d, long j2) {
        if (Build.VERSION.SDK_INT > 25) {
            return false;
        }
        if (Runtime.getRuntime().maxMemory() > j2) {
            return false;
        }
        if (mStarted || mEnabled) {
            return true;
        }
        mStarted = true;
        ThreadMethodProxy.start(new TransmitThread(null, new Runnable() { // from class: com.bytedance.sysoptimizer.NativeBitmap.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                while (true) {
                    try {
                        Thread.sleep(j);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sys2.NativeBitmap$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!NativeBitmap.mEnabled) {
                        if (NativeBitmap.getJavaHeapUtilizaiton() >= d) {
                            NativeBitmap.realStart(context);
                            return;
                        }
                        continue;
                    } else {
                        return;
                    }
                }
            }
        }, "NativeBitmap", 262144L));
        return true;
    }
}
