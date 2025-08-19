package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.InputAnrOpt;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes47.dex */
public class InputAnrOpt {
    public static int sAnrLevel = 2;
    public static boolean sAnrOptInited;
    public static boolean sShadowHookInited;
    public static final Object sMutex = new Object();
    public static volatile boolean isRunning = false;
    public static ScheduledExecutorService sExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
    public static LaunchActivityLifecycleCallback LaunchActivityLifecycleCallback = new LaunchActivityLifecycleCallback();
    public static ScheduledFuture<?> sFuture = null;
    public static AnrListener mAnrListener = new AnonymousClass1();

    public static native boolean init(int i, int i2, boolean z, boolean z2);

    public static native void setStuckFlag(boolean z);

    public static native boolean startOpt();

    public static native boolean stopOpt();

    /* renamed from: com.bytedance.sysoptimizer.InputAnrOpt$1, reason: invalid class name */
    public static class AnonymousClass1 implements AnrListener {
        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
            if (z && i >= InputAnrOpt.sAnrLevel) {
                ScheduledFuture<?> scheduledFuture = InputAnrOpt.sFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                InputAnrOpt.setStuckFlag(true);
                InputAnrOpt.sFuture = InputAnrOpt.sExecutor.schedule(new Runnable() { // from class: X.1Fmz
                    @Override // java.lang.Runnable
                    public final void run() {
                        InputAnrOpt.setStuckFlag(false);
                    }
                }, 15L, TimeUnit.SECONDS);
            }
        }
    }

    public static boolean isTargetOSVersion() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 33) {
            return true;
        }
        return false;
    }

    public static void startAnrOpt() {
        sExecutor.submit(new Runnable() { // from class: X.1Fmy
            @Override // java.lang.Runnable
            public final void run() {
                InputAnrOpt.lambda$startAnrOpt$0();
            }
        });
    }

    public static /* synthetic */ void lambda$startAnrOpt$0() {
        synchronized (sMutex) {
            if (!isRunning) {
                isRunning = true;
                AnrManager.getInstance().registerListener(mAnrListener);
                startOpt();
            }
        }
    }

    public static class LaunchActivityLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            InputAnrOpt.startAnrOpt();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            synchronized (InputAnrOpt.sMutex) {
                InputAnrOpt.stopOpt();
                AnrManager.getInstance().unRegisterListener(InputAnrOpt.mAnrListener);
                InputAnrOpt.isRunning = false;
            }
        }
    }

    public static boolean inputAnrOptStart(Context context, int i, boolean z, boolean z2) {
        if (i >= 2000) {
            sAnrLevel = i / 1000;
        }
        return inputAnrInit(context, i, z, z2);
    }

    public static boolean inputAnrInit(Context context, int i, boolean z, boolean z2) {
        synchronized (sMutex) {
            if (sShadowHookInited) {
                return sAnrOptInited;
            }
            if (!isTargetOSVersion()) {
                return sAnrOptInited;
            }
            try {
                if (SysOptimizer.loadOptimizerLibrary(context)) {
                    C1278600jGh c1278600jGh = new C1278600jGh();
                    c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                    c1278600jGh.LIZIZ = true;
                    ShadowHook.init(c1278600jGh.LIZ());
                    sShadowHookInited = true;
                }
                sAnrOptInited = init(Build.VERSION.SDK_INT, i, z, z2);
                ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(LaunchActivityLifecycleCallback);
                startAnrOpt();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.inp4", "inpanrin", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                sAnrOptInited = false;
            }
            return sAnrOptInited;
        }
    }
}
