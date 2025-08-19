package com.ss.android.ugc.bytex.async.stack.delegate.hook;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ExecutorsHook {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final ExecutorService newCachedThreadPool() {
        return Companion.newCachedThreadPool();
    }

    @JvmStatic
    public static final ExecutorService newCachedThreadPool(ThreadFactory threadFactory) {
        return Companion.newCachedThreadPool(threadFactory);
    }

    @JvmStatic
    public static final ExecutorService newFixedThreadPool(int i) {
        return Companion.newFixedThreadPool(i);
    }

    @JvmStatic
    public static final ExecutorService newFixedThreadPool(int i, ThreadFactory threadFactory) {
        return Companion.newFixedThreadPool(i, threadFactory);
    }

    @JvmStatic
    public static final ScheduledExecutorService newScheduledThreadPool(int i) {
        return Companion.newScheduledThreadPool(i);
    }

    @JvmStatic
    public static final ScheduledExecutorService newScheduledThreadPool(int i, ThreadFactory threadFactory) {
        return Companion.newScheduledThreadPool(i, threadFactory);
    }

    @JvmStatic
    public static final ExecutorService newSingleThreadExecutor() {
        return Companion.newSingleThreadExecutor();
    }

    @JvmStatic
    public static final ExecutorService newSingleThreadExecutor(ThreadFactory threadFactory) {
        return Companion.newSingleThreadExecutor(threadFactory);
    }

    @JvmStatic
    public static final ScheduledExecutorService newSingleThreadScheduledExecutor() {
        return Companion.newSingleThreadScheduledExecutor();
    }

    @JvmStatic
    public static final ScheduledExecutorService newSingleThreadScheduledExecutor(ThreadFactory threadFactory) {
        return Companion.newSingleThreadScheduledExecutor(threadFactory);
    }

    @JvmStatic
    public static final ExecutorService newWorkStealingPool() {
        return Companion.newWorkStealingPool();
    }

    @JvmStatic
    public static final ExecutorService newWorkStealingPool(int i) {
        return Companion.newWorkStealingPool(i);
    }

    public static final class Companion {
        @JvmStatic
        public final ExecutorService newWorkStealingPool() {
            ExecutorService executorServiceNewWorkStealingPool = Executors.newWorkStealingPool();
            Intrinsics.checkExpressionValueIsNotNull(executorServiceNewWorkStealingPool, "Executors.newWorkStealingPool()");
            return executorServiceNewWorkStealingPool;
        }

        @JvmStatic
        public final ExecutorService newSingleThreadExecutor() {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
            return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        }

        @JvmStatic
        public final ExecutorService newCachedThreadPool() {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
            }
            ExecutorService executorServiceNewCachedThreadPool = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("ExecutorsHook$Companion"));
            Intrinsics.checkExpressionValueIsNotNull(executorServiceNewCachedThreadPool, "Executors.newCachedThreadPool()");
            return executorServiceNewCachedThreadPool;
        }

        @JvmStatic
        public final ScheduledExecutorService newSingleThreadScheduledExecutor() {
            if (ConfigCenter.enable) {
                return new TransmitScheduledThreadPoolExecutor(1);
            }
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "Executors.newSingleThreadScheduledExecutor()");
            return scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        }

        @JvmStatic
        public final ScheduledExecutorService newSingleThreadScheduledExecutor(ThreadFactory threadFactory) {
            if (ConfigCenter.enable) {
                return new TransmitScheduledThreadPoolExecutor(1, threadFactory);
            }
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(threadFactory);
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "Executors.newSingleThrea…edExecutor(threadFactory)");
            return scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        }

        @JvmStatic
        public final ExecutorService newWorkStealingPool(int i) {
            ExecutorService executorServiceNewWorkStealingPool = Executors.newWorkStealingPool(i);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceNewWorkStealingPool, "Executors.newWorkStealingPool(parallelism)");
            return executorServiceNewWorkStealingPool;
        }

        @JvmStatic
        public final ExecutorService newFixedThreadPool(int i) {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "Executors.newFixedThreadPool(nThreads)");
            return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        }

        @JvmStatic
        public final ScheduledExecutorService newScheduledThreadPool(int i) {
            if (ConfigCenter.enable) {
                return new TransmitScheduledThreadPoolExecutor(i);
            }
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(i);
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "Executors.newScheduledThreadPool(corePoolSize)");
            return scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        }

        @JvmStatic
        public final ExecutorService newSingleThreadExecutor(ThreadFactory threadFactory) {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory);
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(threadFactory);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor(threadFactory)");
            return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        }

        @JvmStatic
        public final ExecutorService newCachedThreadPool(ThreadFactory threadFactory) {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
            }
            ExecutorService executorServiceNewCachedThreadPool = PThreadExecutorsUtils.newCachedThreadPool(threadFactory);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceNewCachedThreadPool, "Executors.newCachedThreadPool(threadFactory)");
            return executorServiceNewCachedThreadPool;
        }

        @JvmStatic
        public final ExecutorService newFixedThreadPool(int i, ThreadFactory threadFactory) {
            if (ConfigCenter.enable) {
                return new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory);
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i, threadFactory);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "Executors.newFixedThread…(nThreads, threadFactory)");
            return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        }

        @JvmStatic
        public final ScheduledExecutorService newScheduledThreadPool(int i, ThreadFactory threadFactory) {
            if (ConfigCenter.enable) {
                return new TransmitScheduledThreadPoolExecutor(i, threadFactory);
            }
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(i, threadFactory);
            Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "Executors.newScheduledTh…ePoolSize, threadFactory)");
            return scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        }
    }
}
