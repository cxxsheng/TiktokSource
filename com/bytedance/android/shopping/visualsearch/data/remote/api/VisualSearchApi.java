package com.bytedance.android.shopping.visualsearch.data.remote.api;

import X.C1E3M;
import com.bytedance.android.shopping.visualsearch.data.remote.VisualSearchResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes46.dex */
public interface VisualSearchApi {
    public static final C1E3M LIZ = C1E3M.LIZ;

    @GET("https://aweme.snssdk.com/aweme/v2/search/visual/")
    Single<VisualSearchResponse> visualSearchSameStyleProduct(@Query("item_id") String str, @Query("search_type") int i, @Query("similar_kind") String str2, @Query("click_timestamp") long j, @Query("vs_session_id") String str3);
}
