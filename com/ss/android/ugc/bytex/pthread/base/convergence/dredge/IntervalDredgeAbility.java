package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ExpandablePool;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class IntervalDredgeAbility implements IDredgeAbility {
    public int blockFlag;
    public final boolean enableProcessBufferSize;
    public final ExpandablePool executor;
    public long expectConsumeCount;
    public final IDredgeStrategy strategy;

    public IntervalDredgeAbility(ExpandablePool expandablePool, IDredgeStrategy iDredgeStrategy) {
        this.executor = expandablePool;
        this.strategy = iDredgeStrategy;
        this.enableProcessBufferSize = iDredgeStrategy instanceof FixFusingStrategy;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public boolean dredge() {
        ExpandablePool expandablePool;
        int i;
        int pendingCount = this.executor.getPendingCount();
        if (pendingCount > 0) {
            this.executor.signalNotEmpty();
        }
        long consumeCount = this.executor.getConsumeCount();
        long j = this.expectConsumeCount;
        int i2 = consumeCount < j ? 1 : 0;
        int i3 = (this.blockFlag << 1) + i2;
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j - consumeCount, 0L);
        int poolSize = this.executor.getPoolSize();
        int maxPoolSize = this.executor.getMaxPoolSize();
        if (i2 != 0) {
            int iExpandPoolSize = this.strategy.expandPoolSize(poolSize, (int) jCoerceAtLeast, maxPoolSize) - (this.enableProcessBufferSize ? this.executor.getWaiterCount() + (maxPoolSize - poolSize) : 0);
            if (iExpandPoolSize > 0) {
                expandablePool = this.executor;
                i = iExpandPoolSize + maxPoolSize;
                expandablePool.setMaxPoolSize(i);
            }
        } else {
            int iFoldPoolSize = this.strategy.foldPoolSize(i3, poolSize, maxPoolSize, this.executor);
            if (iFoldPoolSize > 0) {
                expandablePool = this.executor;
                i = maxPoolSize - iFoldPoolSize;
                expandablePool.setMaxPoolSize(i);
            }
        }
        this.blockFlag = i3;
        this.expectConsumeCount = consumeCount + pendingCount;
        return this.strategy.isContinueDredge(i3, poolSize, maxPoolSize);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public long interval(boolean z) {
        return this.strategy.dredgeInterval(z, this.executor);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility
    public boolean prepare() {
        int pendingCount = this.executor.getPendingCount();
        if (pendingCount == 0 || this.executor.getPoolSize() + pendingCount < this.executor.getMaxPoolSize()) {
            return false;
        }
        this.executor.signalNotEmpty();
        this.expectConsumeCount = this.executor.getConsumeCount() + this.executor.getPendingCount();
        return true;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void prepareBuffer(int i) {
        int iPrepareBuffer;
        int waiterCount = i - this.executor.getWaiterCount();
        if (waiterCount <= 0) {
            return;
        }
        int maxPoolSize = this.executor.getMaxPoolSize() - this.executor.getPoolSize();
        this.executor.prestart(RangesKt___RangesKt.coerceAtMost(waiterCount, maxPoolSize));
        int i2 = waiterCount - maxPoolSize;
        if (i2 > 0 && (iPrepareBuffer = this.strategy.prepareBuffer(i2, this.executor)) > 0) {
            ExpandablePool expandablePool = this.executor;
            expandablePool.setMaxPoolSize(expandablePool.getMaxPoolSize() + iPrepareBuffer);
            this.executor.prestart(iPrepareBuffer);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveInterval(long j) {
        this.strategy.updateAdaptiveInterval(j);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveRange(int i, int i2) {
        int iOnPoolSizeConfigChange = this.strategy.onPoolSizeConfigChange(i, i2, this.executor);
        if (iOnPoolSizeConfigChange > 0) {
            this.executor.setMaxPoolSize(iOnPoolSizeConfigChange);
        }
    }
}
