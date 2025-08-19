package com.ss.android.ugc.aweme.rank.impl.search.handler;

import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C13H0;
import X.C890590Ypy;
import Y.ACallableS68S0300000_40;
import bolts.Task;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchFeedDataPrepareHandler extends C13GX<C13H0> {
    public final IRankDepend<C890590Ypy, double[]> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(817));

    public SearchFeedDataPrepareHandler(IRankDepend<C890590Ypy, double[]> iRankDepend) {
        this.LIZ = iRankDepend;
    }

    @Override // X.C13GX
    public final void LIZ(C13GY c13gy, C13GW chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Task.callInBackground(new ACallableS68S0300000_40(this, c13gy, chain, 6));
    }
}
