package com.ss.android.ugc.aweme.friends.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.friends.model.FollowUserListModel;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;

/* loaded from: classes21.dex */
public final class SummonFriendApi {
    public static final SummonFriendService LIZ = (SummonFriendService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(SummonFriendService.class);

    public interface SummonFriendService {
        @GET("/aweme/v1/user/following/list/")
        Call<FollowUserListModel> queryFollowFriends(@Query("count") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("min_time") long j2, @Query("address_book_access") int i2, @Query("gps_access") int i3);

        @GET("/aweme/v1/at/default/list/")
        Observable<RecentFriendModel> queryFollowFriends4At(@Query("count") int i, @Query("cursor") int i2);

        @GET("/aweme/v1/user/recent/contact/")
        Call<RecentFriendModel> queryRecentFriends();

        @GET("/aweme/v1/user/recent/contact/")
        Observable<RecentFriendModel> queryRecentFriends4At();

        @GET("aweme/v1/familiar/atlist/")
        Observable<RecentFriendModel> queryRecommendSearchFriends(@Query("cursor") long j, @Query("count") long j2, @Query("need_page") boolean z, @Query(Scene.SCENE_SERVICE) int i, @Query("group_id") String str);

        @GET("aweme/v1/familiar/atlist/")
        Call<RecentFriendModel> queryRecommendSearchFriendsTask(@Query("cursor") long j, @Query("count") long j2, @Query("need_page") boolean z, @Query(Scene.SCENE_SERVICE) int i, @Query("group_id") String str);

        @GET("/aweme/v1/discover/search/")
        Call<SummonFriendList> searchFriends(@Query("keyword") String str, @Query("count") long j, @Query("cursor") long j2, @Query("type") int i, @Query("search_source") String str2, @Query("filter_block") int i2);

        @GET("/aweme/v1/discover/search/")
        Observable<SummonFriendList> searchFriends4At(@Query("keyword") String str, @Query("count") long j, @Query("cursor") long j2, @Query("type") int i, @Query("search_source") String str2, @Query("filter_block") int i2);
    }

    public static RecentFriendModel LIZ() {
        return LIZ.queryRecentFriends().execute().body();
    }

    public static RecentFriendModel LIZIZ(int i, long j, long j2, boolean z) {
        return LIZ.queryRecommendSearchFriendsTask(j, j2, z, i, "").execute().body();
    }
}
