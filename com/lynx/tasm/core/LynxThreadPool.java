package com.lynx.tasm.core;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes46.dex */
public final class LynxThreadPool {
    public static volatile Executor sAsyncLepusBridgeExecutor;
    public static volatile Executor sBriefIOExecutor;
    public static volatile Executor sCardServiceExecutor;
    public static volatile Executor sImageRequestExecutor;
    public static volatile Executor sSvgRenderExecutor;

    /* loaded from: classes13.dex */
    public enum ConcurrentTaskType {
        HIGH_PRIORITY
    }

    public static Executor getAsyncLepusBridgeExecutor() {
        if (sAsyncLepusBridgeExecutor == null) {
            synchronized (LynxThreadPool.class) {
                if (sAsyncLepusBridgeExecutor == null) {
                    sAsyncLepusBridgeExecutor = getExecutor("lepus-bridge-async-thread", 3, 1);
                }
            }
        }
        return sAsyncLepusBridgeExecutor;
    }

    public static Executor getAsyncServiceExecutor() {
        if (sCardServiceExecutor == null) {
            synchronized (LynxThreadPool.class) {
                if (sCardServiceExecutor == null) {
                    sCardServiceExecutor = getExecutor("lynx-card-service-thread", 10, 2);
                }
            }
        }
        return sCardServiceExecutor;
    }

    public static Executor getBriefIOExecutor() {
        if (sBriefIOExecutor == null) {
            synchronized (LynxThreadPool.class) {
                if (sBriefIOExecutor == null) {
                    sBriefIOExecutor = getExecutor("lynx-brief-io-thread", 3, 2);
                }
            }
        }
        return sBriefIOExecutor;
    }

    public static Executor getImageRequestExecutor() {
        if (sImageRequestExecutor == null) {
            synchronized (LynxThreadPool.class) {
                if (sImageRequestExecutor == null) {
                    sImageRequestExecutor = getExecutor("lynx-image-request-thread", 10, 1);
                }
            }
        }
        return sImageRequestExecutor;
    }

    public static Executor getSvgRenderExecutor() {
        if (sSvgRenderExecutor == null) {
            synchronized (LynxThreadPool.class) {
                if (sSvgRenderExecutor == null) {
                    sSvgRenderExecutor = getExecutor("lynx-svg-thread", 3, 1);
                }
            }
        }
        return sSvgRenderExecutor;
    }

    public static void postUIOperationTask(Runnable runnable) {
        postTask(runnable, ConcurrentTaskType.HIGH_PRIORITY);
    }

    public static Future<Runnable> postUIOperationTask(Callable<Runnable> callable) {
        final FutureTask futureTask = new FutureTask(callable);
        postTask(new Runnable() { // from class: com.lynx.tasm.core.LynxThreadPool.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                futureTask.run();
            }
        }, ConcurrentTaskType.HIGH_PRIORITY);
        return futureTask;
    }

    public static boolean postTask(Runnable runnable, ConcurrentTaskType concurrentTaskType) {
        return LynxEnv.runJavaTaskOnConcurrentLoop(runnable, concurrentTaskType.ordinal());
    }

    public static Executor getExecutor(final String str, final int i, int i2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i2, new ThreadFactory() { // from class: com.lynx.tasm.core.LynxThreadPool.2
                public final AtomicInteger threadNumber = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(this.threadNumber.getAndIncrement());
                    TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
                    if (transmitThread.isDaemon()) {
                        transmitThread.setDaemon(false);
                    }
                    ThreadMethodProxy.setPriority(transmitThread, i);
                    transmitThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.lynx.tasm.core.LynxThreadPool.2.1
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public void uncaughtException(Thread thread, Throwable th) {
                        }
                    });
                    return transmitThread;
                }
            });
        } catch (Throwable unused) {
            return new Executor() { // from class: com.lynx.tasm.core.LynxThreadPool.3
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                }
            };
        }
    }
}
