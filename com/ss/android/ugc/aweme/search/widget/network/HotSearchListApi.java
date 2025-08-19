package com.ss.android.ugc.aweme.search.widget.network;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.search.api.model.HotSearchListResponse;

/* loaded from: classes20.dex */
public interface HotSearchListApi {
    @GET("/aweme/v1/hot/search/list/")
    Task<HotSearchListResponse> getHotSearchList(@Query("detail_list") int i, @Query("request_tag_from") String str, @Query("source") int i2);
}
