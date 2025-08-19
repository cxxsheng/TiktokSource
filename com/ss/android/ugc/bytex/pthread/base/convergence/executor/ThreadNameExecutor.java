package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes14.dex */
public final class ThreadNameExecutor implements Executor {
    public final Executor defaultExecutor;
    public volatile boolean enable = true;
    public final boolean enablePriority;
    public final Executor targetExecutor;
    public final Set<String> targetSet;

    public ThreadNameExecutor(Set<String> set, boolean z, Executor executor, Executor executor2) {
        this.targetSet = set;
        this.enablePriority = z;
        this.targetExecutor = executor;
        this.defaultExecutor = executor2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(java.lang.Runnable r3) {
        /*
            r2 = this;
            boolean r0 = r2.enable
            if (r0 == 0) goto L2c
            boolean r0 = r3 instanceof com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker
            if (r0 == 0) goto L2c
            boolean r0 = r2.enablePriority
            if (r0 != 0) goto L13
            r1 = r3
            com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker r1 = (com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker) r1
            r0 = 0
            r1.setPriorityEnable(r0)
        L13:
            r0 = r3
            com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker r0 = (com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker) r0
            java.lang.Thread r0 = r0.getDelegate()
            java.lang.String r1 = r0.getName()
            java.util.Set<java.lang.String> r0 = r2.targetSet
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L2c
            java.util.concurrent.Executor r0 = r2.targetExecutor
        L28:
            r0.execute(r3)
            return
        L2c:
            java.util.concurrent.Executor r0 = r2.defaultExecutor
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadNameExecutor.execute(java.lang.Runnable):void");
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
