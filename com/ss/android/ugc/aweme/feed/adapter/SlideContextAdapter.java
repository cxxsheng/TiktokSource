package com.ss.android.ugc.aweme.feed.adapter;

import com.ss.android.ugc.aweme.preload.ChainStatus;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SlideContextAdapter extends BaseViewHolderContextAdapter {
    public final Function1<Integer, ChainStatus> LIZJ;
    public final Function1<Integer, ChainStatus> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideContextAdapter(AbstractFeedAdapter feedAdapter) {
        super(feedAdapter);
        Intrinsics.checkNotNullParameter(feedAdapter, "feedAdapter");
        this.LIZJ = new ALambdaS514S0200000_41(feedAdapter, this, 5);
        this.LIZLLL = new ALambdaS514S0200000_41(this, feedAdapter, 4);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseViewHolderContextAdapter
    public final void LJI(Map<ILoaderType, Function1<Integer, ChainStatus>> interceptorMap) {
        Intrinsics.checkNotNullParameter(interceptorMap, "interceptorMap");
        interceptorMap.put(ILoaderType.VIEW, this.LIZJ);
        interceptorMap.put(ILoaderType.VIEW_HOLDER, this.LIZLLL);
    }
}
