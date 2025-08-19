package com.ss.android.ugc.aweme.dpf;

import X.C1ECV;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

/* loaded from: classes46.dex */
public final class FrameworkPerflockBoosterImpl implements IFrameworkPerflockBooster {
    public static volatile FrameworkPerflockBoosterImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(84));

    public static FrameworkPerflockBoosterImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FrameworkPerflockBoosterImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FrameworkPerflockBoosterImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.dpf.IFrameworkPerflockBooster
    public final void LIZ(int i) {
        C1ECV c1ecv = (C1ECV) this.LIZ.getValue();
        if (c1ecv != null && c1ecv.LIZ && i > 0 && 1 != 0) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, i);
        }
    }
}
