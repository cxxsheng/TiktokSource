package com.ss.bytertc.engine.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Timer;

/* loaded from: classes21.dex */
public class LogRecover {
    public static LogRecover instance;
    public static boolean isRunning;
    public static Timer timer;

    public static native void nativeSendLogRecoverRequest();

    public synchronized void startTimer() {
        if (isRunning) {
            return;
        }
        timer.schedule(new TransmitTimerTask() { // from class: com.ss.bytertc.engine.utils.LogRecover.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_ss_bytertc_engine_utils_LogRecover$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_ss_bytertc_engine_utils_LogRecover$1_fork_by_async_run() {
                LogRecover.this.runOnUIThread(new Runnable() { // from class: com.ss.bytertc.engine.utils.LogRecover.1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LogRecover.nativeSendLogRecoverRequest();
                    }
                });
            }
        }, 1000L, 600000L);
        isRunning = true;
    }

    public static LogRecover getInstance() {
        if (instance == null) {
            synchronized (LogRecover.class) {
                if (instance == null) {
                    instance = new LogRecover();
                    try {
                        timer = new PthreadTimer("ls/LogRecover");
                        isRunning = false;
                    } catch (OutOfMemoryError e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.LogRecover", "gins1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        throw new IllegalStateException("LogRecover timer create failed as out of memory");
                    }
                }
            }
        }
        return instance;
    }

    public void runOnUIThread(Runnable runnable) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LogRecover_runOnUIThread");
        transmitHandler.post(runnable);
    }
}
