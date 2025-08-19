package com.ss.android.ugc.aweme.live.livesearch;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.livesearch.model.SearchUserResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface ILiveSearchApi {
    @GET("/aweme/v1/discover/search/")
    Observable<SearchUserResponse> searchUserList(@Query("cursor") long j, @Query("keyword") String str, @Query("count") int i, @Query("type") int i2, @Query("is_pull_refresh") int i3, @Query("hot_search") int i4, @Query("search_source") String str2);
}
