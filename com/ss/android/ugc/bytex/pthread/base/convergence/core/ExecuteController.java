package com.ss.android.ugc.bytex.pthread.base.convergence.core;

import android.os.Process;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.ConcurrencyController;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes21.dex */
public final class ExecuteController implements ConcurrencyController {
    public static final ExecuteController INSTANCE = new ExecuteController();
    public static final AtomicLong scatterIntervalNs = new AtomicLong();
    public static final AtomicLong scatterDeadline = new AtomicLong();
    public static final AtomicInteger executePriority = new AtomicInteger(UserPublishActiveness.INVALID_VALUE);
    public static final AtomicLong priorityDeadline = new AtomicLong();

    private final long deadline(long j) {
        if (j <= 0) {
            return 0L;
        }
        return SystemClock.uptimeMillis() + j;
    }

    public final boolean adjustThreadPriority() throws SecurityException, IllegalArgumentException {
        AtomicInteger atomicInteger = executePriority;
        int i = atomicInteger.get();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        AtomicLong atomicLong = priorityDeadline;
        long j = atomicLong.get();
        if (j <= 0 || SystemClock.uptimeMillis() <= j) {
            SuperThreadPool.INSTANCE.getEnableLog();
            Process.setThreadPriority(i);
            return true;
        }
        atomicLong.compareAndSet(j, 0L);
        atomicInteger.compareAndSet(i, UserPublishActiveness.INVALID_VALUE);
        return false;
    }

    public final void executePark() {
        AtomicLong atomicLong = scatterIntervalNs;
        long j = atomicLong.get();
        if (j <= 0) {
            return;
        }
        AtomicLong atomicLong2 = scatterDeadline;
        long j2 = atomicLong2.get();
        if (j2 <= 0 || SystemClock.uptimeMillis() <= j2) {
            SuperThreadPool.INSTANCE.getEnableLog();
            LockSupport.parkNanos(this, j);
        } else {
            atomicLong2.compareAndSet(j2, 0L);
            atomicLong.compareAndSet(j, 0L);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.ConcurrencyController
    public void setDefaultPriority(int i, long j) {
        priorityDeadline.set(deadline(j));
        executePriority.set(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.ConcurrencyController
    public void setScatterInterval(long j, long j2) {
        scatterDeadline.set(deadline(j2));
        scatterIntervalNs.set(TimeUnit.MILLISECONDS.toNanos(j));
    }
}
