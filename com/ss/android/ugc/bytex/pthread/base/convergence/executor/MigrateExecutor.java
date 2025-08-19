package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

/* loaded from: classes21.dex */
public interface MigrateExecutor {
    void accepting(MigrateExecutor migrateExecutor);

    void migrateTo(MigrateExecutor migrateExecutor);

    Runnable nextMigrant();

    void notifyMigrated();
}
