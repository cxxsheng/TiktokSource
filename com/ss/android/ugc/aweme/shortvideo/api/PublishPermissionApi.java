package com.ss.android.ugc.aweme.shortvideo.api;

import X.C0G5P;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.permission.FollowingItemList;
import com.ss.android.ugc.aweme.story.shootvideo.friends.model.KnowFriendList;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface PublishPermissionApi {
    public static final C0G5P LIZ = C0G5P.LIZ;

    @GET("/aweme/v1/aweme/modify/visibility/")
    Observable<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("video_hide_search") Integer num, @Query("dont_share") Integer num2, @Query("dont_share_list") String str2, @Query("part_see_uid_list") String str3, @Query("part_see_update_type") Integer num3, @Query("xg_status") Integer num4);

    @GET("aweme/v1/dontshare/list/")
    Observable<ExcludeUserResponse> getExcludeUserList(@Query("is_digest") int i, @Query("aweme_id") String str);

    @GET("/aweme/v1/friends/")
    Observable<KnowFriendList> getFriendList(@Query("count") int i, @Query("cursor") int i2, @Query("vcd_count") int i3);

    @GET("/aweme/v1/user/follower/list/")
    Observable<FollowerItemList> queryFollowerList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6);

    @GET("/aweme/v1/user/following/list/")
    Observable<FollowingItemList> queryFollowingList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6, @Query("vcd_auth_first_time") int i7);

    @GET("/aweme/v1/discover/search/")
    Observable<SearchUserResponse> searchUserList(@Query("cursor") long j, @Query("keyword") String str, @Query("count") int i, @Query("type") int i2, @Query("is_pull_refresh") int i3, @Query("hot_search") int i4, @Query("search_source") String str2);
}
