package com.ss.android.ugc.aweme.aggregation;

import X.InterfaceC8240033r;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aggregation.service.FeedAggregationServiceImpl;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAggregationService implements IFeedAggregationService {
    public static final FeedAggregationService INSTANCE = new FeedAggregationService();
    public final /* synthetic */ IFeedAggregationService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.aggregation.IFeedAggregationService
    public Pair<Object, Object> getAggregatedListHolderExtend(InterfaceC8240033r params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.$$delegate_0.getAggregatedListHolderExtend(params);
    }

    public FeedAggregationService() {
        IFeedAggregationService iFeedAggregationServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAggregationService.class, false);
        if (serviceFromMap != null) {
            iFeedAggregationServiceLIZ = (IFeedAggregationService) serviceFromMap;
        } else {
            iFeedAggregationServiceLIZ = FeedAggregationServiceImpl.LIZ();
        }
        this.$$delegate_0 = iFeedAggregationServiceLIZ;
    }
}
