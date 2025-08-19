package com.bytedance.caijing.sdk.infra.base.impl.task;

import android.os.Process;
import com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CJThreadServiceDefaultImpl implements CJThreadService {
    public static final int e;
    public final TransmitThreadPoolExecutor a;
    public final TransmitThreadPoolExecutor b;
    public final TransmitThreadPoolExecutor c;
    public final CJThreadServiceDefaultImpl$executorIO$1 d;

    public static final class CJThreadFactory implements ThreadFactory {
        public final ThreadGroup a;
        public final AtomicInteger b;
        public final String c;

        static {
            new Companion(0);
        }

        public static final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public Companion() {
            }
        }

        public CJThreadFactory(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            ThreadGroup threadGroup = new ThreadGroup("CJPool");
            this.a = threadGroup;
            this.b = new AtomicInteger(1);
            threadGroup.setDaemon(false);
            threadGroup.setMaxPriority(10);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CJPool-");
            sb.append(type);
            sb.append('-');
            this.c = StringBuilderCache.release(sb);
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(final Runnable r) {
            Intrinsics.checkNotNullParameter(r, "r");
            final ThreadGroup threadGroup = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(this.b.getAndIncrement());
            final String strRelease = StringBuilderCache.release(sb);
            TransmitThread transmitThread = new TransmitThread(threadGroup, r, strRelease) { // from class: com.bytedance.caijing.sdk.infra.base.impl.task.CJThreadServiceDefaultImpl$CJThreadFactory$newThread$t$1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        Process.setThreadPriority(getPriority());
                        super.run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }
            };
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 5) {
                ThreadMethodProxy.setPriority(transmitThread, 5);
            }
            return transmitThread;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        e = Runtime.getRuntime().availableProcessors();
    }

    public CJThreadServiceDefaultImpl() {
        RejectedExecutionHandler rejectedExecutionHandler = new RejectedExecutionHandler() { // from class: com.bytedance.caijing.sdk.infra.base.impl.task.CJThreadServiceDefaultImpl$sRejectHandler$1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                this.LIZ.a.execute(runnable);
            }
        };
        int i = e;
        int i2 = i - 2;
        int iMax = Math.max(2, i2);
        int iMax2 = Math.max(2, i2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = new TransmitThreadPoolExecutor(iMax, iMax2, 30L, timeUnit, new LinkedBlockingQueue(), new CJThreadFactory("FIX"));
        this.b = new TransmitThreadPoolExecutor(Math.max(4, i - 1), Math.max(8, i * 2), 30L, timeUnit, new LinkedBlockingQueue(64), new CJThreadFactory("CPU"), rejectedExecutionHandler);
        this.c = new TransmitThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingQueue(64), new CJThreadFactory("Logic"), rejectedExecutionHandler);
        this.d = new CJThreadServiceDefaultImpl$executorIO$1(this, timeUnit, new SynchronousQueue(), new CJThreadFactory("IO"), rejectedExecutionHandler);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService
    public final void executeCPU(Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService
    public final void executeIO(Runnable runnable) {
        this.d.execute(runnable);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService
    public final void executeLogic(Runnable runnable) {
        this.c.execute(runnable);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService
    public final void removeCPU(Runnable runnable) {
        this.b.remove(runnable);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService
    public final void removeIO(Runnable runnable) {
        this.d.remove(runnable);
    }
}
