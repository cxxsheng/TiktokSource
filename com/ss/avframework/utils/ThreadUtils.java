package com.ss.avframework.utils;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes46.dex */
public class ThreadUtils {

    /* renamed from: com.ss.avframework.utils.ThreadUtils$1CaughtException, reason: invalid class name */
    public class C1CaughtException {
        public Exception e;
    }

    /* renamed from: com.ss.avframework.utils.ThreadUtils$1Result, reason: invalid class name */
    public class C1Result {
        public V value;
    }

    /* renamed from: com.ss.avframework.utils.ThreadUtils$2CaughtException, reason: invalid class name */
    public class C2CaughtException {
        public Exception e;
    }

    /* renamed from: com.ss.avframework.utils.ThreadUtils$2Result, reason: invalid class name */
    public class C2Result {
        public V value;
    }

    public interface BlockingOperation {
        void run();
    }

    /* loaded from: classes8.dex */
    public static class ThreadChecker {
        public Thread thread = ThreadMethodProxy.currentThread();

        public void detachThread() {
            this.thread = null;
        }

        public Thread getThread() {
            return this.thread;
        }

        public void checkIsOnValidThread() {
            if (this.thread == null) {
                this.thread = ThreadMethodProxy.currentThread();
            }
            if (ThreadMethodProxy.currentThread() == this.thread) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Wrong thread ");
            sb.append(this.thread.getName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public static void checkIsOnMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
        } else {
            throw new IllegalStateException("Not on main thread!");
        }
    }

    public static void awaitUninterruptibly(final CountDownLatch countDownLatch) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.ss.avframework.utils.ThreadUtils.2
            @Override // com.ss.avframework.utils.ThreadUtils.BlockingOperation
            public void run() throws InterruptedException {
                countDownLatch.await();
            }
        });
    }

    public static void joinUninterruptibly(final Thread thread) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.ss.avframework.utils.ThreadUtils.1
            @Override // com.ss.avframework.utils.ThreadUtils.BlockingOperation
            public void run() throws InterruptedException {
                ThreadMethodProxy.join(thread);
            }
        });
    }

    public static void executeUninterruptibly(BlockingOperation blockingOperation) {
        boolean z = false;
        while (true) {
            try {
                blockingOperation.run();
                break;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils", "executeUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                z = true;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
    }

    public static StackTraceElement[] concatStackTraces(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length + stackTraceElementArr2.length];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr3, 0, stackTraceElementArr.length);
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, stackTraceElementArr.length, stackTraceElementArr2.length);
        return stackTraceElementArr3;
    }

    public static void invokeAtFrontUninterruptibly(Handler handler, final Runnable runnable) {
        invokeAtFrontUninterruptibly(handler, new Callable<Void>() { // from class: com.ss.avframework.utils.ThreadUtils.4
            @Override // java.util.concurrent.Callable
            public Void call() {
                runnable.run();
                return null;
            }
        });
    }

    public static boolean awaitUninterruptibly(CountDownLatch countDownLatch, long j) throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zAwait = false;
        long jElapsedRealtime2 = j;
        boolean z = false;
        while (true) {
            try {
                zAwait = countDownLatch.await(jElapsedRealtime2, TimeUnit.MILLISECONDS);
                if (z) {
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils", "awaitUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                jElapsedRealtime2 = j - (SystemClock.elapsedRealtime() - jElapsedRealtime);
                if (jElapsedRealtime2 <= 0) {
                    break;
                }
                z = true;
            }
        }
        ThreadMethodProxy.currentThread().interrupt();
        return zAwait;
    }

    public static boolean joinUninterruptibly(Thread thread, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long jElapsedRealtime2 = j;
        while (jElapsedRealtime2 > 0) {
            try {
                ThreadMethodProxy.join(thread, jElapsedRealtime2);
                break;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils", "joinUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                jElapsedRealtime2 = j - (SystemClock.elapsedRealtime() - jElapsedRealtime);
                z = true;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
        return !ThreadMethodProxy.isAlive(thread);
    }

    public static <V> V invokeAtFrontUninterruptibly(Handler handler, final Callable<V> callable) {
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C1Result c1Result = new C1Result();
        final C1CaughtException c1CaughtException = new C1CaughtException();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable() { // from class: com.ss.avframework.utils.ThreadUtils.3
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v4, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c1Result.value = callable.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.ut.ThreadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c1CaughtException.e = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            Exception exc = new Exception("Handler is invalid");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exc.getCause());
            sb.append(" ");
            sb.append(Log.getStackTraceString(exc));
            AVLog.ioe("ThreadUtils", StringBuilderCache.release(sb));
            countDownLatch.countDown();
        }
        awaitUninterruptibly(countDownLatch);
        if (c1CaughtException.e == null) {
            return c1Result.value;
        }
        RuntimeException runtimeException = new RuntimeException(c1CaughtException.e);
        runtimeException.setStackTrace(concatStackTraces(c1CaughtException.e.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }

    public static long invokeAtFrontUninterruptibly(Handler handler, final Runnable runnable, long j) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (handler.post(new Runnable() { // from class: com.ss.avframework.utils.ThreadUtils.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.ioe("ThreadUtils", e.getCause() + " " + Log.getStackTraceString(e));
                }
                countDownLatch.countDown();
            }
        })) {
            if (awaitUninterruptibly(countDownLatch, j)) {
                return 0L;
            }
            return j;
        }
        return -1L;
    }

    public static <V> V invokeAtFrontUninterruptibly(Handler handler, final Callable<V> callable, long j) throws InterruptedException {
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C2Result c2Result = new C2Result();
        final C2CaughtException c2CaughtException = new C2CaughtException();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable() { // from class: com.ss.avframework.utils.ThreadUtils.5
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v4, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c2Result.value = callable.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.ut.ThreadUtils$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c2CaughtException.e = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            Exception exc = new Exception("Handler is invalid");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exc.getCause());
            sb.append(" ");
            sb.append(Log.getStackTraceString(exc));
            AVLog.ioe("ThreadUtils", StringBuilderCache.release(sb));
            countDownLatch.countDown();
        }
        awaitUninterruptibly(countDownLatch, j);
        if (c2CaughtException.e == null) {
            return c2Result.value;
        }
        RuntimeException runtimeException = new RuntimeException(c2CaughtException.e);
        runtimeException.setStackTrace(concatStackTraces(c2CaughtException.e.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }
}
