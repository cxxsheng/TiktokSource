package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class TextureViewOptimizer {
    public static String TAG = "TextureViewOptimizer";
    public static Handler mMainLooperHandler;
    public static boolean mOptimized;

    public static native boolean optimize(int i, boolean z);

    public static native void pushLayerNative(long j, long j2);

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TextureViewOptimizer_<clinit>_mMainLooperHandler");
        mMainLooperHandler = transmitHandler;
    }

    public static boolean optimize(Context context) {
        return optimize(context, true);
    }

    public static boolean loadOptimizerOnNeed(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 33) {
            return SysOptimizer.loadOptimizerLibrary(context);
        }
        return false;
    }

    public static synchronized boolean optimize(Context context, boolean z) {
        if (mOptimized) {
            return true;
        }
        if (loadOptimizerOnNeed(context)) {
            try {
                boolean zOptimize = optimize(Build.VERSION.SDK_INT, z);
                mOptimized = zOptimize;
                return zOptimize;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.TextureViewOptimizer", "optimize", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean postOnUiThread(final long j, final long j2) {
        final Object obj = new Object();
        synchronized (obj) {
            mMainLooperHandler.post(new Runnable() { // from class: com.bytedance.sysoptimizer.TextureViewOptimizer.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TextureViewOptimizer.pushLayerNative(j, j2);
                    synchronized (obj) {
                        obj.notify();
                    }
                }
            });
            try {
                obj.wait();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.TextureViewOptimizer", "postOnUiThread", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return true;
    }
}
