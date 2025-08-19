package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.CommonDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IntervalDredgeAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes21.dex */
public final class ResourceExecutorFactory implements IResourceExecutorFactory {
    public static final Companion Companion = new Companion();
    public final Executor executor;

    public ResourceExecutorFactory(Executor executor) {
        this.executor = executor;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IResourceExecutorFactory
    public IResourceExecutor create(String str, int i, int i2, IDredgeStrategy iDredgeStrategy, IThreadExecutePolicy iThreadExecutePolicy, long j) {
        return create(str, i, i2, iDredgeStrategy, iThreadExecutePolicy, j, new LinkedBlockingQueue());
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IResourceExecutorFactory
    public IResourceExecutor create(String str, int i, int i2, IDredgeStrategy iDredgeStrategy, IThreadExecutePolicy iThreadExecutePolicy, long j, BlockingQueue<Runnable> blockingQueue) {
        ResourceExecutor resourceExecutor = new ResourceExecutor(this.executor, i, i2, blockingQueue, j, iThreadExecutePolicy, str);
        return iDredgeStrategy != null ? new AdaptiveExecutor(resourceExecutor, new DredgeHandler(CommonDredgeHandler.INSTANCE.getHandler(), new IntervalDredgeAbility(resourceExecutor, iDredgeStrategy))) : resourceExecutor;
    }

    public static final class Companion {
        public final IResourceExecutorFactory newIsolationFactory(String str) {
            return new ResourceExecutorFactory(new ThreadExecutor(new ExemptThreadFactory(str, false, true)));
        }

        public final IResourceExecutorFactory newConcentratedFactory(String str, long j) {
            return new ResourceExecutorFactory(new PrestartThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, j, new ExemptThreadFactory(str, false, true), new ThreadPoolExecutor.AbortPolicy()));
        }
    }
}
