package com.bytedance.sysoptimizer.anr;

import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class AnrMonitor extends TransmitThread {
    public static AnrMonitor sAnrMonitor;
    public CallbackRunnable _d_p;
    public final HandlerChecker mHandlerChecker;
    public boolean mLastStatus;
    public boolean mPaused;
    public long mStartTime;
    public boolean mThreadStart;
    public int mLooperWaitMs = 1000;
    public int mNewAnrTimeOutMs = 8000;
    public final int ANR_TIMEOUT = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public final Object mLock = new Object();

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_bytedance_sysoptimizer_anr_AnrMonitor_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final class HandlerChecker implements Runnable {
        public CallbackRunnable _d_p;
        public volatile boolean mCompleted = true;
        public final Handler mHandler;

        @Override // java.lang.Runnable
        public void run() {
            this.mCompleted = true;
        }

        public Thread getThread() {
            return ThreadMethodProxy.getLooperThread(this.mHandler.getLooper());
        }

        public boolean isOverdueLocked() {
            if (!this.mCompleted) {
                if (SystemClock.uptimeMillis() >= AnrMonitor.this.mStartTime + r0.mLooperWaitMs) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public void scheduleCheckLocked() {
            if (!this.mCompleted) {
                return;
            }
            AnrMonitor.this.mStartTime = SystemClock.uptimeMillis();
            this.mCompleted = false;
            AsyncStackHandler.postAtFrontOfQueue(this.mHandler, this);
        }

        public HandlerChecker(Handler handler) {
            this.mHandler = handler;
        }
    }

    public void pauseThread() {
        synchronized (this.mLock) {
            this.mPaused = true;
        }
    }

    public void resumeThread() {
        synchronized (this.mLock) {
            this.mPaused = false;
            notifyAll();
        }
    }

    public static AnrMonitor getInstance() {
        if (sAnrMonitor == null) {
            synchronized (AnrMonitor.class) {
                if (sAnrMonitor == null) {
                    sAnrMonitor = new AnrMonitor();
                }
            }
        }
        return sAnrMonitor;
    }

    private boolean needNotify() {
        if (SystemClock.uptimeMillis() - this.mStartTime < this.mNewAnrTimeOutMs) {
            return true;
        }
        return false;
    }

    public AnrMonitor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnrMonitor_<init>");
        HandlerChecker handlerChecker = new HandlerChecker(transmitHandler);
        this.mHandlerChecker = handlerChecker;
        handlerChecker.scheduleCheckLocked();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[Catch: all -> 0x0073, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x000c, B:9:0x0023, B:10:0x0028, B:13:0x003e, B:15:0x0047, B:17:0x004d, B:24:0x0071, B:19:0x005a, B:21:0x0060, B:23:0x0066, B:12:0x0030, B:8:0x0011), top: B:29:0x0008, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[Catch: all -> 0x0073, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x000c, B:9:0x0023, B:10:0x0028, B:13:0x003e, B:15:0x0047, B:17:0x004d, B:24:0x0071, B:19:0x005a, B:21:0x0060, B:23:0x0066, B:12:0x0030, B:8:0x0011), top: B:29:0x0008, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_bytedance_sysoptimizer_anr_AnrMonitor_fork_by_async_run() throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r8 = this;
            r0 = -2
            android.os.Process.setThreadPriority(r0)
            r6 = 0
            r7 = 0
            r5 = 0
        L7:
            monitor-enter(r8)
            boolean r0 = r8.mPaused     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L23
            r8.wait()     // Catch: java.lang.InterruptedException -> L10 java.lang.Throwable -> L73
            goto L23
        L10:
            r4 = move-exception
            java.lang.String r3 = "c.b.sys2.anr1.anr4"
            java.lang.String r2 = "com_bytedance_sysoptimizer_anr_AnrMonitor_fork_by_async_run"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L73
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Throwable -> L73
            r0.interrupt()     // Catch: java.lang.Throwable -> L73
        L23:
            com.bytedance.sysoptimizer.anr.AnrMonitor$HandlerChecker r0 = r8.mHandlerChecker     // Catch: java.lang.Throwable -> L73
            r0.scheduleCheckLocked()     // Catch: java.lang.Throwable -> L73
            int r0 = r8.mLooperWaitMs     // Catch: java.lang.InterruptedException -> L2f java.lang.Throwable -> L73
            long r0 = (long) r0     // Catch: java.lang.InterruptedException -> L2f java.lang.Throwable -> L73
            r8.wait(r0)     // Catch: java.lang.InterruptedException -> L2f java.lang.Throwable -> L73
            goto L3e
        L2f:
            r4 = move-exception
            java.lang.String r3 = "c.b.sys2.anr1.anr4"
            java.lang.String r2 = "com_bytedance_sysoptimizer_anr_AnrMonitor_fork_by_async_run"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L73
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L73
        L3e:
            com.bytedance.sysoptimizer.anr.AnrMonitor$HandlerChecker r0 = r8.mHandlerChecker     // Catch: java.lang.Throwable -> L73
            boolean r0 = r0.isOverdueLocked()     // Catch: java.lang.Throwable -> L73
            r1 = 1
            if (r0 == 0) goto L5a
            boolean r0 = r8.needNotify()     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L58
            int r5 = r5 + 1
            com.bytedance.sysoptimizer.anr.AnrManager r0 = com.bytedance.sysoptimizer.anr.AnrManager.getInstance()     // Catch: java.lang.Throwable -> L73
            r0.onAnrChange(r1, r5)     // Catch: java.lang.Throwable -> L73
            r8.mLastStatus = r1     // Catch: java.lang.Throwable -> L73
        L58:
            r7 = 0
            goto L71
        L5a:
            int r7 = r7 + 1
            boolean r0 = r8.mLastStatus     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L71
            boolean r0 = r8.isAnrRestore(r7)     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L71
            com.bytedance.sysoptimizer.anr.AnrManager r0 = com.bytedance.sysoptimizer.anr.AnrManager.getInstance()     // Catch: java.lang.Throwable -> L73
            r0.onAnrChange(r6, r6)     // Catch: java.lang.Throwable -> L73
            r8.mLastStatus = r6     // Catch: java.lang.Throwable -> L73
            r7 = 0
            r5 = 0
        L71:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L73
            goto L7
        L73:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L73
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.anr.AnrMonitor.com_bytedance_sysoptimizer_anr_AnrMonitor_fork_by_async_run():void");
    }

    private boolean isAnrRestore(int i) {
        if (i * this.mLooperWaitMs > 60000) {
            return true;
        }
        return false;
    }

    public void anrOptStart(int i, int i2) {
        synchronized (this) {
            if (!this.mThreadStart) {
                this.mPaused = false;
                this.mThreadStart = true;
                if (this.mNewAnrTimeOutMs > 2000) {
                    this.mNewAnrTimeOutMs = i;
                }
                if (i2 > 0 && i2 < 2000) {
                    this.mLooperWaitMs = i2;
                }
                ThreadMethodProxy.setName(this, "AnrOptThread");
                ThreadMethodProxy.start(this);
            } else {
                resumeThread();
            }
        }
    }
}
