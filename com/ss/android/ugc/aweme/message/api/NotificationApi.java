package com.ss.android.ugc.aweme.message.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes37.dex */
public interface NotificationApi {
    @POST("/aweme/v1/social/count/")
    Call<NoticeList> queryFollowPointInfo(@Header("x-tt-request-tag") String str, @Query("is_new_notice") int i, @Query("source") int i2, @Query("second_tab_type") int i3, @Query("follow_tab_position") int i4, @Query("follow_feed_notice_type") Integer num, @Query("follow_feed_notice_count") Integer num2, @Query("located_in_follow_feed") Integer num3, @Query("located_in_first_tab") Integer num4, @Query("address_book_access") Integer num5, @Query("recent_gids") String str2, @Query("recent_impr_mask_gids") String str3, @Query("follow_group_id") Long l, @Query("item_need_author_info") Boolean bool, @Query("room_need_anchor_info") Boolean bool2, @Query("is_mock_demotion_req") Integer num6, @Query("social_count_pull_type") Integer num7, @Query("familiar_avatar_user_list") String str4, @Query("yellow_point_req_optimize_info") String str5, @Query("familiar_yellow_count") int i5, @Query("last_enter_familiar_tab_time") long j, @Query("last_leave_familiar_tab_time") long j2, @Query("last_req_familiar_count_time") long j3, @Query("is_mask") String str6, @Query(MiPushMessage.KEY_EXTRA) String str7, @Query("is_live_high_active") Boolean bool3, @Query("show_skii") int i6, @Query("skii_ff") int i7, @Query("boarding_timestamp") long j4, @Query("last_enter_follow_tab_time") String str8, @Query("follow_tab_activity_level_label") int i8, @Query("last_req_follow_red_point_time") long j5, @Query("red_point_source_last_req_time_map") String str9, @Query("on_demand_ctrl_info") String str10, @Query("last_leave_follow_tab_time") long j6, @Query("follow_social_count_version") int i9, @Query("story2_style") int i10, @Query("last_enter_familiar_feed_valid_time") Long l2, @Query("familiar_dot_activity") int i11);

    @GET("/aweme/v1/notice/count/")
    Call<NoticeList> queryWithPointInfo(@Header("x-tt-request-tag") String str, @Query("is_new_notice") int i, @Query("source") int i2, @Query("second_tab_type") int i3, @Query("follow_tab_position") int i4, @Query("follow_feed_notice_type") Integer num, @Query("follow_feed_notice_count") Integer num2, @Query("located_in_follow_feed") Integer num3, @Query("located_in_first_tab") Integer num4, @Query("need_social_count") int i5, @Query("address_book_access") Integer num5, @Query("is_mask") String str2);
}
