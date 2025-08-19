package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;

/* loaded from: classes47.dex */
public class GetHeldByThreadOpt {
    public static String TAG = "GetHeldByThreadOpt";
    public static boolean sShadowHookInited;
    public static Thread threadA = new TransmitThread();
    public static Thread threadB = new TransmitThread();
    public static Thread threadC = new TransmitThread();

    public static class ThreadData {
        public boolean countException;
        public boolean deadLock;
        public Thread thread;
        public int threadid;
        public int tid;
    }

    public static native int getHeldByThreadId(Thread thread, int i);

    public static native int nativePeer2ThreadTid(Thread thread, int i);

    public static native int nativePeer2Threadid(Thread thread, int i);

    public static void debug() throws InterruptedException {
        debugWaitLockForThread();
        debugWaitLockFor2Thread();
        debugWaitLockForDeadLock();
        debugWaitLockForDeadLock2();
    }

    public static void debugWaitLockFor2Thread() throws InterruptedException {
        final Object obj = new Object();
        final Object obj2 = new Object();
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.3
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:16:0x00af A[Catch: all -> 0x00b1, DONT_GENERATE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0012, B:9:0x0020, B:13:0x0052, B:16:0x00af, B:15:0x00a1), top: B:21:0x0005, inners: #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r9 = this;
                    java.lang.Object r5 = r1
                    monitor-enter(r5)
                    r0 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadC     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r1 = r0.getState()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r0 = java.lang.Thread.State.BLOCKED     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r1 != r0) goto Laf
                    long r7 = android.os.Debug.threadCpuTimeNanos()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadC     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.sysoptimizer.GetHeldByThreadOpt$ThreadData r6 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.getThreadDataForLockMonitor(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = r6.thread     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r0 == 0) goto Laf
                    java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = "debugWaitLockFor2Thread result block Thread: "
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadC     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = r0.getName()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", threadid:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadC     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r0 = r0.getId()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", wait lock:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadC     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r1 = r0.getState()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r0 = java.lang.Thread.State.BLOCKED     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r1 != r0) goto L51
                    r0 = 1
                    goto L52
                L51:
                    r0 = 0
                L52:
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", held by:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r0 = r6.threadid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", heldByThread:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = r6.thread     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = r0.getName()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", held bytid:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r0 = r6.tid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", deadLock:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    boolean r0 = r6.deadLock     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", useCpuTime:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r2 = android.os.Debug.threadCpuTimeNanos()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r2 = r2 - r7
                    r0 = 1000000(0xf4240, double:4.940656E-318)
                    long r2 = r2 / r0
                    r4.append(r2)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.memoryx.StringBuilderCache.release(r4)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r1 = r6.tid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r0 = -20
                    android.os.Process.setThreadPriority(r1, r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.sysoptimizer.AnrThreadPriorityOpt.getAllThreadPriorty()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    goto Laf
                La0:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.sys2.GetHeldByThreadOpt$3"
                    java.lang.String r2 = "ru"
                    java.lang.String r1 = "java/lang/InterruptedException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb1
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> Lb1
                Laf:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                    return
                Lb1:
                    r0 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.GetHeldByThreadOpt.AnonymousClass3.run():void");
            }
        });
        threadA = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockFor2Thread", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitThread transmitThread2 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (obj2) {
                    synchronized (obj) {
                    }
                }
            }
        });
        threadB = transmitThread2;
        ThreadMethodProxy.start(transmitThread2);
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockFor2Thread", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        TransmitThread transmitThread3 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (obj2) {
                    synchronized (obj) {
                    }
                }
            }
        });
        threadC = transmitThread3;
        ThreadMethodProxy.start(transmitThread3);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockFor2Thread", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    public static void debugWaitLockForDeadLock() throws InterruptedException {
        final Object obj = new Object();
        final Object obj2 = new Object();
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (obj) {
                    try {
                        Thread.sleep(1000L);
                        synchronized (obj2) {
                        }
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt$6", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        threadA = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockForDeadLock", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitThread transmitThread2 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (obj2) {
                        Thread.sleep(1000L);
                        synchronized (obj) {
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt$7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        });
        threadB = transmitThread2;
        ThreadMethodProxy.start(transmitThread2);
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockForDeadLock", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (threadA.getState() == Thread.State.BLOCKED) {
            Debug.threadCpuTimeNanos();
            ThreadData threadDataForLockMonitor = getThreadDataForLockMonitor(threadA);
            if (threadDataForLockMonitor.thread != null && !threadDataForLockMonitor.countException) {
                threadA.getName();
                threadA.getId();
                threadA.getState();
                threadDataForLockMonitor.thread.getName();
                Debug.threadCpuTimeNanos();
            }
        }
    }

    public static void debugWaitLockForThread() throws InterruptedException {
        final Object obj = new Object();
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:16:0x00af A[Catch: all -> 0x00b1, DONT_GENERATE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0012, B:9:0x0020, B:13:0x0052, B:16:0x00af, B:15:0x00a1), top: B:21:0x0005, inners: #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r9 = this;
                    java.lang.Object r5 = r1
                    monitor-enter(r5)
                    r0 = 500(0x1f4, double:2.47E-321)
                    java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadB     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r1 = r0.getState()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r0 = java.lang.Thread.State.BLOCKED     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r1 != r0) goto Laf
                    long r7 = android.os.Debug.threadCpuTimeNanos()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadB     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.sysoptimizer.GetHeldByThreadOpt$ThreadData r6 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.getThreadDataForLockMonitor(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = r6.thread     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r0 == 0) goto Laf
                    java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = "debugWaitLockForThread result block Thread: "
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadB     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = r0.getName()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", threadid:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadB     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r0 = r0.getId()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", wait lock:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = com.bytedance.sysoptimizer.GetHeldByThreadOpt.threadB     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r1 = r0.getState()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread$State r0 = java.lang.Thread.State.BLOCKED     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    if (r1 != r0) goto L51
                    r0 = 1
                    goto L52
                L51:
                    r0 = 0
                L52:
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", held by:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r0 = r6.threadid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", heldByThread:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.Thread r0 = r6.thread     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = r0.getName()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", held bytid:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r0 = r6.tid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", deadLock:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    boolean r0 = r6.deadLock     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    java.lang.String r0 = ", useCpuTime:"
                    r4.append(r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r2 = android.os.Debug.threadCpuTimeNanos()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    long r2 = r2 - r7
                    r0 = 1000000(0xf4240, double:4.940656E-318)
                    long r2 = r2 / r0
                    r4.append(r2)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.memoryx.StringBuilderCache.release(r4)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    int r1 = r6.tid     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    r0 = -20
                    android.os.Process.setThreadPriority(r1, r0)     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    com.bytedance.sysoptimizer.AnrThreadPriorityOpt.getAllThreadPriorty()     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> Lb1
                    goto Laf
                La0:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.sys2.GetHeldByThreadOpt$1"
                    java.lang.String r2 = "ru"
                    java.lang.String r1 = "java/lang/InterruptedException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb1
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> Lb1
                Laf:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                    return
                Lb1:
                    r0 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.GetHeldByThreadOpt.AnonymousClass1.run():void");
            }
        });
        threadA = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt", "dewaloc2foth", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitThread transmitThread2 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (obj) {
                }
            }
        });
        threadB = transmitThread2;
        ThreadMethodProxy.start(transmitThread2);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt", "dewaloc2foth", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void debugWaitLockForDeadLock2() throws InterruptedException {
        final Object obj = new Object();
        final Object obj2 = new Object();
        final Object obj3 = new Object();
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                try {
                    Thread.sleep(1000L);
                    synchronized (obj) {
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt$8", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        threadA = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockForDeadLock2", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TransmitThread transmitThread2 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (obj) {
                        synchronized (obj3) {
                            Thread.sleep(1000L);
                            synchronized (obj2) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        });
        threadB = transmitThread2;
        ThreadMethodProxy.start(transmitThread2);
        TransmitThread transmitThread3 = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.GetHeldByThreadOpt.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (obj2) {
                        Thread.sleep(1000L);
                        synchronized (obj3) {
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt$10", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        });
        threadC = transmitThread3;
        ThreadMethodProxy.start(transmitThread3);
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sys2.GetHeldByThreadOpt", "debugWaitLockForDeadLock2", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (threadA.getState() == Thread.State.BLOCKED) {
            Debug.threadCpuTimeNanos();
            ThreadData threadDataForLockMonitor = getThreadDataForLockMonitor(threadA);
            if (threadDataForLockMonitor.thread != null && !threadDataForLockMonitor.countException) {
                threadA.getName();
                threadA.getId();
                threadA.getState();
                threadDataForLockMonitor.thread.getName();
                Debug.threadCpuTimeNanos();
            }
        }
    }

    public static ThreadData getThreadDataForLockMonitor(Thread thread) {
        return getThreadDataForLockMonitor(thread, thread, 0);
    }

    public static boolean Init(Context context) {
        if (sShadowHookInited) {
            return true;
        }
        try {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                ShadowHook.init(c1278600jGh.LIZ());
                sShadowHookInited = true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.GetHeldByThreadOpt", "Init", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static Thread getHeldByThread(int i) {
        ThreadGroup threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        int iActiveCount = Thread.activeCount();
        Thread[] threadArr = new Thread[iActiveCount];
        threadGroup.enumerate(threadArr);
        Thread thread = null;
        for (int i2 = 0; i2 < iActiveCount; i2++) {
            Thread thread2 = threadArr[i2];
            if (nativePeer2Threadid(thread2, Build.VERSION.SDK_INT) == i) {
                thread = thread2;
            }
        }
        return thread;
    }

    public static ThreadData getThreadDataForLockMonitor(Thread thread, Thread thread2, int i) {
        int i2;
        int heldByThreadId;
        Thread heldByThread;
        ThreadData threadData = new ThreadData();
        if (i > 15) {
            threadData.deadLock = true;
            threadData.countException = true;
            return threadData;
        }
        if (thread2.getState() == Thread.State.BLOCKED && (heldByThread = getHeldByThread((heldByThreadId = getHeldByThreadId(thread2, (i2 = Build.VERSION.SDK_INT))))) != null) {
            int iNativePeer2ThreadTid = nativePeer2ThreadTid(heldByThread, i2);
            threadData.thread = heldByThread;
            threadData.tid = iNativePeer2ThreadTid;
            threadData.threadid = heldByThreadId;
            if (thread2 == heldByThread) {
                return threadData;
            }
            if (thread != heldByThread) {
                ThreadData threadDataForLockMonitor = getThreadDataForLockMonitor(thread, heldByThread, i + 1);
                if (!threadDataForLockMonitor.countException && threadDataForLockMonitor.thread == null) {
                    return threadData;
                }
                return threadDataForLockMonitor;
            }
            threadData.deadLock = true;
            threadData.thread = thread2;
            threadData.tid = nativePeer2ThreadTid(thread2, i2);
            threadData.threadid = getHeldByThreadId(thread2, i2);
        }
        return threadData;
    }
}
