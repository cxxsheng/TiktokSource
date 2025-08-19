package com.ss.android.ugc.aweme.lancet;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.crash.Ensure;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.aweme.ab.ThreadPoolConfig;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ThreadPoolLancet {
    public static String TAG = "ThreadPoolLancet";

    public static ExecutorService background() {
        return ThreadPoolHelper.getDefaultExecutor();
    }

    public static ScheduledExecutorService scheduled() {
        return ThreadPoolHelper.getScheduledExecutor();
    }

    public static ExecutorService newSingleThreadExecutor() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static void prepare() {
        if (Looper.myLooper() == null) {
            Origin.callVoid();
        } else {
            Ensure.ensureNotReachHere(new RuntimeException("Only one Looper may be created per thread"));
        }
    }

    public static class SingletonLoader {
        public static final ExecutorService sGlobalCachedPool = newCachedPool();

        public static ExecutorService newCachedPool() {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new SimpleThreadFactory("d-global-p"));
            Lazy lazy = ThreadPoolConfig.LIZ;
            threadPoolExecutor.setKeepAliveTime(((Number) ThreadPoolConfig.LJ.getValue()).intValue(), TimeUnit.SECONDS);
            return threadPoolExecutor;
        }
    }

    public static ExecutorService newCachedThreadPool() {
        if (((Boolean) ThreadPoolConfig.LIZJ.getValue()).booleanValue()) {
            return SingletonLoader.sGlobalCachedPool;
        }
        if (((Boolean) ThreadPoolConfig.LIZLLL.getValue()).booleanValue()) {
            return ThreadPoolHelper.getIOExecutor();
        }
        return (ExecutorService) Origin.call();
    }

    public static ScheduledExecutorService newSingleThreadScheduledExecutor() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ExecutorService newCachedThreadPool(ThreadFactory threadFactory) {
        if (!(threadFactory instanceof SimpleThreadFactory) && !(threadFactory instanceof DefaultThreadFactory)) {
            return (ExecutorService) Origin.call();
        }
        return ThreadPoolHelper.getIOExecutor();
    }

    public static ScheduledExecutorService newSingleThreadScheduledExecutor(ThreadFactory threadFactory) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LJI = threadFactory;
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ExecutorService newFixedThreadPool(int i) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(i);
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ExecutorService newSingleThreadExecutor(ThreadFactory threadFactory) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        builderNewBuilder.LJI = threadFactory;
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ScheduledExecutorService newScheduledThreadPool(int i) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitScheduledThreadPoolExecutor(i);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(i);
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ScheduledExecutorService newScheduledThreadPool(int i, ThreadFactory threadFactory) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitScheduledThreadPoolExecutor(i, threadFactory);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.nThread(i);
        builderNewBuilder.LJI = threadFactory;
        return (ScheduledExecutorService) ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static ExecutorService newFixedThreadPool(int i, ThreadFactory threadFactory) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory);
        }
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(i);
        builderNewBuilder.LJI = threadFactory;
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }
}
