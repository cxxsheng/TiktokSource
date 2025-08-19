package com.ss.android.ugc.bytex.async.stack.delegate.hook;

import android.os.AsyncTask;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.DelegateExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.ThreadPoolRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes48.dex */
public class AsyncTaskHook {
    public static TransmitThreadPoolExecutor THREAD_POOL_EXECUTOR;
    public static ThreadPoolExecutor sBackupExecutor;
    public static final ThreadFactory sThreadFactory = new ThreadFactory() { // from class: com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook.1
        public final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BPEAAsyncTask #");
            sb.append(this.mCount.getAndIncrement());
            return new PthreadThreadV2(runnable, StringBuilderCache.release(sb));
        }
    };
    public static final RejectedExecutionHandler sRunOnSerialPolicy = new RejectedExecutionHandler() { // from class: com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook.2
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (AsyncTaskHook.sBackupExecutor == null) {
                PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(5, 5, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), AsyncTaskHook.sThreadFactory);
                AsyncTaskHook.sBackupExecutor = pThreadPoolExecutor;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(pThreadPoolExecutor, true);
            }
            AsyncTaskHook.sBackupExecutor.execute(runnable);
        }
    };

    public static Executor getTransmitAsyncTaskThreadPool() {
        if (THREAD_POOL_EXECUTOR == null) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 20, 3L, TimeUnit.SECONDS, new SynchronousQueue(), sThreadFactory);
            THREAD_POOL_EXECUTOR = transmitThreadPoolExecutor;
            transmitThreadPoolExecutor.setRejectedExecutionHandler(sRunOnSerialPolicy);
        }
        return THREAD_POOL_EXECUTOR;
    }

    public static Executor delegateExecutor(Executor executor) {
        if (!ConfigCenter.enable) {
            return executor;
        }
        if (executor == AsyncTask.THREAD_POOL_EXECUTOR) {
            return getTransmitAsyncTaskThreadPool();
        }
        if (executor == AsyncTask.SERIAL_EXECUTOR) {
            return new DelegateExecutor(executor);
        }
        return executor;
    }

    public static void execute(Runnable runnable) {
        if (ConfigCenter.enable) {
            if (runnable == null) {
                PthreadAsyncTask.execute(runnable);
                return;
            } else {
                PthreadAsyncTask.execute(ThreadPoolRunnable.Companion.get(runnable));
                return;
            }
        }
        PthreadAsyncTask.execute(runnable);
    }

    public static <Params, Progress, Result> AsyncTask<Params, Progress, Result> execute(AsyncTask<Params, Progress, Result> asyncTask, Params... paramsArr) {
        if (ConfigCenter.enable) {
            return asyncTask.executeOnExecutor(new DelegateExecutor(AsyncTask.SERIAL_EXECUTOR), paramsArr);
        }
        return asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, paramsArr);
    }

    public static <Params, Progress, Result> AsyncTask<Params, Progress, Result> executeOnExecutor(AsyncTask<Params, Progress, Result> asyncTask, Executor executor, Params... paramsArr) {
        if (ConfigCenter.enable) {
            return asyncTask.executeOnExecutor(new DelegateExecutor(executor), paramsArr);
        }
        return asyncTask.executeOnExecutor(executor, paramsArr);
    }
}
