package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ResourceExecutor implements ExpandablePool, IResourceExecutor {
    public final IThreadExecutePolicy executePolicy;
    public final Executor executor;
    public long keepAliveTime;
    public volatile int maxThreadSize;
    public volatile int minThreadSize;
    public final BlockingQueue<Runnable> queue;
    public final String threadPrefix;
    public final AtomicInteger cts = new AtomicInteger();
    public final AtomicLong consumeCount = new AtomicLong();
    public final AtomicInteger createThreadCount = new AtomicInteger();
    public final AtomicInteger waiterCount = new AtomicInteger();
    public final AtomicInteger pendingCount = new AtomicInteger();
    public final AtomicInteger migrateCount = new AtomicInteger();
    public final CopyOnWriteArrayList<MigrateExecutor> migrateExecutors = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<MigrateExecutor> affiliatedExecutors = new CopyOnWriteArrayList<>();

    public static final class InterruptRunnable extends NothingRunnable {
        public static volatile int expectThreadCount;
        public static final InterruptRunnable INSTANCE = new InterruptRunnable();
        public static final AtomicBoolean running = new AtomicBoolean();

        public final int getExpectThreadCount() {
            return expectThreadCount;
        }

        public final boolean lock() {
            return running.compareAndSet(false, true);
        }

        public final void setExpectThreadCount(int i) {
            expectThreadCount = i;
        }

        public final void unlock() {
            running.set(false);
        }
    }

    public static final class Notifier extends NothingRunnable {
        public static final Notifier INSTANCE = new Notifier();
    }

    public static final class RuntimeInstrumentation implements Instrumentation {
        public final ResourceExecutor executor;

        public RuntimeInstrumentation(ResourceExecutor resourceExecutor) {
            this.executor = resourceExecutor;
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public Map<String, String> extra() {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("consume", String.valueOf(this.executor.getConsumeCount())), TuplesKt.to("queueSize: ", String.valueOf(this.executor.queue.size())), TuplesKt.to("migrateCount", String.valueOf(this.executor.migrateCount.get())));
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public int getMaxThreadSize() {
            return this.executor.maxThreadSize;
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public String getName() {
            String str = this.executor.threadPrefix;
            return str == null ? "null" : str;
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public int getPendingSize() {
            return this.executor.pendingCount.get();
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public int getReleaseSize() {
            return this.executor.createThreadCount.get() - this.executor.getPoolSize();
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public int getThreadSize() {
            return this.executor.getPoolSize();
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
        public int getWaiterSize() {
            return this.executor.waiterCount.get();
        }
    }

    public final class Worker implements Runnable {
        public Worker() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
        
            if (r9 == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
        
            r11.this$0.pendingCount.decrementAndGet();
            r11.this$0.consumeCount.incrementAndGet();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
        
            r11.this$0.migrateCount.incrementAndGet();
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
        
            r1.run();
         */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.executor.ResourceExecutor.Worker.run():void");
        }
    }

    public ResourceExecutor(Executor executor, int i, int i2, BlockingQueue<Runnable> blockingQueue, long j, IThreadExecutePolicy iThreadExecutePolicy, String str) {
        this.executor = executor;
        this.queue = blockingQueue;
        this.keepAliveTime = j;
        this.executePolicy = iThreadExecutePolicy;
        this.threadPrefix = str;
        this.maxThreadSize = i2;
        this.minThreadSize = i;
    }

    private final boolean addWorker(boolean z) {
        int i = this.cts.get();
        int i2 = this.maxThreadSize;
        while (i < i2) {
            if (!z && this.queue.isEmpty()) {
                return false;
            }
            if (this.cts.compareAndSet(i, i + 1)) {
                this.executor.execute(new Worker());
                return true;
            }
            i = this.cts.get();
        }
        return false;
    }

    public static /* synthetic */ boolean addWorker$default(ResourceExecutor resourceExecutor, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return resourceExecutor.addWorker(z);
    }

    private final Runnable blockingTake(Function0<? extends Runnable> function0) {
        Runnable runnablePoll;
        if ((!this.queue.isEmpty()) && (runnablePoll = this.queue.poll()) != null) {
            return runnablePoll;
        }
        try {
            try {
                this.waiterCount.incrementAndGet();
                return function0.invoke();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.exe.ResourceExecutor", "blockingTake", "java/lang/InterruptedException", ProfileManager.VERSION);
                InlineMarker.finallyStart(1);
                this.waiterCount.decrementAndGet();
                InlineMarker.finallyEnd(1);
                return null;
            }
        } finally {
            InlineMarker.finallyStart(1);
            this.waiterCount.decrementAndGet();
            InlineMarker.finallyEnd(1);
        }
    }

    private final void interruptIdle(int i) {
        InterruptRunnable.INSTANCE.setExpectThreadCount(i);
        tryInterruptWaiter$default(this, 0, 1, null);
    }

    private final boolean isMainTaskPending() {
        return this.pendingCount.get() > 0;
    }

    private final void tryInterruptWaiter(int i) {
        if (!this.queue.isEmpty() || i <= this.minThreadSize || this.cts.get() <= i || this.waiterCount.get() <= 0) {
            return;
        }
        InterruptRunnable interruptRunnable = InterruptRunnable.INSTANCE;
        if (interruptRunnable.lock()) {
            this.queue.offer(interruptRunnable);
        }
    }

    public static /* synthetic */ void tryInterruptWaiter$default(ResourceExecutor resourceExecutor, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = InterruptRunnable.INSTANCE.getExpectThreadCount();
        }
        resourceExecutor.tryInterruptWaiter(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void accepting(MigrateExecutor migrateExecutor) {
        this.migrateExecutors.add(migrateExecutor);
    }

    public final boolean decrementWorker() {
        int i;
        int i2 = this.minThreadSize;
        do {
            i = this.cts.get();
            if (i <= i2) {
                return false;
            }
        } while (!this.cts.compareAndSet(i, i - 1));
        return true;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            this.pendingCount.incrementAndGet();
            this.queue.offer(runnable);
        }
        if (!addWorker$default(this, false, 1, null) && this.waiterCount.get() == 0 && isMainTaskPending() && (!this.affiliatedExecutors.isEmpty()) && !ThreadUtils.isMainThread()) {
            Iterator<MigrateExecutor> it = this.affiliatedExecutors.iterator();
            while (it.hasNext()) {
                it.next().notifyMigrated();
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public long getConsumeCount() {
        return this.consumeCount.get();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider
    public Instrumentation getInstrumentation() {
        return new RuntimeInstrumentation(this);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getMaxPoolSize() {
        return this.maxThreadSize;
    }

    public final int getMinPoolSize() {
        return this.minThreadSize;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getPendingCount() {
        return this.pendingCount.get();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getPoolSize() {
        return this.cts.get();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getWaiterCount() {
        return this.waiterCount.get();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void migrateTo(MigrateExecutor migrateExecutor) {
        migrateExecutor.accepting(this);
        this.affiliatedExecutors.add(migrateExecutor);
    }

    public final Runnable next() {
        Runnable runnablePoll;
        Runnable runnablePoll2;
        int i = this.cts.get();
        if (i > this.maxThreadSize) {
            return null;
        }
        if (i <= this.minThreadSize) {
            if ((!this.queue.isEmpty()) && (runnablePoll2 = this.queue.poll()) != null) {
                return runnablePoll2;
            }
            try {
                this.waiterCount.incrementAndGet();
                return this.queue.take();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.exe.ResourceExecutor", "nex", "java/lang/InterruptedException", ProfileManager.VERSION);
                return null;
            } finally {
            }
        }
        long j = this.keepAliveTime;
        if (j <= 0) {
            return this.queue.poll();
        }
        if ((!this.queue.isEmpty()) && (runnablePoll = this.queue.poll()) != null) {
            return runnablePoll;
        }
        try {
            this.waiterCount.incrementAndGet();
            return this.queue.poll(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.byt9.pt.ba.convergence.exe.ResourceExecutor", "nex", "java/lang/InterruptedException", ProfileManager.VERSION);
            return null;
        } finally {
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public Runnable nextMigrant() {
        Runnable runnablePoll;
        if (!isMainTaskPending() || (runnablePoll = this.queue.poll()) == null) {
            return null;
        }
        if (Intrinsics.areEqual(runnablePoll, InterruptRunnable.INSTANCE)) {
            tryInterruptWaiter$default(this, 0, 1, null);
            return null;
        }
        if (Intrinsics.areEqual(runnablePoll, Notifier.INSTANCE)) {
            return null;
        }
        this.pendingCount.decrementAndGet();
        this.consumeCount.incrementAndGet();
        return runnablePoll;
    }

    public final Runnable nextMigrateRunnable() {
        if (isMainTaskPending() || this.migrateExecutors.isEmpty()) {
            return null;
        }
        Iterator<MigrateExecutor> it = this.migrateExecutors.iterator();
        while (it.hasNext()) {
            Runnable runnableNextMigrant = it.next().nextMigrant();
            if (runnableNextMigrant != null) {
                return runnableNextMigrant;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void notifyMigrated() {
        if (isMainTaskPending() || this.waiterCount.get() <= this.queue.size()) {
            return;
        }
        this.queue.offer(Notifier.INSTANCE);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public void prestart(int i) {
        Executor executor = this.executor;
        if (executor instanceof PrestartableExecutor) {
            ((PrestartableExecutor) executor).prestart(i);
        }
        for (int i2 = 0; i2 < i && addWorker(true); i2++) {
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.ExpandablePool
    public void setMaxPoolSize(int i) {
        int i2 = i - this.maxThreadSize;
        this.maxThreadSize = i;
        if (i2 <= 0) {
            interruptIdle(i);
            return;
        }
        int i3 = 0;
        do {
            addWorker$default(this, false, 1, null);
            i3++;
        } while (i3 < i2);
    }

    public final void setMinPoolSize(int i) {
        if (i > 0 && this.keepAliveTime == 0) {
            throw new IllegalArgumentException("keepAliveTime must not be 0 when minPoolSize > 0");
        }
        int i2 = this.minThreadSize - i;
        this.minThreadSize = i;
        int i3 = this.cts.get();
        if (i2 > 0) {
            interruptIdle(i);
            return;
        }
        if (i > i3) {
            int i4 = i - i3;
            for (int i5 = 0; i5 < i4; i5++) {
                addWorker$default(this, false, 1, null);
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.ExpandablePool
    public void signalNotEmpty() {
        BlockingQueue<Runnable> blockingQueue = this.queue;
        if (blockingQueue instanceof LightLinkedBlockingQueue) {
            ((LightLinkedBlockingQueue) blockingQueue).trySignalNotEmpty();
        }
    }
}
