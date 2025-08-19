package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class FusingStrategy implements IDredgeStrategy {
    public final int foldBufferSize;
    public final int fusingExpandCycle;
    public final long fusingInterval;
    public long fusingRequestTime;
    public int fusingSize;
    public long interval;
    public final int period;

    public FusingStrategy(long j, long j2, int i, int i2, int i3, int i4) {
        this.interval = j;
        this.fusingInterval = j2;
        this.fusingSize = i;
        this.foldBufferSize = i2;
        this.fusingExpandCycle = i3;
        this.period = ~(UserPublishActiveness.INVALID_VALUE << i4);
    }

    private final boolean isBlockedInPeriod(int i) {
        return (i & this.period) != 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public long dredgeInterval(boolean z, ExecuteContext executeContext) {
        return this.interval;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int expandPoolSize(int i, int i2, int i3) {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((i2 / i) + 1, 5) + i;
        if (iCoerceAtMost <= i3) {
            return 0;
        }
        if (iCoerceAtMost >= this.fusingSize) {
            if (this.fusingRequestTime == 0) {
                this.fusingRequestTime = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.fusingRequestTime >= this.fusingInterval) {
                int i4 = this.fusingExpandCycle;
                if (i4 > 0) {
                    return RangesKt___RangesKt.coerceAtLeast(i2 / i4, 1);
                }
                this.fusingRequestTime = 0L;
                return i2;
            }
            iCoerceAtMost = this.fusingSize;
        } else {
            this.fusingRequestTime = 0L;
        }
        return RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost - i3, 0);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int foldPoolSize(int i, int i2, int i3, ExecuteContext executeContext) {
        this.fusingRequestTime = 0L;
        return (!isBlockedInPeriod(i) && this.foldBufferSize > 0 && executeContext.getWaiterCount() > this.foldBufferSize) ? 1 : 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public boolean isContinueDredge(int i, int i2, int i3) {
        return isBlockedInPeriod(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int onPoolSizeConfigChange(int i, int i2, ExecuteContext executeContext) {
        this.fusingSize = i2;
        return executeContext.getPoolSize() > i2 ? i2 : i;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int prepareBuffer(int i, ExecuteContext executeContext) {
        int maxPoolSize = executeContext.getMaxPoolSize();
        return RangesKt___RangesKt.coerceAtMost(i + maxPoolSize, this.fusingSize) - maxPoolSize;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public void updateAdaptiveInterval(long j) {
        this.interval = j;
    }
}
