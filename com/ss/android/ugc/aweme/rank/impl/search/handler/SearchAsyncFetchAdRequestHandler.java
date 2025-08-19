package com.ss.android.ugc.aweme.rank.impl.search.handler;

import X.C13FO;
import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C13H0;
import X.C890640Yq3;
import Y.ACallableS68S0300000_40;
import bolts.Task;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchAsyncFetchAdRequestHandler extends C13GX<C13H0> {
    public volatile long LIZ = -1;
    public volatile long LIZIZ = -1;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(855));

    public final List<Long> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    public final void LIZIZ(C13FO c13fo, long j) {
        synchronized (LIZJ()) {
            if (LIZJ().size() >= c13fo.LJFF()) {
                LIZJ().remove(0);
            }
            LIZJ().add(Long.valueOf(j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GX
    public final void LIZ(C13GY c13gy, C13GW chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C13H0 c13h0 = (C13H0) chain.LIZ;
        C13FO c13fo = c13h0.LIZLLL;
        c13h0.LJIIL = System.currentTimeMillis();
        C13H0 c13h02 = (C13H0) chain.LIZ;
        if (c13h02.LJIIJJI) {
            long j = c13h02.LIZJ;
            long j2 = C890640Yq3.LIZIZ;
            if (j >= this.LIZIZ) {
                synchronized (LIZJ()) {
                    if (LIZJ().size() >= c13fo.LJFF()) {
                        if (j - ((Number) CollectionsKt___CollectionsKt.first((List) LIZJ())).longValue() < c13fo.LJI() * 1000) {
                            this.LIZIZ = j + (c13fo.LJ() * 1000);
                            return;
                        }
                    }
                    if (j - this.LIZ >= c13fo.LIZ() * 1000 && j - j2 >= c13fo.LIZIZ() * 1000) {
                        this.LIZ = j;
                        Lazy lazy = SearchTraceUtils.LIZ;
                        SearchTraceUtils.LIZ("start_request_async", (C13H0) chain.LIZ, "", null);
                        Task.callInBackground(new ACallableS68S0300000_40(this, chain, c13fo, 5));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        chain.LIZ(c13gy);
    }
}
