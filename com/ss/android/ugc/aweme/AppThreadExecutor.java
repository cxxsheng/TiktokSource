package com.ss.android.ugc.aweme;

import X.C1252130ia0;
import X.ExecutorC1251970iZk;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.AppThreadExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.CommonDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class AppThreadExecutor implements Executor, IDredgeAbility, Instrumentation {

    /* renamed from: m, reason: collision with root package name */
    public static AppThreadExecutor f8358m;
    public static IAdaptiveController n;
    public static ExecutorC1251970iZk o;
    public final int a;
    public final ExemptThreadFactory b = new ExemptThreadFactory("super-pool", false, true);
    public final AtomicInteger c = new AtomicInteger();
    public final ThreadPoolExecutor d;
    public DredgeHandler e;
    public long f;
    public long g;
    public int h;
    public final Lazy i;
    public boolean j;
    public long k;
    public long l;

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final String getName() {
        return "AppThreadExecutor";
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void updateAdaptiveRange(int i, int i2) {
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final Map<String, String> extra() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final int getMaxThreadSize() {
        return this.d.getMaximumPoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final int getThreadSize() {
        return this.d.getPoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final int getPendingSize() {
        return this.d.getQueue().size();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final int getReleaseSize() {
        return this.c.get() - getThreadSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public final int getWaiterSize() {
        return this.d.getPoolSize() - this.d.getActiveCount();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public final boolean prepare() {
        LightLinkedBlockingQueue lightLinkedBlockingQueue;
        if (this.d.getQueue().size() == 0) {
            return false;
        }
        if (((Boolean) this.i.getValue()).booleanValue()) {
            BlockingQueue<Runnable> queue = this.d.getQueue();
            if ((queue instanceof LightLinkedBlockingQueue) && (lightLinkedBlockingQueue = (LightLinkedBlockingQueue) queue) != null) {
                lightLinkedBlockingQueue.trySignalNotEmpty();
            }
        }
        this.g = this.d.getTaskCount();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc A[ORIG_RETURN, RETURN] */
    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dredge() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.AppThreadExecutor.dredge():boolean");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public final long interval(boolean z) {
        return this.f;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void updateAdaptiveInterval(long j) {
        this.f = j;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.d.execute(runnable);
        DredgeHandler dredgeHandler = this.e;
        if (dredgeHandler != null) {
            dredgeHandler.requestDredge();
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void prepareBuffer(final int i) {
        CommonDredgeHandler.INSTANCE.getHandler().post(new Runnable() { // from class: X.0iZn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iCoerceAtMost;
                int waiterSize = i - this.getWaiterSize();
                int corePoolSize = this.d.getCorePoolSize();
                if (waiterSize <= 0) {
                    return;
                }
                int i2 = 0;
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(corePoolSize - this.d.getPoolSize(), 0);
                AppThreadExecutor appThreadExecutor = this;
                int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(waiterSize, iCoerceAtLeast);
                int i3 = 0;
                while (true) {
                    if (i3 < iCoerceAtMost2) {
                        if (!appThreadExecutor.d.prestartCoreThread()) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        appThreadExecutor.getClass();
                        break;
                    }
                }
                int i4 = waiterSize - iCoerceAtLeast;
                if (i4 > 0 && (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i4, this.d.getMaximumPoolSize() - corePoolSize)) > 0) {
                    C1251980iZl.LIZ(corePoolSize + iCoerceAtMost);
                    AppThreadExecutor appThreadExecutor2 = this;
                    while (appThreadExecutor2.d.prestartCoreThread()) {
                        i2++;
                        if (i2 >= iCoerceAtMost) {
                            appThreadExecutor2.getClass();
                            return;
                        }
                    }
                }
            }
        });
    }

    public AppThreadExecutor(int i, int i2) {
        this.a = i;
        NewThreadPoolHelper newThreadPoolHelper = NewThreadPoolHelper.INSTANCE;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> blockingQueueLIZ = C1252130ia0.LIZ();
        Intrinsics.checkNotNull(blockingQueueLIZ, "null cannot be cast to non-null type java.util.concurrent.BlockingQueue<java.lang.Runnable?>");
        ThreadPoolExecutor threadPoolExecutorNewThreadPool = newThreadPoolHelper.newThreadPool(i, i2, 60L, timeUnit, blockingQueueLIZ, new ThreadFactory() { // from class: X.0iZp
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                this.a.c.incrementAndGet();
                return this.a.b.newThread(runnable);
            }
        }, new RejectedExecutionHandler() { // from class: X.0IFJ
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                throw new RuntimeException("reject handler");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
        this.d = threadPoolExecutorNewThreadPool;
        this.f = 10L;
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(378));
    }
}
