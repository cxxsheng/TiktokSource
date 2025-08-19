package com.ss.android.ugc.aweme.discover.commodity.middle.api;

import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface CommodityHotRankApi {
    @GET("https://ecom.ecombdapi.com/aweme/v2/ecom/search/search_growth/hotspot_rank")
    Task<String> getHotRankListWithRawString(@Query("enter_from") String str, @Query("source") String str2, @Query("request_tag_from") String str3);
}
