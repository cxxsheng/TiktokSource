package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class FixFusingStrategy implements IDredgeStrategy {
    public final int foldBufferSize;
    public final int fusingExpandCycle;
    public final long fusingInterval;
    public int fusingRequestCycle;
    public int fusingRequestSize;
    public long fusingRequestTime;
    public int fusingSize;
    public long interval;
    public final int maximumSize;
    public final int period;

    public FixFusingStrategy(long j, long j2, int i, int i2, int i3, int i4, int i5) {
        this.interval = j;
        this.fusingInterval = j2;
        this.fusingSize = i;
        this.foldBufferSize = i2;
        this.fusingExpandCycle = i3;
        this.maximumSize = i4;
        this.period = ~(UserPublishActiveness.INVALID_VALUE << i5);
    }

    private final boolean isBlockedInPeriod(int i) {
        return (i & this.period) != 0;
    }

    private final int processFusingRequest(int i, int i2, int i3) {
        if (this.fusingRequestTime == 0) {
            this.fusingRequestTime = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - this.fusingRequestTime >= this.fusingInterval) {
            if (this.fusingExpandCycle <= 0) {
                resetFusingRequest();
                return i;
            }
            if (this.fusingRequestCycle == 0) {
                this.fusingRequestSize = i;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(i, this.fusingRequestSize) / this.fusingExpandCycle, 1);
            int i4 = this.fusingRequestCycle + 1;
            this.fusingRequestCycle = i4;
            if (i4 >= this.fusingExpandCycle) {
                resetFusingRequest();
            }
            return iCoerceAtLeast;
        }
        return RangesKt___RangesKt.coerceAtLeast(i3 - i2, 0);
    }

    private final void resetFusingRequest() {
        this.fusingRequestTime = 0L;
        this.fusingRequestCycle = 0;
        this.fusingRequestSize = 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public long dredgeInterval(boolean z, ExecuteContext executeContext) {
        return this.interval;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int expandPoolSize(int i, int i2, int i3) {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((i2 / i) + 1, 5);
        int i4 = this.fusingSize;
        if (iCoerceAtMost + i3 >= i4) {
            iCoerceAtMost = processFusingRequest(i2, i3, i4);
        } else {
            resetFusingRequest();
        }
        return RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, this.maximumSize - i3), 0);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int foldPoolSize(int i, int i2, int i3, ExecuteContext executeContext) {
        resetFusingRequest();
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
