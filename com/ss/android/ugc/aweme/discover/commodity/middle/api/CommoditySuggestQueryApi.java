package com.ss.android.ugc.aweme.discover.commodity.middle.api;

import X.C1168670gPO;
import bolts.Task;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface CommoditySuggestQueryApi {
    public static final C1168670gPO LIZ = C1168670gPO.LIZ;

    @GET("/ecom/search/suggest_query/")
    Task<String> getSuggestQueryWithRawString(@Query("business_id") String str, @Query("query") String str2, @Query("query_id") String str3, @Query("from_group_id") String str4, @Query("pd") String str5, @Query("candidate_pool") String str6, @Query("category_name") String str7, @Query("words_source") String str8, @Query("penetrate_params") String str9, @Query("cluster") String str10, @Query("request_tag_from") String str11);
}
