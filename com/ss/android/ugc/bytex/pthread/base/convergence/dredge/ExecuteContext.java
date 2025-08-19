package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

/* loaded from: classes21.dex */
public interface ExecuteContext {
    long getConsumeCount();

    int getMaxPoolSize();

    int getPendingCount();

    int getPoolSize();

    int getWaiterCount();
}
