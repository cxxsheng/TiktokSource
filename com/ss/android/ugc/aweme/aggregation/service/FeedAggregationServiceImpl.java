package com.ss.android.ugc.aweme.aggregation.service;

import X.InterfaceC8240033r;
import com.ss.android.ugc.aweme.aggregation.IFeedAggregationService;
import com.ss.android.ugc.aweme.aggregation.viewholder.extend.AggregatedListHolderExtend;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAggregationServiceImpl implements IFeedAggregationService {
    public static volatile FeedAggregationServiceImpl LIZ;

    public static FeedAggregationServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FeedAggregationServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedAggregationServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.IFeedAggregationService
    public final Pair<Object, Object> getAggregatedListHolderExtend(InterfaceC8240033r params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof VideoViewHolderProducerParams)) {
            return TuplesKt.to(null, null);
        }
        AggregatedListHolderExtend aggregatedListHolderExtend = new AggregatedListHolderExtend((VideoViewHolderProducerParams) params);
        return TuplesKt.to(aggregatedListHolderExtend, aggregatedListHolderExtend.c);
    }
}
