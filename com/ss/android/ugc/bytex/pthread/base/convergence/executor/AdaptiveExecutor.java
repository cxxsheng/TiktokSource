package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeHandler;

/* loaded from: classes21.dex */
public final class AdaptiveExecutor implements IAdaptiveController, IResourceExecutor {
    public final IDredgeHandler dredgeHandler;
    public final IResourceExecutor resourceExecutor;

    public AdaptiveExecutor(IResourceExecutor iResourceExecutor, IDredgeHandler iDredgeHandler) {
        this.resourceExecutor = iResourceExecutor;
        this.dredgeHandler = iDredgeHandler;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void accepting(MigrateExecutor migrateExecutor) {
        this.resourceExecutor.accepting(migrateExecutor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.resourceExecutor.execute(runnable);
        this.dredgeHandler.requestDredge();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider
    public Instrumentation getInstrumentation() {
        return this.resourceExecutor.getInstrumentation();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void migrateTo(MigrateExecutor migrateExecutor) {
        this.resourceExecutor.migrateTo(migrateExecutor);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public Runnable nextMigrant() {
        return this.resourceExecutor.nextMigrant();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.MigrateExecutor
    public void notifyMigrated() {
        this.resourceExecutor.notifyMigrated();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void prepareBuffer(int i) {
        this.dredgeHandler.prepareBuffer(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public void prestart(int i) {
        this.resourceExecutor.prestart(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveInterval(long j) {
        this.dredgeHandler.updateAdaptiveInterval(j);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveRange(int i, int i2) {
        this.dredgeHandler.updateAdaptiveRange(i, i2);
    }
}
