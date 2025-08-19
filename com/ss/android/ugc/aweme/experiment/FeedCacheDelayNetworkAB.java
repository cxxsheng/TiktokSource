package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_cache_delay_network_ab")
/* loaded from: classes21.dex */
public final class FeedCacheDelayNetworkAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(649));
    public static final Object LIZIZ = new Object();
    public static volatile int LIZJ;

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }

    public static void LIZIZ() {
        BootFeedRequestBlockExp.LIZIZ();
        if (LIZ() <= 0) {
            return;
        }
        synchronized (LIZIZ) {
            if (LIZJ == 0) {
                LIZJ = 1;
            }
        }
    }

    public static void LIZJ() {
        if (LIZ() > 0 && LIZJ != 3) {
            Object obj = LIZIZ;
            synchronized (obj) {
                LIZJ = 3;
                obj.notifyAll();
            }
        }
    }
}
