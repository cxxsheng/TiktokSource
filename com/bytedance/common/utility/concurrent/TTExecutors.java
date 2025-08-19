package com.bytedance.common.utility.concurrent;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class TTExecutors {
    public static final int AVAILABLEPROCESSORS;
    public static final int CORE_POOL_SIZE_CPU;
    public static final int CORE_POOL_SIZE_NORMAL;
    public static final int CPU_COUNT;
    public static final int MAXIMUM_POOL_SIZE_CPU;
    public static final int MAXIMUM_POOL_SIZE_NORMAL;
    public static final BackgroundThreadFactory S_BACKGROUND_THREAD_FACTORY;
    public static final DefaultThreadFactory S_CPU_THREAD_FACTORY;
    public static final DefaultThreadFactory S_DEFAULT_THREAD_FACTORY;
    public static final DefaultThreadFactory S_DOWNLOAD_THREAD_FACTORY;
    public static final RejectedExecutionHandler S_HANDLER;
    public static final BlockingQueue<Runnable> S_POOLWORK_QUEUE;
    public static final BlockingQueue<Runnable> S_POOLWORK_QUEUE_CPU;
    public static final BlockingQueue<Runnable> S_POOLWORK_QUEUE_DOWNLOAD;
    public static final DefaultThreadFactory S_SCHEDULED_THREAD_FACTORY;
    public static final DefaultThreadFactory S_SERIAL_THREAD_FACTORY;
    public static ExecutorService sBackgroundThreadPool;
    public static ExecutorService sCPUThreadPool;
    public static ExecutorService sIOThreadPool;
    public static ExecutorService sNormalThreadPool;
    public static final AtomicBoolean sNormalThreadPool_config_Lazy_lock;
    public static ScheduledExecutorService sScheduledThreadPool;
    public static ExecutorService sSerialThreadPool;

    public static void set_com_bytedance_common_utility_concurrent_TTExecutors_sNormalThreadPool_Lazy(ExecutorService executorService) {
        sNormalThreadPool = executorService;
        sNormalThreadPool_config_Lazy_lock.set(true);
    }

    public static ExecutorService getBackgroundThreadPool() {
        return sBackgroundThreadPool;
    }

    public static ExecutorService getCPUThreadPool() {
        return sCPUThreadPool;
    }

    public static ExecutorService getDownLoadThreadPool() {
        return sIOThreadPool;
    }

    public static ExecutorService getIOThreadPool() {
        return sIOThreadPool;
    }

    public static ScheduledExecutorService getScheduledThreadPool() {
        return sScheduledThreadPool;
    }

    public static ExecutorService getSerialThreadPool() {
        return sSerialThreadPool;
    }

    public static ExecutorService getNormalExecutor() {
        return get_com_bytedance_common_utility_concurrent_TTExecutors_sNormalThreadPool_Lazy();
    }

    public static ExecutorService get_com_bytedance_common_utility_concurrent_TTExecutors_sNormalThreadPool_Lazy() {
        AtomicBoolean atomicBoolean = sNormalThreadPool_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                    Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
                    sNormalThreadPool = defaultExecutor;
                }
            }
        }
        return sNormalThreadPool;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        AVAILABLEPROCESSORS = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        CPU_COUNT = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6)) * 2;
        CORE_POOL_SIZE_NORMAL = iMax;
        int i = (iMax * 2) + 1;
        MAXIMUM_POOL_SIZE_NORMAL = i;
        int iMax2 = Math.max(2, Math.min(iAvailableProcessors - 1, 3));
        CORE_POOL_SIZE_CPU = iMax2;
        int i2 = (iAvailableProcessors * 2) + 1;
        MAXIMUM_POOL_SIZE_CPU = i2;
        DefaultThreadFactory defaultThreadFactory = new DefaultThreadFactory("TTDefaultExecutors");
        S_DEFAULT_THREAD_FACTORY = defaultThreadFactory;
        DefaultThreadFactory defaultThreadFactory2 = new DefaultThreadFactory("TTCpuExecutors");
        S_CPU_THREAD_FACTORY = defaultThreadFactory2;
        S_SCHEDULED_THREAD_FACTORY = new DefaultThreadFactory("TTScheduledExecutors");
        DefaultThreadFactory defaultThreadFactory3 = new DefaultThreadFactory("TTDownLoadExecutors");
        S_DOWNLOAD_THREAD_FACTORY = defaultThreadFactory3;
        DefaultThreadFactory defaultThreadFactory4 = new DefaultThreadFactory("TTSerialExecutors");
        S_SERIAL_THREAD_FACTORY = defaultThreadFactory4;
        BackgroundThreadFactory backgroundThreadFactory = new BackgroundThreadFactory("TTBackgroundExecutors");
        S_BACKGROUND_THREAD_FACTORY = backgroundThreadFactory;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        S_POOLWORK_QUEUE = linkedBlockingQueue;
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        S_POOLWORK_QUEUE_CPU = linkedBlockingQueue2;
        LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
        S_POOLWORK_QUEUE_DOWNLOAD = linkedBlockingQueue3;
        RejectedExecutionHandler rejectedExecutionHandler = new RejectedExecutionHandler() { // from class: com.bytedance.common.utility.concurrent.TTExecutors.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(runnable);
            }
        };
        S_HANDLER = rejectedExecutionHandler;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        TTThreadPoolExecutor tTThreadPoolExecutor = new TTThreadPoolExecutor(iMax, i, 30L, timeUnit, linkedBlockingQueue, defaultThreadFactory, rejectedExecutionHandler);
        sNormalThreadPool = tTThreadPoolExecutor;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(tTThreadPoolExecutor, true);
        TTThreadPoolExecutor tTThreadPoolExecutor2 = new TTThreadPoolExecutor(iMax2, i2, 30L, timeUnit, linkedBlockingQueue2, defaultThreadFactory2, rejectedExecutionHandler);
        sCPUThreadPool = tTThreadPoolExecutor2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(tTThreadPoolExecutor2, true);
        sScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(3, S_SCHEDULED_THREAD_FACTORY);
        TTThreadPoolExecutor tTThreadPoolExecutor3 = new TTThreadPoolExecutor(2, 2, 30L, timeUnit, linkedBlockingQueue3, defaultThreadFactory3, rejectedExecutionHandler);
        sIOThreadPool = tTThreadPoolExecutor3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(tTThreadPoolExecutor3, true);
        TTThreadPoolExecutor tTThreadPoolExecutor4 = new TTThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingQueue(), defaultThreadFactory4);
        sSerialThreadPool = tTThreadPoolExecutor4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(tTThreadPoolExecutor4, true);
        TTThreadPoolExecutor tTThreadPoolExecutor5 = new TTThreadPoolExecutor(0, 3, 30L, timeUnit, new LinkedBlockingQueue(), backgroundThreadFactory);
        sBackgroundThreadPool = tTThreadPoolExecutor5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(tTThreadPoolExecutor5, true);
        sNormalThreadPool_config_Lazy_lock = new AtomicBoolean(false);
    }

    public static void setBackgroundThreadPool(ExecutorService executorService) {
        sBackgroundThreadPool = executorService;
    }

    public static void setCPUThreadPool(ExecutorService executorService) {
        sCPUThreadPool = executorService;
    }

    public static void setIOThreadPool(ExecutorService executorService) {
        sIOThreadPool = executorService;
    }

    public static void setNormalThreadPool(ExecutorService executorService) {
        set_com_bytedance_common_utility_concurrent_TTExecutors_sNormalThreadPool_Lazy(executorService);
    }

    public static void setScheduledThreadPool(ScheduledExecutorService scheduledExecutorService) {
        sScheduledThreadPool = scheduledExecutorService;
    }

    public static void setSerialThreadPool(ExecutorService executorService) {
        sSerialThreadPool = executorService;
    }

    public static class BackgroundThreadFactory implements ThreadFactory {
        public static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
        public final ThreadGroup group;
        public final String namePrefix;
        public final AtomicInteger threadNumber = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.group;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.namePrefix);
            sb.append(this.threadNumber.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L) { // from class: com.bytedance.common.utility.concurrent.TTExecutors.BackgroundThreadFactory.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_bytedance_common_utility_concurrent_TTExecutors$BackgroundThreadFactory$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_bytedance_common_utility_concurrent_TTExecutors$BackgroundThreadFactory$1_fork_by_async_run() throws SecurityException, IllegalArgumentException {
                    Process.setThreadPriority(10);
                    super.run();
                }
            };
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            return transmitThread;
        }

        public BackgroundThreadFactory(String str) {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.group = threadGroup;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(POOL_NUMBER.getAndIncrement());
            sb.append("-Thread-");
            this.namePrefix = StringBuilderCache.release(sb);
        }
    }

    public static class DefaultThreadFactory implements ThreadFactory {
        public static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
        public final ThreadGroup threadGroup;
        public final String threadNamePre;
        public final AtomicInteger threadNumber = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.threadGroup;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.threadNamePre);
            sb.append(this.threadNumber.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 5) {
                ThreadMethodProxy.setPriority(transmitThread, 5);
            }
            return transmitThread;
        }

        public DefaultThreadFactory(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                this.threadGroup = securityManager.getThreadGroup();
            } else {
                this.threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(POOL_NUMBER.getAndIncrement());
            sb.append("-Thread-");
            this.threadNamePre = StringBuilderCache.release(sb);
        }
    }
}
