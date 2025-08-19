package com.ss.android.ugc.aweme.discover.commodity.chunk;

import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.List;

/* loaded from: classes20.dex */
public interface ICommodityChunkListener {
    void Gc(List<SearchAggregateCommodity> list);

    void handleReplaceChunkData(SearchCommodityAggregateResponse searchCommodityAggregateResponse);

    void nN(List<SearchAggregateCommodity> list);

    void onMonitorChunk(String str, SearchCommodityAggregateResponse searchCommodityAggregateResponse, String str2);

    void onPatchChunkSuccess(SearchCommodityAggregateResponse searchCommodityAggregateResponse, String str);

    void onSendRequest();

    void onStartPreLoadFilterView();
}
