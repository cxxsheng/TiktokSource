package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface CollectTabCategorySortApi {
    @GET("/aweme/v1/collection/tab/detail/")
    Single<CollectTabCategoryResponse> getCollectTabCategorySort(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("sort_by") int i, @Query("hit_collection_explored_ab") boolean z, @QueryMap Map<String, String> map, @Query("session_id") String str3);

    @GET("/aweme/v1/collection/tab/detail/")
    Single<CollectTabCategoryResponse> getCollectTabCategorySortV2(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("sort_by") int i, @Query("hit_collection_explored_ab") boolean z, @QueryMap Map<String, String> map, @Query("session_id") String str3, @Query("collection_tab_to_cards") Integer num, @Query("classification_ab") Integer num2);

    @GET("/aweme/v1/collection/tab/detail/")
    Observable<CollectTabCategoryResponse> getCollectTabDetail(@Query("sort_by") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("hit_collection_explored_ab") boolean z, @Query("session_id") String str3);
}
