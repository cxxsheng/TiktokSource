package com.ss.android.ugc.aweme.closefriends.moment.api;

import X.C1147850fro;
import X.C1405530mZQ;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes30.dex */
public interface IMomentFeedApi {
    public static final C1147850fro LIZ = C1147850fro.LIZ;

    @GET("/aweme/v1/cf/feed/delete/")
    Observable<BaseResponse> cfFeedDeleteReport(@Query("aweme_id") String str);

    @GET("/aweme/v1/cf/feed/stats/")
    Observable<BaseResponse> cfFeedReadReport(@Query("aweme_id") String str, @Query("cf_item_type") Integer num, @Query("is_mask") Integer num2, @Query("item_id_list") String str2);

    @GET("/aweme/v1/cf/feed/")
    Observable<C1405530mZQ> fetchBasicUserResponse(@Query("count") int i, @Query("source") int i2, @Query("max_timestamp") long j, @Query("user_id") long j2, @Query("user_timestamp") long j3, @Query("insert_ids") String str, @Query("recent_author_uids") String str2, @Query("recent_stories") String str3, @Query("recent_cfs") String str4, @Query("moment_version") Integer num, @Query("boarding_timestamp") Long l, @Query("sk_pull_type") Integer num2, @Query("show_visitor") Integer num3, @Query("color_ring_from") Integer num4, @Query("inner_source") Integer num5, @Query("insert_cursor") Long l2, @Query("friend_rebrand_enable") boolean z, @Query("is_complete_cf_obd") boolean z2);

    @GET("/aweme/v1/cf/feed/")
    Object fetchBasicUserResponseSuspend(@Query("count") int i, @Query("source") int i2, @Query("max_timestamp") long j, @Query("user_id") long j2, @Query("user_timestamp") long j3, @Query("insert_ids") String str, @Query("recent_author_uids") String str2, @Query("recent_stories") String str3, @Query("recent_cfs") String str4, @Query("moment_version") Integer num, @Query("boarding_timestamp") Long l, @Query("sk_pull_type") Integer num2, @Query("show_visitor") Integer num3, @Query("color_ring_from") Integer num4, @Query("inner_source") Integer num5, @Query("insert_cursor") Long l2, @Query("data_source") Integer num6, @Query("need_aggregation") Integer num7, @Query("recent_gid_list") String str5, @Query("last_publish_ids") String str6, @Query("friend_rebrand_enable") boolean z, @Query("is_complete_cf_obd") boolean z2, Continuation<? super C1405530mZQ> continuation);

    @GET("/aweme/v1/cf/aggregate/list/")
    Observable<Object> fetchCloseFriendsListFeedResponse(@Query("user_id") long j);

    @GET("/aweme/v1/cf/feed/")
    Call<C1405530mZQ> fetchCloseFriendsWidgetFeedResponse(@Query("source") int i, @Query("count") int i2, @Query("user_timestamp") long j, @Query("insert_ids") String str, @Query("moment_version") int i3, @Query("boarding_timestamp") long j2, @Query("sk_pull_type") int i4, @Query("recent_cfs") String str2, @Query("friend_rebrand_enable") boolean z, @Query("is_complete_cf_obd") boolean z2);

    @GET("/aweme/v1/story/feed/")
    Call<C1405530mZQ> fetchStoryFeedResponse(@Query("source") int i, @Query("to_uid") String str, @Query("count") int i2, @Query("after_relation_change") boolean z, @Query("is_mate") boolean z2, @Query("cf_boarding_timestamp") long j, @Query("insert_ids") String str2, @Query("recent_gids") String str3, @Query("moment_version") Integer num, @Query("is_complete_cf_obd") boolean z3);

    @GET("/aweme/v1/cf/feed/")
    Call<C1405530mZQ> preFetchItems(@Query("source") int i, @Query("count") int i2, @Query("moment_version") int i3, @Query("preload_items") String str, @Query("data_source") Integer num, @Query("need_aggregation") Integer num2, @Query("recent_cfs") String str2, @Query("friend_rebrand_enable") boolean z, @Query("is_complete_cf_obd") boolean z2);
}
