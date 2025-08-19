package com.ss.android.ugc.aweme.feed.adapter;

import com.ss.android.ugc.aweme.preload.ChainStatus;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LaunchContextAdapter extends BaseViewHolderContextAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchContextAdapter(AbstractFeedAdapter feedAdapter) {
        super(feedAdapter);
        Intrinsics.checkNotNullParameter(feedAdapter, "feedAdapter");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseViewHolderContextAdapter
    public final void LJI(Map<ILoaderType, Function1<Integer, ChainStatus>> interceptorMap) {
        Intrinsics.checkNotNullParameter(interceptorMap, "interceptorMap");
        interceptorMap.put(ILoaderType.VIEW_HOLDER, new ALambdaS925S0100000_41(this, 32));
    }
}
