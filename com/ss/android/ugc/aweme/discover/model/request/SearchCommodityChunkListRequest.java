package com.ss.android.ugc.aweme.discover.model.request;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;

/* loaded from: classes20.dex */
public final class SearchCommodityChunkListRequest extends BaseSearchCommodityListRequest<ChunkDataStream<SearchCommodityAggregateResponse>> implements ISearchCommodityChunkListRequest {
    public SearchCommodityChunkListRequest(String str) {
        super(str);
    }
}
