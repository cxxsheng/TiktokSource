package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes21.dex */
public interface IResourceExecutorFactory {
    IResourceExecutor create(String str, int i, int i2, IDredgeStrategy iDredgeStrategy, IThreadExecutePolicy iThreadExecutePolicy, long j);

    IResourceExecutor create(String str, int i, int i2, IDredgeStrategy iDredgeStrategy, IThreadExecutePolicy iThreadExecutePolicy, long j, BlockingQueue<Runnable> blockingQueue);
}
