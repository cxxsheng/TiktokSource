package com.ss.android.ugc.aweme.launch;

import X.C1238790iEU;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ColdCacheLaunchHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(972));

    public static final DelayWorkManager LIZIZ() {
        return (DelayWorkManager) LIZ.getValue();
    }

    @JvmStatic
    public static final void LIZ(int i, Runnable work) {
        Intrinsics.checkNotNullParameter(work, "work");
        if (1 == i && C1238790iEU.LIZ()) {
            AtomicBoolean atomicBoolean = C1238790iEU.LJ;
            if (!atomicBoolean.get() && 0 == C1238790iEU.LIZJ) {
                if (!TextUtils.isEmpty(C1238790iEU.LIZLLL) && atomicBoolean.compareAndSet(false, true)) {
                    long jLIZ = ColdCacheLaunchOptAB.LIZ(1);
                    String str = C1238790iEU.LIZLLL;
                    Intrinsics.checkNotNull(str);
                    LIZIZ().LIZJ(Math.min(jLIZ, ColdCacheLaunchOptAB.LIZIZ(str)), work);
                    return;
                }
                if (0 == C1238790iEU.LIZJ) {
                    C1238790iEU.LIZJ = System.currentTimeMillis();
                }
            }
        }
        LIZIZ().LIZJ(ColdCacheLaunchOptAB.LIZ(i), work);
    }
}
