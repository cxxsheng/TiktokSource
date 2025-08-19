package com.ss.android.ugc.aweme.thread;

import X.C1237890iD2;
import X.C1251890iZc;
import X.C1252040iZr;
import X.C709802j7;
import X.ExecutorC1251970iZk;
import X.InterfaceC1237880iD1;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AppThreadExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.CommonDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IThreadNameTransformer;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.UnifiedHandlerExecutorFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.DirectScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.DispatchScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class SuperThreadPoolInitializerV1 implements InterfaceC1237880iD1 {
    public volatile AppThreadExecutor LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(270));

    @Override // X.InterfaceC1237880iD1
    public final Instrumentation LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1237880iD1
    public final void LIZIZ(Keva repo) {
        Executor executor;
        Intrinsics.checkNotNullParameter(repo, "repo");
        int i = repo.getInt("thread_convergence_ab_new", 0);
        int i2 = i & 7;
        if ((i2 & 1) == 1) {
            SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
            superThreadPool.setEnablePriority(true);
            superThreadPool.setEnableType(i >> 3);
        } else if ((i2 & 2) == 2) {
            int i3 = repo.getInt("thread_convergence_count_ab", 65568);
            SuperThreadPool superThreadPool2 = SuperThreadPool.INSTANCE;
            superThreadPool2.setEnablePriority(!C1252040iZr.LIZ(512));
            superThreadPool2.setEnableBlockFetchTask(false);
            superThreadPool2.setThreadNameTransformer(new IThreadNameTransformer() { // from class: X.0iZf
                @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IThreadNameTransformer
                public final String transform(String threadName) {
                    Intrinsics.checkNotNullParameter(threadName, "threadName");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(threadName);
                    return StringBuilderCache.release(sb);
                }
            });
            superThreadPool2.setScheduledThreadPoolMaxKeepAliveTime(repo.getLong("thread_scheduled_keep_alive_time_new", 1000L));
            int i4 = repo.getInt("buffer_size_config", 0);
            Set<String> set = C1237890iD2.LIZ;
            final AppThreadExecutor appThreadExecutor = new AppThreadExecutor(RangesKt___RangesKt.coerceAtLeast((int) (C1237890iD2.LIZJ * ((i3 & 1023) - i4)), 1), RangesKt___RangesKt.coerceAtLeast((int) (C1237890iD2.LIZJ * (((i3 >> 10) & 1023) - i4)), 1));
            if (C1252040iZr.LIZ(64)) {
                if (C1252040iZr.LIZ(256)) {
                    executor = (ThreadPoolExecutor) this.LIZIZ.getValue();
                } else {
                    executor = appThreadExecutor;
                }
                HandlerHub handlerHub = HandlerHub.INSTANCE;
                handlerHub.init(true, new UnifiedHandlerExecutorFactory(executor));
                handlerHub.initThreadReuse(repo.getBoolean("handler_thread_reuse_v2", false), C1237890iD2.LIZ);
            }
            appThreadExecutor.l = repo.getLong("thread_serious_block_ab", 0L);
            AppThreadExecutor.f8358m = appThreadExecutor;
            AppThreadExecutor.n = appThreadExecutor;
            if (i4 > 0) {
                ExecutorC1251970iZk executorC1251970iZk = new ExecutorC1251970iZk("pivotal", i4, appThreadExecutor, repo.getInt("buffer_thread_priority", 20));
                AppThreadExecutor.o = executorC1251970iZk;
                ArrayList arrayList = new ArrayList();
                if (C1252040iZr.LIZ(4096)) {
                    arrayList.add(new C1251890iZc(executorC1251970iZk));
                }
                arrayList.add(new PriorityScheduler(11, executorC1251970iZk));
                arrayList.add(new DirectScheduler(appThreadExecutor));
                superThreadPool2.setScheduler(new DispatchScheduler((Scheduler[]) arrayList.toArray(new Scheduler[0])));
            } else {
                superThreadPool2.setExecutor(appThreadExecutor);
            }
            if (C1252040iZr.LIZ(8)) {
                superThreadPool2.setEnableType(11);
            } else {
                superThreadPool2.setEnableType(i >> 3);
            }
            long j = repo.getLong("thread_dredge_interval_ab", 0L);
            if (j > 0) {
                appThreadExecutor.f = j;
                appThreadExecutor.e = new DredgeHandler(CommonDredgeHandler.INSTANCE.getHandler(), appThreadExecutor);
            }
            if (C709802j7.LIZIZ() && C1252040iZr.LIZ(2)) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iZi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC1251970iZk executorC1251970iZk2 = AppThreadExecutor.o;
                        if (executorC1251970iZk2 != null) {
                            executorC1251970iZk2.prestart(executorC1251970iZk2.f.getMaximumPoolSize());
                        }
                    }
                });
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iZj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appThreadExecutor.d.prestartAllCoreThreads();
                    }
                });
            }
            C709802j7.LIZIZ();
            SuperThreadPoolMonitor.LIZ(appThreadExecutor);
            this.LIZ = appThreadExecutor;
        }
        if (C1252040iZr.LIZ(16)) {
            SuperThreadPool.INSTANCE.setEnableThreadGroupOpt(true);
        }
        if (C1252040iZr.LIZ(32)) {
            SuperThreadPool.INSTANCE.setEnableThreadToStringOpt(true);
        }
        if (repo.getBoolean("thread_lifecycle_observer", false)) {
            SuperThreadPool.INSTANCE.setThreadLifecycleObserver(new ThreadLifecycleObserver() { // from class: X.0iFl
                @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver
                public final void onAttach(Thread attachThread, Thread delegateThread) {
                    Integer num;
                    Intrinsics.checkNotNullParameter(attachThread, "attachThread");
                    Intrinsics.checkNotNullParameter(delegateThread, "delegateThread");
                    try {
                        String threadName = attachThread.getName();
                        Intrinsics.checkNotNull(threadName);
                        Intrinsics.checkNotNullParameter(threadName, "threadName");
                        String strLIZ = C1156804Xr.LIZ(threadName);
                        HashMap<String, Integer> map = C1156804Xr.LIZIZ;
                        if (map.containsKey(strLIZ)) {
                            int threadPriority = Process.getThreadPriority(Process.myTid());
                            String strLIZ2 = C1156804Xr.LIZ(threadName);
                            if (map.containsKey(strLIZ2) && (num = map.get(strLIZ2)) != null) {
                                int iIntValue = num.intValue();
                                C1156804Xr.LIZ.put(strLIZ2, Integer.valueOf(threadPriority));
                                if (iIntValue != Integer.MAX_VALUE && threadPriority != iIntValue) {
                                    Process.setThreadPriority(iIntValue);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.SuperThreadPoolInitializerV1$initThreadPool$4", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
                        Ensure.ensureNotReachHere(th, "superThreadPool onAttach");
                    }
                }

                @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver
                public final void onDetach(Thread attachThread, Thread delegateThread) {
                    Integer numRemove;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(attachThread, "attachThread");
                    Intrinsics.checkNotNullParameter(delegateThread, "delegateThread");
                    try {
                        String threadName = attachThread.getName();
                        Intrinsics.checkNotNull(threadName);
                        Intrinsics.checkNotNullParameter(threadName, "threadName");
                        if (C1156804Xr.LIZIZ.containsKey(C1156804Xr.LIZ(threadName))) {
                            int threadPriority = Process.getThreadPriority(Process.myTid());
                            String name = attachThread.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            String strLIZ = C1156804Xr.LIZ(name);
                            HashMap<String, Integer> map = C1156804Xr.LIZ;
                            if (map.containsKey(strLIZ) && (numRemove = map.remove(strLIZ)) != null && (iIntValue = numRemove.intValue()) != Integer.MAX_VALUE && threadPriority != iIntValue) {
                                Process.setThreadPriority(iIntValue);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.SuperThreadPoolInitializerV1$initThreadPool$4", "odet4", "java/lang/Throwable", ProfileManager.VERSION);
                        Ensure.ensureNotReachHere(th, "superThreadPool onDetach");
                    }
                }
            });
        }
    }
}
