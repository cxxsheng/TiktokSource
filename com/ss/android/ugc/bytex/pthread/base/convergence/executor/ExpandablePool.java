package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext;

/* loaded from: classes21.dex */
public interface ExpandablePool extends ExecuteContext, PrestartableExecutor {
    void setMaxPoolSize(int i);

    void signalNotEmpty();
}
