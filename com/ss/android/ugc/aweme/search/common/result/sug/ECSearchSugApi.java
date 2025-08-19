package com.ss.android.ugc.aweme.search.common.result.sug;

import com.bytedance.retrofit2.http.Body;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchSugResponse;
import okhttp3.RequestBody;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public final class ECSearchSugApi {
    public static final API LIZ = (API) SearchComponentApi.LIZ(Api.LIZIZ, null, true).create(API.class);

    public interface API {
        @POST("/aweme/v1/search/sug/")
        ListenableFuture<ECSearchSugResponse> getSearchSugList(@Query("keyword") String str, @Query("source") String str2, @Query("from_group_id") String str3, @Query("no_trace_search_switch") String str4, @Query("enter_from") String str5, @Query("enter_from_second") String str6, @Query("sug_enter_type") int i, @Query("sug_gap_time") long j, @Query("sug_active_search_query") String str7, @Query("sug_server_extra") String str8, @Query("presearch") String str9, @Query("pitaya_upload_info") String str10, @Body RequestBody requestBody);

        @POST("/aweme/v1/search/ecom_sug/")
        ListenableFuture<ECSearchSugResponse> getSearchSugListNew(@Query("keyword") String str, @Query("source") String str2, @Query("from_group_id") String str3, @Query("no_trace_search_switch") String str4, @Query("enter_from") String str5, @Query("enter_from_second") String str6, @Query("sug_enter_type") int i, @Query("sug_gap_time") long j, @Query("sug_active_search_query") String str7, @Query("sug_server_extra") String str8, @Query("presearch") String str9, @Query("pitaya_upload_info") String str10, @Body RequestBody requestBody);
    }
}
