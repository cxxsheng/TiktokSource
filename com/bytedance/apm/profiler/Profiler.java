package com.bytedance.apm.profiler;

import X.C436950Gy2;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public class Profiler {
    public static volatile boolean enabled;
    public static volatile boolean inited;
    public static final AtomicReference<Boolean> sIsCompatible = new AtomicReference<>(null);
    public static volatile boolean bench = false;

    public static native boolean nAttachThread(int i);

    public static native boolean nCheck();

    public static native void nClear();

    public static native boolean nDetachThread(int i);

    public static native String nDump(long j, long j2);

    public static native String nGetStack(int i);

    public static native boolean nInit();

    public static native void nSetAlog(long j);

    public static native boolean nStart(int i);

    public static native boolean nStop();

    public static Profiler getInstance() {
        return C436950Gy2.LIZ;
    }

    public Profiler() {
    }

    public static boolean isCompactVersion() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public synchronized void clear() {
        if (inited && isCompatible()) {
            nClear();
        }
    }

    public synchronized void stop() {
        if (inited && isCompatible() && enabled && nStop()) {
            enabled = false;
        }
    }

    public synchronized void init() {
        if (!inited && isCompactVersion()) {
            try {
                ShadowHook.init();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("profiler");
                inited = nInit();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.profiler.Profiler", "in", "java/lang/Throwable", ProfileManager.VERSION);
                inited = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public boolean isCompatible() {
        boolean z;
        AtomicReference<Boolean> atomicReference = sIsCompatible;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        if (isCompactVersion() && nCheck()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                return sIsCompatible.get().booleanValue();
            }
        }
        return z;
    }

    public synchronized void benchMark() {
        if (!bench) {
            init();
            start(20);
            attachThread(Process.myPid());
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0Gy1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    while (true) {
                        this.a.getStackTrace(Process.myPid());
                        try {
                            Thread.sleep(300L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.profiler.Profiler$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }, "xp_get_stack"));
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0Gxy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    while (true) {
                        this.a.dumpStack(SystemClock.uptimeMillis() - 1000, SystemClock.uptimeMillis());
                        try {
                            Thread.sleep(300L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.profiler.Profiler$2", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }, "xp_dump"));
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.02TE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    while (true) {
                        Arrays.toString(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace());
                        try {
                            Thread.sleep(300L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.profiler.Profiler$3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }, "xp_fake_loop"));
            bench = true;
        }
    }

    public void attachThread(int i) {
        if (inited && isCompatible()) {
            nAttachThread(i);
        }
    }

    public void detachThread(int i) {
        if (inited && isCompatible()) {
            nDetachThread(i);
        }
    }

    public void setAlog(long j) {
        if (!inited) {
            return;
        }
        nSetAlog(j);
    }

    public synchronized String getStackTrace(int i) {
        if (inited && isCompatible()) {
            return nGetStack(i);
        }
        return "not compact";
    }

    public synchronized void start(int i) {
        if (inited && isCompatible() && !enabled && nStart(i)) {
            enabled = true;
        }
    }

    public String dumpStack(long j, long j2) {
        if (inited && isCompatible()) {
            return nDump(j, j2);
        }
        return "not enabled";
    }
}
