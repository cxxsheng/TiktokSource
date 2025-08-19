package com.ss.android.ugc.incentive_social.goldlike;

import X.C1139710feg;
import X.C1AW8;
import X.C1AWK;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface GoldLikeRequest {
    @GET("/aweme/ug/lite/social/interaction/get_record_list")
    Single<C1139710feg<C1AW8>> getGoldLikeList(@Query("item_id") long j, @Query("item_token") String str, @Query("cursor") String str2, @Query("page_num") int i, @Query("insert_uids") String str3, @Query("item_record_token") String str4, @Query("page_size") int i2);

    @GET("/aweme/ug/lite/social/interaction/get_user_gift_info")
    Single<C1139710feg<Object>> getUserGiftInfo();

    @FormUrlEncoded
    @POST("/aweme/ug/lite/social/interaction/do_gift")
    Single<C1139710feg<C1AWK>> sendGoldLike(@Field("item_id") long j, @Field("item_token") String str, @Field("publish_time") long j2, @Field("video_type") Integer num, @Field("channel_id") Integer num2, @Field("enter_from") String str2, @Field("previous_page") String str3, @Field("item_text") String str4, @Field("incentive_task") boolean z, @Field("batch_count") int i);
}
