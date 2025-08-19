package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes20.dex */
public interface SearchPredictApi {
    @FormUrlEncoded
    @POST("/aweme/v2/search/multi/query/prefetch/ack/")
    Task<Object> searchHubblePredictAckV2(@Field("prefetch_id") String str, @Field("prefetch_result") String str2, @Field("search_source") String str3, @Field("cancel_reason") String str4, @Field("ack_delay") long j);

    @FormUrlEncoded
    @POST("/aweme/v2/search/poi/prefetch/ack/")
    Task<Object> searchPoiPredictAckV2(@Field("prefetch_id") String str, @Field("prefetch_result") String str2, @Field("search_source") String str3, @Field("cancel_reason") String str4, @Field("ack_delay") long j);

    @FormUrlEncoded
    @POST("/aweme/v2/search/general/prefetch/ack/")
    Task<Object> searchPredictAckV2(@Field("prefetch_id") String str, @Field("prefetch_result") String str2, @Field("search_source") String str3, @Field("cancel_reason") String str4, @Field("ack_delay") long j);
}
