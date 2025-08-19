package com.ss.android.ugc.aweme.discover.commodity.middle.api;

import X.C1168660gPN;
import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface CommodityCategoryQueryApi {
    public static final C1168660gPN LIZ = C1168660gPN.LIZ;

    @GET("/ecom/search/suggest_query/")
    Task<String> getCategoryQueryWithRawString(@Query("business_id") String str, @Query("query") String str2, @Query("query_id") String str3, @Query("from_group_id") String str4, @Query("count") int i, @Query("penetrate_params") String str5, @Query("cluster") String str6, @Query("request_tag_from") String str7);
}
