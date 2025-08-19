package com.ss.android.ugc.aweme.im.group.impl.business.join.api;

import X.C1837190xne;
import X.C408080FsZ;
import bolts.Task;
import com.bytedance.retrofit2.http.Body;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.FansGroupReserveResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupBookAIDoubleResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.RecommendAIDoubleListResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes31.dex */
public interface JoinApi {
    @GET("/ecom_member/facade_douyin/v1/member_join_status/")
    Observable<C1837190xne> fetchEcomMemberJoinStatus(@Query("sec_shop_uid") String str);

    @GET("/aweme/v1/im/chatai/bot/list/")
    Observable<RecommendAIDoubleListResponse> getRecommendAIDoubleBots(@Query("conv_short_id") long j, @Query("enter_from") String str, @Query("enter_method") String str2, @Query("cursor") String str3, @Query("count") int i);

    @POST("/aweme/v1/im/chatai/appoint_join_group/")
    Observable<GroupBookAIDoubleResponse> groupBookAIDoubleBot(@Body C408080FsZ c408080FsZ);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/join/check/")
    Task<GroupCheckResponse> groupCheckVerification(@Field("biz_ext") String str, @Field("source_type") int i);

    @GET("/aweme/v1/saiyan/im/group/join/panel/")
    Task<GroupVerifyResponse> groupJoinEnterpriseVerification(@Query("conversation_id") String str, @Query("source") int i, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("im/group/reserve/update/")
    Observable<FansGroupReserveResponse> groupReserve(@Field("reserve_group_owner_sec_id") String str, @Field("group_id") long j, @Field("reserve_type") int i);

    @FormUrlEncoded
    @POST("im/group/share/verification/")
    Task<GroupVerifyResponse> groupShareVerification(@Field("secret") String str, @Field("secret_type") int i, @Field("group_id") String str2, @Field("ext") String str3, @Field("invite_card_scene") int i2, @Query("req_scene") String str4);
}
