package com.ss.avframework.utils;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.utils.ThreadUtils;

/* loaded from: classes8.dex */
public class ScopeMonitor {
    public static ScopeMonitor instance;
    public final HandlerThread mHandlerThread;
    public final Handler mLogHandler;
    public final ThreadUtils.ThreadChecker mThreadChecker;

    public static native void nativeCalcElapse(int i, long j, long j2);

    public static native void nativeCalcElapseCrossPeriod(int i, long j, long j2);

    public static void releaseScopeMonitor() {
        ScopeMonitor scopeMonitor = instance;
        if (scopeMonitor != null) {
            scopeMonitor.release();
        }
    }

    private void release() {
        try {
            this.mHandlerThread.quitSafely();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ut.ScopeMonitor", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            this.mHandlerThread.quit();
        }
    }

    public ScopeMonitor() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LSScopeMonitor");
        this.mHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ScopeMonitor_<init>_mLogHandler");
        this.mLogHandler = transmitHandler;
        this.mThreadChecker = null;
    }

    private void CalcElapseCrossPeriodInstance(final int i, final long j, final long j2) {
        this.mLogHandler.post(new Runnable() { // from class: com.ss.avframework.utils.ScopeMonitor.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ScopeMonitor.nativeCalcElapseCrossPeriod(i, j, j2);
            }
        });
    }

    private void CalcElapseInstance(final int i, final long j, final long j2) {
        this.mLogHandler.post(new Runnable() { // from class: com.ss.avframework.utils.ScopeMonitor.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ScopeMonitor.nativeCalcElapse(i, j, j2);
            }
        });
    }

    public static void CalcElapse(int i, long j, long j2) {
        if (instance == null) {
            instance = new ScopeMonitor();
        }
        instance.CalcElapseInstance(i, j, j2);
    }

    public static void CalcElapseCrossPeriod(int i, long j, long j2) {
        if (instance == null) {
            instance = new ScopeMonitor();
        }
        instance.CalcElapseCrossPeriodInstance(i, j, j2);
    }
}
