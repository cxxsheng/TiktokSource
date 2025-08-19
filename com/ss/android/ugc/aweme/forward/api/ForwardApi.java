package com.ss.android.ugc.aweme.forward.api;

import bolts.Task;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.forward.model.ForwardDetail;
import com.ss.android.ugc.aweme.forward.model.ForwardItemList;
import com.ss.android.ugc.aweme.forward.model.UserDynamicList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public final class ForwardApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(RetrofitApi.class);

    public interface RetrofitApi {
        @FormUrlEncoded
        @POST("/aweme/v1/create/forward/")
        Task<ForwardDetail> createForward(@Field("forward_content") String str, @Field("item_id") String str2, @Field("forward_type") int i, @Field("forward_id") String str3, @Field("reply_id") String str4, @Field("text_extra") String str5, @Field("is_self_see") int i2, @Field("reply_to_reply_id") String str6, @Field("sticker_id") String str7, @Field("sticker_uri") String str8, @Field("sticker_source") int i3, @Field("sticker_width") int i4, @Field("sticker_height") int i5, @Field("channel_id") int i6, @Field("city") String str9, @Field("comment_source") int i7, @Field("copied_cid") String str10, @Field("forward_only") int i8);

        @FormUrlEncoded
        @POST("/aweme/v1/forward/delete/")
        Task<BaseResponse> deleteForward(@Field("forward_id") String str);

        @GET("/aweme/v1/forward/detail/")
        Task<ForwardDetail> getForwardDetail(@Query("forward_id") String str);

        @GET("/aweme/v2/forward/list/")
        Task<ForwardItemList> getForwardListV2(@Query("location_permission") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2);

        @GET("/aweme/v1/forward/list/")
        Task<UserDynamicList> getUserForwardList(@Query("location_permission") int i, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2);
    }
}
