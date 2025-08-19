package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

/* loaded from: classes21.dex */
public interface IDredgeStrategy {
    long dredgeInterval(boolean z, ExecuteContext executeContext);

    int expandPoolSize(int i, int i2, int i3);

    int foldPoolSize(int i, int i2, int i3, ExecuteContext executeContext);

    boolean isContinueDredge(int i, int i2, int i3);

    int onPoolSizeConfigChange(int i, int i2, ExecuteContext executeContext);

    int prepareBuffer(int i, ExecuteContext executeContext);

    void updateAdaptiveInterval(long j);
}
