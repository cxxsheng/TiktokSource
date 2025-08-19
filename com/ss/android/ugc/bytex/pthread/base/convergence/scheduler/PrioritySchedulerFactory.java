package com.ss.android.ugc.bytex.pthread.base.convergence.scheduler;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeStrategies;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IResourceExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IResourceExecutorFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TypeCastException;

/* loaded from: classes21.dex */
public final class PrioritySchedulerFactory implements SchedulerFactory {
    public final IResourceExecutorFactory factory;
    public final Map<Integer, MigrateExecutor> priorityExecutorMap = new LinkedHashMap();
    public final List<Scheduler> schedulers = new ArrayList();

    public PrioritySchedulerFactory(IResourceExecutorFactory iResourceExecutorFactory) {
        this.factory = iResourceExecutorFactory;
    }

    private final void migrateTo(int i, int... iArr) {
        MigrateExecutor migrateExecutor = this.priorityExecutorMap.get(Integer.valueOf(i));
        if (migrateExecutor != null) {
            for (int i2 : iArr) {
                MigrateExecutor migrateExecutor2 = this.priorityExecutorMap.get(Integer.valueOf(i2));
                if (migrateExecutor2 != null) {
                    migrateExecutor.migrateTo(migrateExecutor2);
                }
            }
        }
    }

    public final IResourceExecutor addPriorityScheduler(int i, int i2, IDredgeStrategy iDredgeStrategy, long j, IThreadExecutePolicy iThreadExecutePolicy, BlockingQueue<Runnable> blockingQueue) {
        BlockingQueue<Runnable> linkedBlockingQueue = blockingQueue;
        IResourceExecutorFactory iResourceExecutorFactory = this.factory;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("level-");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (linkedBlockingQueue == null) {
            linkedBlockingQueue = new LinkedBlockingQueue<>();
        }
        IResourceExecutor iResourceExecutorCreate = iResourceExecutorFactory.create(strRelease, 0, i2, iDredgeStrategy, iThreadExecutePolicy, j, linkedBlockingQueue);
        this.priorityExecutorMap.put(Integer.valueOf(i), iResourceExecutorCreate);
        addScheduler(new PriorityScheduler(i, iResourceExecutorCreate));
        return iResourceExecutorCreate;
    }

    public final void addScheduler(Scheduler scheduler) {
        this.schedulers.add(scheduler);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.SchedulerFactory
    public Scheduler createScheduler() {
        migrateTo(16, 11);
        migrateTo(11, 6);
        migrateTo(6, 11, 1);
        List<Scheduler> list = this.schedulers;
        if (list == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
        }
        Object[] array = list.toArray(new Scheduler[0]);
        if (array != null) {
            return new DispatchScheduler((Scheduler[]) array);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final IResourceExecutor addPivotalScheduler(int i, long j, IThreadExecutePolicy iThreadExecutePolicy) {
        return addPriorityScheduler(11, i, DredgeStrategies.INSTANCE.createLooseStrategy(i, 50L, 1.0f, 1, 1, 10), j, iThreadExecutePolicy, null);
    }

    public final IResourceExecutor addInferiorScheduler(int i, long j, long j2, IThreadExecutePolicy iThreadExecutePolicy) {
        return addPriorityScheduler(1, i, DredgeStrategies.INSTANCE.createLooseStrategy(i, j, 0.5f, 1, 1, 10), j2, iThreadExecutePolicy, null);
    }

    public final IResourceExecutor addOrdinaryScheduler(int i, int i2, long j, IThreadExecutePolicy iThreadExecutePolicy) {
        return addPriorityScheduler(6, i, DredgeStrategies.INSTANCE.createFusingStrategy(25, i2, 50L, PageSessionHandleDelay.DEFAULT, 0, 10), j, iThreadExecutePolicy, null);
    }
}
