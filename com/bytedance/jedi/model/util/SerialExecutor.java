package com.bytedance.jedi.model.util;

import Y.ARunnableS148S0200000_7;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SerialExecutor implements Executor {
    public static final Lazy<ThreadPoolExecutor> c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(722));
    public final LinkedBlockingQueue<Runnable> a = new LinkedBlockingQueue<>();
    public final AtomicReference<Runnable> b = new AtomicReference<>();

    public final synchronized void LIZ() {
        AtomicReference<Runnable> atomicReference = this.b;
        Runnable runnablePoll = this.a.poll();
        if (runnablePoll != null) {
            c.getValue().execute(runnablePoll);
        } else {
            runnablePoll = null;
        }
        atomicReference.set(runnablePoll);
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        this.a.offer(new ARunnableS148S0200000_7(r, this, 1));
        if (this.b.get() == null) {
            LIZ();
        }
    }
}
