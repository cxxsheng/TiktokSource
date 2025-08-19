package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class LooseStrategy implements IDredgeStrategy {
    public final int decreaseFold;
    public final float expandFactor;
    public int expectCount;
    public final int expectMaxFoldCycle;
    public int foldCycle;
    public long interval;
    public final int period;

    public LooseStrategy(float f, int i, int i2, long j, int i3, int i4) {
        this.expandFactor = f;
        this.decreaseFold = i;
        this.expectCount = i2;
        this.interval = j;
        this.expectMaxFoldCycle = i3;
        this.period = ~(UserPublishActiveness.INVALID_VALUE << i4);
    }

    private final void onBlockedInPeriod(int i, Function0<Unit> function0) {
        if ((i & this.period) != 0) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public long dredgeInterval(boolean z, ExecuteContext executeContext) {
        return this.interval;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int expandPoolSize(int i, int i2, int i3) {
        return RangesKt___RangesKt.coerceAtLeast((MathKt__MathJVMKt.roundToInt(i2 * this.expandFactor) + i) - i3, 0);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int foldPoolSize(int i, int i2, int i3, ExecuteContext executeContext) {
        if ((i & this.period) == 0 && i2 > this.expectCount && executeContext.getWaiterCount() > 10) {
            return this.decreaseFold;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public boolean isContinueDredge(int i, int i2, int i3) {
        if ((i & this.period) != 0) {
            return true;
        }
        if (i3 <= this.expectCount || this.foldCycle >= this.expectMaxFoldCycle) {
            this.foldCycle = 0;
            return false;
        }
        this.foldCycle++;
        return true;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int onPoolSizeConfigChange(int i, int i2, ExecuteContext executeContext) {
        this.expectCount = i;
        return 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public int prepareBuffer(int i, ExecuteContext executeContext) {
        return i;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy
    public void updateAdaptiveInterval(long j) {
        this.interval = j;
    }
}
