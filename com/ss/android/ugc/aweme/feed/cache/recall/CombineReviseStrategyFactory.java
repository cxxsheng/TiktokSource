package com.ss.android.ugc.aweme.feed.cache.recall;

import X.InterfaceC1022760cc3;
import X.InterfaceC1022910ccI;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.experiment.CacheNotRefreshToLiveStrategy;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CombineReviseStrategyFactory implements InterfaceC1022910ccI {
    public static final CombineReviseStrategyFactory LIZ = new CombineReviseStrategyFactory();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(487));

    public static InterfaceC1022760cc3 LIZIZ(int i, int i2) {
        List list = (List) LIZIZ.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1022760cc3 interfaceC1022760cc3LIZ = ((InterfaceC1022910ccI) it.next()).LIZ(i, i2);
                if (interfaceC1022760cc3LIZ != null) {
                    return interfaceC1022760cc3LIZ;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1022910ccI
    public final InterfaceC1022760cc3 LIZ(int i, int i2) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (i2 != 20 && !Keva.getRepo("feed_cache_refresh_switch").getBoolean("switch", true)) {
            return null;
        }
        if (i == 2002 && ((Boolean) CacheNotRefreshToLiveStrategy.LIZ.getValue()).booleanValue() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LIZIZ() && Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.LLLLIIIILLL(Boolean.FALSE, "cache_not_refresh_to_live"), Boolean.TRUE)) {
            return null;
        }
        InterfaceC1022760cc3 interfaceC1022760cc3LIZIZ = LIZIZ(i, i2);
        if (interfaceC1022760cc3LIZIZ != null) {
            return interfaceC1022760cc3LIZIZ;
        }
        if (i2 != 20) {
            return null;
        }
        return LIZIZ(1001, i2);
    }
}
