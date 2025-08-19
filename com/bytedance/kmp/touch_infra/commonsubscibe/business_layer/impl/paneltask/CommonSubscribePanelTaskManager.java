package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask;

import X.C0F81;
import X.C0FVC;
import X.C1F8P;
import X.C389570F9c;
import X.C389590F9e;
import X.C389610F9g;
import X.RunnableC389650F9k;
import Y.AObjectS17S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelTaskManager {
    public static CommonSubscribePanelTask LIZ;
    public static Deferred LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(12));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(13));
    public static final RunnableC389650F9k LJ = new RunnableC389650F9k();

    static {
        new Object() { // from class: X.0F9u
        };
        new Object() { // from class: X.0F9w
        };
    }

    public static void LIZLLL(C389610F9g panelConfig) {
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start task , panelConfig: ");
        sb.append(panelConfig);
        C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        if (panelConfig.LJFF == null) {
            panelConfig.LJFF = Long.valueOf(C1F8P.LIZ().LIZIZ());
        }
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) LIZLLL.getValue(), null, null, new CommonSubscribePanelTaskManager$startTask$1(panelConfig, null), 3, null);
    }

    public static void LIZ(String popId, C389590F9e cancelParams) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(cancelParams, "cancelParams");
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) LIZLLL.getValue(), null, null, new CommonSubscribePanelTaskManager$cancelTask$1(popId, cancelParams, null), 3, null);
    }

    public static Deferred LIZJ(long j, C0FVC r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return BuildersKt__Builders_commonKt.async$default((CoroutineScope) LIZLLL.getValue(), null, null, new CommonSubscribePanelTaskManager$postDelayed$1(j, r, null), 3, null);
    }

    public static void LIZIZ(int i, String str, C389610F9g c389610F9g) {
        long jLongValue;
        Long l = c389610F9g.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C389570F9c.LIZIZ(-1, C1F8P.LIZ().LIZIZ() - jLongValue, i, str, c389610F9g.LIZ, c389610F9g.LIZIZ);
    }
}
