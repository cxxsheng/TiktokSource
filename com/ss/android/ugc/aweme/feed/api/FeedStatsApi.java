package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;

/* loaded from: classes2.dex */
public interface FeedStatsApi {
    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("video_hide_search") Integer num, @Query("dont_share") Integer num2, @Query("dont_share_list") String str2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("video_hide_search") Integer num, @Query("dont_share") Integer num2, @Query("dont_share_list") String str2, @Query("xg_status") int i2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("video_hide_search") Integer num, @Query("dont_share") Integer num2, @Query("dont_share_list") String str2, @Query("is_first_public_post") boolean z);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("video_hide_search") Integer num, @Query("dont_share") Integer num2, @Query("dont_share_list") String str2, @Query("is_first_public_post") boolean z, @Query("xg_status") int i2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("part_see_uid_list") String str2, @Query("part_see_conversation_id_list") String str3, @Query("part_see_update_type") int i2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStats(@Query("aweme_id") String str, @Query("type") int i, @Query("part_see_uid_list") String str2, @Query("part_see_conversation_id_list") String str3, @Query("part_see_update_type") int i2, @Query("xg_status") int i3);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStatsWithDontShareUserList(@Query("aweme_id") String str, @Query("type") int i, @Query("friend_and_dont_share_user_list") String str2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> feedStatsWithDontShareUserList(@Query("aweme_id") String str, @Query("type") int i, @Query("friend_and_dont_share_user_list") String str2, @Query("xg_status") int i2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> normalFeedStatsWithDontShareUserList(@Query("aweme_id") String str, @Query("type") int i, @Query("user_status_user_list") String str2);

    @GET("/aweme/v1/aweme/modify/visibility/")
    ListenableFuture<PrivateUrlModel> normalFeedStatsWithDontShareUserList(@Query("aweme_id") String str, @Query("type") int i, @Query("user_status_user_list") String str2, @Query("xg_status") int i2);
}
