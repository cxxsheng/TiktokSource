package com.ss.android.ugc.aweme.im.search.api;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import kotlin.coroutines.Continuation;
import retrofit2.http.Query;

/* loaded from: classes6.dex */
public interface ImSearchApi {
    @Cacheable(cacheTime = 86400)
    @GET("/aweme/v1/im/user/chat/recommend/")
    Object getSearchRsp(@Query("keyword") String str, @Query("need_reduce_recommend_list") Boolean bool, Continuation<? super ImSearchResponse> continuation);
}
