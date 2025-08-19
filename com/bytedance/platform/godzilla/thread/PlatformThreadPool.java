package com.bytedance.platform.godzilla.thread;

import X.C435420GvZ;
import X.C436710Gxe;
import X.C436720Gxf;
import X.C436730Gxg;
import X.C436780Gxl;
import X.InterfaceC435430Gva;
import X.InterfaceC436740Gxh;
import X.ThreadFactoryC436280Gwx;
import X.ThreadFactoryC436290Gwy;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class PlatformThreadPool {
    public static final int AVAILABLE_PROCESSORS;
    public static final int CPU_COUNT;
    public static volatile ThreadPoolExecutor sDefaultThreadPool;
    public static volatile ThreadPoolExecutor sIOThreadPool;
    public static C436780Gxl sPoolBuilder;
    public static InterfaceC436740Gxh sRejectedCallback;
    public static volatile ScheduledThreadPoolExecutor sScheduleThreadPool;
    public static volatile ThreadPoolExecutor sSingleThreadPool;
    public static UncaughtThrowableStrategy sThrowableCallback;
    public static UncaughtThrowableStrategy sThrowableStrategy;

    public static void init(C436780Gxl c436780Gxl) {
    }

    public static void setRejectedCallback(InterfaceC436740Gxh interfaceC436740Gxh) {
    }

    public static ThreadPoolExecutor getBackgroundThreadPool() {
        return getDefaultThreadPool();
    }

    public static void init() {
        init(null);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        AVAILABLE_PROCESSORS = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        CPU_COUNT = iAvailableProcessors;
        sThrowableStrategy = new UncaughtThrowableStrategy() { // from class: com.bytedance.platform.godzilla.thread.PlatformThreadPool.1
            @Override // com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy
            public void handle(Throwable th) {
                UncaughtThrowableStrategy uncaughtThrowableStrategy = PlatformThreadPool.sThrowableCallback;
                if (uncaughtThrowableStrategy != null) {
                    uncaughtThrowableStrategy.handle(th);
                }
            }
        };
    }

    public static ThreadPoolExecutor getDefaultThreadPool() {
        if (sDefaultThreadPool == null) {
            synchronized (PlatformThreadPool.class) {
                if (sDefaultThreadPool == null) {
                    int i = CPU_COUNT;
                    sDefaultThreadPool = new C436710Gxe(Math.min(i, 4), Math.min(i, 4), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC436290Gwy("platform-default", sThrowableStrategy), "platform-default");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(sDefaultThreadPool, true);
                }
            }
        }
        return sDefaultThreadPool;
    }

    public static ThreadPoolExecutor getIOThreadPool() {
        if (sIOThreadPool == null) {
            synchronized (PlatformThreadPool.class) {
                if (sIOThreadPool == null) {
                    sIOThreadPool = new C436710Gxe(TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC436290Gwy("platform-io", sThrowableStrategy), new RejectedExecutionHandler() { // from class: com.bytedance.platform.godzilla.thread.PlatformThreadPool.2
                        @Override // java.util.concurrent.RejectedExecutionHandler
                        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                            PlatformThreadPool.getDefaultThreadPool().execute(runnable);
                        }
                    });
                }
            }
        }
        return sIOThreadPool;
    }

    public static ScheduledExecutorService getScheduleThreadPool() {
        if (sScheduleThreadPool == null) {
            synchronized (PlatformThreadPool.class) {
                if (sScheduleThreadPool == null) {
                    sScheduleThreadPool = new C436720Gxf(new ThreadFactoryC436290Gwy("platform-schedule", sThrowableStrategy));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(sScheduleThreadPool, true);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.pla.god.thr2.PlatformThreadPool", "getScheduleThreadPool", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return sScheduleThreadPool;
    }

    public static ThreadPoolExecutor getSingleThreadPool() {
        if (sSingleThreadPool == null) {
            synchronized (PlatformThreadPool.class) {
                if (sSingleThreadPool == null) {
                    sSingleThreadPool = new C436710Gxe(1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC436290Gwy("platform-single", sThrowableStrategy), "platform-single");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(sSingleThreadPool, true);
                }
            }
        }
        return sSingleThreadPool;
    }

    public static ExecutorService createThreadPool(C436730Gxg c436730Gxg) {
        throw null;
    }

    public static void setMonitor(InterfaceC435430Gva interfaceC435430Gva) {
        C435420GvZ.LIZIZ = true;
    }

    public static void setThreadPoolException(UncaughtThrowableStrategy uncaughtThrowableStrategy) {
        sThrowableCallback = uncaughtThrowableStrategy;
    }

    public static ThreadFactory getBackgroundFactory(String str) {
        return getBackgroundFactory(str, sThrowableStrategy);
    }

    public static ThreadFactory getDefaultFactory(String str) {
        return getDefaultFactory(str, sThrowableStrategy);
    }

    public static ThreadFactory getBackgroundFactory(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy) {
        return new ThreadFactoryC436290Gwy(str, uncaughtThrowableStrategy);
    }

    public static ThreadFactory getDefaultFactory(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy) {
        return new ThreadFactoryC436280Gwx(str, uncaughtThrowableStrategy);
    }
}
