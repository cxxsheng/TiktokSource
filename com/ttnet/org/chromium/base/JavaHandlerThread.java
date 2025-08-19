package com.ttnet.org.chromium.base;

import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.Thread;

/* loaded from: classes47.dex */
public class JavaHandlerThread {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final HandlerThread mThread;
    public Throwable mUnhandledException;

    public interface Natives {
        void initializeThread(long j, long j2);

        void onLooperStopped(long j);
    }

    private Throwable getUncaughtExceptionIfAny() {
        return this.mUnhandledException;
    }

    private boolean isAlive() {
        return ThreadMethodProxy.isAlive(this.mThread);
    }

    public Looper getLooper() {
        return this.mThread.getLooper();
    }

    private boolean hasStarted() {
        if (this.mThread.getState() != Thread.State.NEW) {
            return true;
        }
        return false;
    }

    private void joinThread() {
        while (true) {
            try {
                ThreadMethodProxy.join(this.mThread);
                return;
            } catch (InterruptedException unused) {
                if (0 != 0) {
                    return;
                }
            }
        }
    }

    private void listenForUncaughtExceptionsForTesting() {
        this.mThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ttnet.org.chromium.base.JavaHandlerThread.3
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                JavaHandlerThread.this.mUnhandledException = th;
            }
        });
    }

    public void maybeStart() {
        if (hasStarted()) {
            return;
        }
        ThreadMethodProxy.start(this.mThread);
    }

    private void quitThreadSafely(final long j) {
        TransmitHandler transmitHandler = new TransmitHandler(this.mThread.getLooper());
        QmiHandler.setName2(transmitHandler, "JavaHandlerThread_quitThreadSafely");
        transmitHandler.post(new Runnable() { // from class: com.ttnet.org.chromium.base.JavaHandlerThread.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaHandlerThread.this.mThread.quit();
                JavaHandlerThreadJni.get().onLooperStopped(j);
            }
        });
        ThreadMethodProxy.quitSafely(this.mThread.getLooper());
    }

    public static JavaHandlerThread create(String str, int i) {
        return new JavaHandlerThread(str, i);
    }

    public JavaHandlerThread(String str, int i) {
        this.mThread = new PthreadHandlerThreadV2(str, i);
    }

    private void startAndInitialize(final long j, final long j2) {
        maybeStart();
        TransmitHandler transmitHandler = new TransmitHandler(this.mThread.getLooper());
        QmiHandler.setName2(transmitHandler, "JavaHandlerThread_startAndInitialize");
        transmitHandler.post(new Runnable() { // from class: com.ttnet.org.chromium.base.JavaHandlerThread.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaHandlerThreadJni.get().initializeThread(j, j2);
            }
        });
    }
}
