package com.bytedance.jedi.arch.internal;

import X.C0CSM;
import Y.ARunnableS148S0200000_7;
import com.bytedance.jedi.arch.JediArchPlugins;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SerialExecutor implements Executor {
    public static final C0CSM c = new Object() { // from class: X.0CSM
    };
    public static final Lazy<Executor> d = LazyKt__LazyJVMKt.lazy((SerialExecutor$Companion$WORKER$2) new Function0<Executor>() { // from class: com.bytedance.jedi.arch.internal.SerialExecutor$Companion$WORKER$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Executor invoke() {
            JediArchPlugins.INSTANCE.getClass();
            return (Executor) JediArchPlugins.LIZLLL.invoke();
        }
    });
    public static final Lazy<ThreadPoolExecutor> e = LazyKt__LazyJVMKt.lazy((SerialExecutor$Companion$UNBOUND_EXECUTOR$2) new Function0<ThreadPoolExecutor>() { // from class: com.bytedance.jedi.arch.internal.SerialExecutor$Companion$UNBOUND_EXECUTOR$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ThreadPoolExecutor invoke() {
            SerialExecutor.c.getClass();
            return new TransmitThreadPoolExecutor((Runtime.getRuntime().availableProcessors() * 2) + 1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GwF
                public static final AtomicInteger d;
                public final ThreadGroup a;
                public final AtomicInteger b = new AtomicInteger(1);
                public final String c;

                static {
                    new Object() { // from class: X.0CRN
                    };
                    d = new AtomicInteger(1);
                }

                {
                    ThreadGroup threadGroup;
                    String str;
                    SecurityManager securityManager = System.getSecurityManager();
                    if (securityManager != null) {
                        threadGroup = securityManager.getThreadGroup();
                        str = "s.threadGroup";
                    } else {
                        threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
                        str = "currentThread().threadGroup";
                    }
                    Intrinsics.checkNotNullExpressionValue(threadGroup, str);
                    this.a = threadGroup;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pool-jedi-core-");
                    sb.append(d.getAndIncrement());
                    sb.append("-thread-");
                    this.c = StringBuilderCache.release(sb);
                }

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable r) {
                    Intrinsics.checkNotNullParameter(r, "r");
                    ThreadGroup threadGroup = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c);
                    sb.append(this.b.getAndIncrement());
                    TransmitThread transmitThread = new TransmitThread(threadGroup, r, StringBuilderCache.release(sb), 0L);
                    if (transmitThread.isDaemon()) {
                        transmitThread.setDaemon(false);
                    }
                    if (transmitThread.getPriority() != 5) {
                        ThreadMethodProxy.setPriority(transmitThread, 5);
                    }
                    return transmitThread;
                }
            });
        }
    });
    public final LinkedBlockingQueue<Runnable> a = new LinkedBlockingQueue<>();
    public final AtomicReference<Runnable> b = new AtomicReference<>();

    public final synchronized void LIZ() {
        AtomicReference<Runnable> atomicReference = this.b;
        Runnable runnablePoll = this.a.poll();
        if (runnablePoll != null) {
            c.getClass();
            d.getValue().execute(runnablePoll);
        } else {
            runnablePoll = null;
        }
        atomicReference.set(runnablePoll);
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        this.a.offer(new ARunnableS148S0200000_7(r, this, 0));
        if (this.b.get() == null) {
            LIZ();
        }
    }
}
