package com.ss.android.ugc.incentive_social.sendgold;

import X.C1139710feg;
import X.C1AWQ;
import X.C1AWT;
import X.C2184791AVu;
import X.C2184901AWf;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface SendGoldRequest {
    @GET("/aweme/lite/v1/social/video_interaction/get_gift_panel")
    Single<C1139710feg<C2184901AWf>> getGiftPanel(@Query("social_libra_info") String str, @Query("task_token") String str2, @Query("video_deleted") boolean z);

    @GET("/aweme/lite/v1/social/video_interaction/get_record_list")
    Single<C1139710feg<C2184791AVu>> getSendGoldList(@Query("item_id") long j, @Query("author_uid") long j2, @Query("cursor") String str, @Query("top_req_ids") String str2, @Query("task_token") String str3, @Query("video_deleted") boolean z, @Query("coin_tab_source") String str4, @Query("social_libra_info") String str5, @Query("page_num") int i);

    @FormUrlEncoded
    @POST("/aweme/lite/v1/social/done/receive_video_interaction_gift")
    Single<C1139710feg<C1AWQ>> receiveGold(@Field("item_id") long j, @Field("author_uid") long j2, @Field("gift_uid") long j3, @Field("receive_gift_uid") long j4, @Field("task_token") String str, @Field("video_deleted") boolean z);

    @FormUrlEncoded
    @POST("/aweme/lite/v1/social/done/do_video_interaction_gift")
    Single<C1139710feg<C1AWT>> sendGold(@Field("item_id") long j, @Field("author_uid") long j2, @Field("gift_uid") long j3, @Field("receive_gift_uid") long j4, @Field("enter_from") String str, @Field("task_token") String str2, @Field("campaign_task_token") String str3, @Field("social_libra_info") String str4, @Field("amount_num") int i, @Field("amount_type") int i2, @Field("gift_type") int i3);

    @FormUrlEncoded
    @POST("/aweme/lite/v1/social/done/send_video_interaction_msg")
    Single<C1139710feg<Object>> sendGoldInteractionMsg(@Field("item_id") String str, @Field("author_uid") String str2, @Field("gift_uid") String str3, @Field("receive_gift_uid") String str4, @Field("video_deleted") boolean z, @Field("task_token") String str5, @Field("social_libra_info") String str6);
}
