package com.bytedance.realx.base;

import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes46.dex */
public class ThreadUtils {

    /* renamed from: com.bytedance.realx.base.ThreadUtils$1CaughtException, reason: invalid class name */
    public class C1CaughtException {
        public Exception e;
    }

    /* renamed from: com.bytedance.realx.base.ThreadUtils$1Result, reason: invalid class name */
    public class C1Result {
        public V value;
    }

    public interface BlockingOperation {
        void run();
    }

    /* loaded from: classes30.dex */
    public static class ThreadChecker {
        public Thread thread = ThreadMethodProxy.currentThread();

        public void detachThread() {
            this.thread = null;
        }

        public void checkIsOnValidThread() {
            if (this.thread == null) {
                this.thread = ThreadMethodProxy.currentThread();
            }
            if (ThreadMethodProxy.currentThread() == this.thread) {
            } else {
                throw new IllegalStateException("Wrong thread");
            }
        }
    }

    public static void checkIsOnMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
        } else {
            throw new IllegalStateException("Not on main thread!");
        }
    }

    public static void awaitUninterruptibly(final CountDownLatch countDownLatch) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.bytedance.realx.base.ThreadUtils.2
            @Override // com.bytedance.realx.base.ThreadUtils.BlockingOperation
            public void run() throws InterruptedException {
                countDownLatch.await();
            }
        });
    }

    public static void joinUninterruptibly(final Thread thread) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.bytedance.realx.base.ThreadUtils.1
            @Override // com.bytedance.realx.base.ThreadUtils.BlockingOperation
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
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.ThreadUtils", "executeUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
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
        invokeAtFrontUninterruptibly(handler, new Callable<Void>() { // from class: com.bytedance.realx.base.ThreadUtils.4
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
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.ThreadUtils", "awaitUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.ThreadUtils", "joinUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C1Result c1Result = new C1Result();
        final C1CaughtException c1CaughtException = new C1CaughtException();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable() { // from class: com.bytedance.realx.base.ThreadUtils.3
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v4, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c1Result.value = callable.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.rea.ba.ThreadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c1CaughtException.e = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            return null;
        }
        awaitUninterruptibly(countDownLatch);
        if (c1CaughtException.e == null) {
            return c1Result.value;
        }
        RuntimeException runtimeException = new RuntimeException(c1CaughtException.e);
        runtimeException.setStackTrace(concatStackTraces(c1CaughtException.e.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }
}
