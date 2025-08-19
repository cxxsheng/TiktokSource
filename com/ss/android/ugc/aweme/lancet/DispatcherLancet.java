package com.ss.android.ugc.aweme.lancet;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ab.DispatcherLancetExp;
import com.ss.android.ugc.aweme.lancet.DispatcherLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class DispatcherLancet {
    public static final int DEFAULT_THREAD_COUNT;
    public static final CoroutineDispatcher defaultDispatcher;
    public static final ExecutorService defaultExecutor;
    public static final CoroutineDispatcher ioDispatcher;
    public static final ExecutorService ioExecutor;
    public static final AtomicInteger sDefaultThreadCount = new AtomicInteger(0);
    public static final AtomicInteger sIoThreadCount = new AtomicInteger(0);
    public static final RejectedExecutionHandler sRejectedExecutionHandler;

    public static CoroutineDispatcher getDefault() {
        return defaultDispatcher;
    }

    public static CoroutineDispatcher getIO() {
        return ioDispatcher;
    }

    public static ThreadFactory defaultThreadFactory() {
        return new ThreadFactory() { // from class: X.0WSP
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return DispatcherLancet.lambda$defaultThreadFactory$0(runnable);
            }
        };
    }

    public static ThreadFactory ioThreadFactory() {
        return new ThreadFactory() { // from class: X.0WSO
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return DispatcherLancet.lambda$ioThreadFactory$1(runnable);
            }
        };
    }

    public static CoroutineDispatcher hookDefault() {
        if (DispatcherLancetExp.LIZ()) {
            try {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                return getDefault();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.DispatcherLancet", "hookDefault", "java/lang/Throwable", ProfileManager.VERSION);
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                EnsureManager.ensureNotReachHere(th, "DispatcherLancet-hookDefault");
                return (CoroutineDispatcher) Origin.call();
            }
        }
        return (CoroutineDispatcher) Origin.call();
    }

    public static CoroutineDispatcher hookIO() {
        if (DispatcherLancetExp.LIZ()) {
            try {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                return getIO();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.DispatcherLancet", "hookIO", "java/lang/Throwable", ProfileManager.VERSION);
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                EnsureManager.ensureNotReachHere(th, "DispatcherLancet-hookIO");
                return (CoroutineDispatcher) Origin.call();
            }
        }
        return (CoroutineDispatcher) Origin.call();
    }

    static {
        int iMax = Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 8));
        DEFAULT_THREAD_COUNT = iMax;
        ThreadPoolExecutor.CallerRunsPolicy callerRunsPolicy = new ThreadPoolExecutor.CallerRunsPolicy() { // from class: com.ss.android.ugc.aweme.lancet.DispatcherLancet.1
            @Override // java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test");
                EnsureManager.ensureNotReachHere(new RejectedExecutionException(), "DispatcherLancet-rejectedExecutionHandler");
                super.rejectedExecution(runnable, threadPoolExecutor);
            }
        };
        sRejectedExecutionHandler = callerRunsPolicy;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(iMax, iMax, 60L, timeUnit, new LinkedBlockingQueue(128), defaultThreadFactory(), callerRunsPolicy);
        defaultExecutor = transmitThreadPoolExecutor;
        Lazy lazy = DispatcherLancetExp.LIZ;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = new TransmitThreadPoolExecutor(0, Math.min(64, ((Number) DispatcherLancetExp.LIZLLL.getValue()).intValue()), 60L, timeUnit, new SynchronousQueue(), ioThreadFactory(), callerRunsPolicy);
        ioExecutor = transmitThreadPoolExecutor2;
        defaultDispatcher = ExecutorsKt.from((ExecutorService) transmitThreadPoolExecutor);
        ioDispatcher = ExecutorsKt.from((ExecutorService) transmitThreadPoolExecutor2);
    }

    public static /* synthetic */ Thread lambda$defaultThreadFactory$0(Runnable runnable) throws SecurityException, IllegalArgumentException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DispatcherLancet-default-");
        sb.append(sDefaultThreadCount.incrementAndGet());
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        transmitThread.setDaemon(false);
        try {
            Process.setThreadPriority(0);
            return transmitThread;
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.DispatcherLancet", "lambda$defaultThreadFactory$0", "java/lang/SecurityException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "DispatcherLancet-defaultThreadFactory");
            return transmitThread;
        }
    }

    public static /* synthetic */ Thread lambda$ioThreadFactory$1(Runnable runnable) throws SecurityException, IllegalArgumentException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DispatcherLancet-io-");
        sb.append(sIoThreadCount.incrementAndGet());
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        transmitThread.setDaemon(false);
        try {
            Process.setThreadPriority(10);
            return transmitThread;
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.DispatcherLancet", "lambda$ioThreadFactory$1", "java/lang/SecurityException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "DispatcherLancet-ioThreadFactory");
            return transmitThread;
        }
    }
}
