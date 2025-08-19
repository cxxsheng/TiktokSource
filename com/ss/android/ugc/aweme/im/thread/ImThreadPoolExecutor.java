package com.ss.android.ugc.aweme.im.thread;

import X.C1738060vDl;
import X.C1738070vDm;
import X.C470940ISb;
import X.RejectedExecutionHandlerC1750520vXr;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes29.dex */
public final class ImThreadPoolExecutor extends TransmitThreadPoolExecutor {
    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.execute(runnable);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (C470940ISb.LIZ()) {
            C1738070vDm c1738070vDm = C1738060vDl.LIZ;
            c1738070vDm.LIZ = ((c1738070vDm.LIZ * c1738070vDm.LIZJ) + jCurrentTimeMillis2) / (r6 + 1);
            c1738070vDm.LIZIZ = Math.max(c1738070vDm.LIZIZ, jCurrentTimeMillis2);
            C1738060vDl.LIZ.LIZJ++;
        }
    }

    public ImThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandlerC1750520vXr rejectedExecutionHandlerC1750520vXr) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandlerC1750520vXr);
    }
}
