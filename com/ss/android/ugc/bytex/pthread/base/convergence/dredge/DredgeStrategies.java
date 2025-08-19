package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

/* loaded from: classes21.dex */
public final class DredgeStrategies {
    public static final DredgeStrategies INSTANCE = new DredgeStrategies();

    public final IDredgeStrategy createFusingStrategy(int i, int i2, long j, long j2, int i3, int i4) {
        return new FusingStrategy(j, j2, i2, i, i3, i4);
    }

    public final IDredgeStrategy createLooseStrategy(int i, long j, float f, int i2, int i3, int i4) {
        return new LooseStrategy(f, i2, i, j, i3, i4);
    }
}
