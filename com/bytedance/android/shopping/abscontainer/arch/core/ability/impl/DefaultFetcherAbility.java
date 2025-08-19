package com.bytedance.android.shopping.abscontainer.arch.core.ability.impl;

import X.C355810DqS;
import X.C356580Drh;
import X.InterfaceC354840Dot;
import X.InterfaceC356490DrY;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryFetcher;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DefaultFetcherAbility<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> implements InterfaceC356490DrY {
    public C356580Drh<?, ?> LIZ;
    public QueryFetcher LIZIZ;

    @Override // X.InterfaceC356490DrY
    public final void refresh() {
        QueryFetcher queryFetcher = this.LIZIZ;
        if (queryFetcher != null) {
            queryFetcher.LIZ(new ALambdaS891S0100000_7(this, 60), new ALambdaS891S0100000_7(this, 61));
        }
    }

    public final void LIZ(QueryFetcher fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        this.LIZIZ = fetcher;
    }
}
