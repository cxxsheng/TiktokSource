package com.ss.android.ugc.aweme.lvideo.filter.repo;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterCategoryResponse;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;

/* loaded from: classes45.dex */
public interface TheaterFilterApi {
    @GET("/aweme/v1/long/video/filter")
    Call<FilterCategoryResponse> filterCategory(@Query("filter_page_id") String str, @Query("theater_from") int i);

    @GET("/aweme/v1/long/video/list")
    Call<FilterResultResponse> filterResult(@Query("search_keys") String str, @Query("offset") int i, @Query("ma_offset") int i2, @Query("theater_from") int i3);
}
