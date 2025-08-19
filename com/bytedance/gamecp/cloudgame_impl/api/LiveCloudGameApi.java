package com.bytedance.gamecp.cloudgame_impl.api;

import X.AbstractC19782212Lh;
import X.C197514129l;
import X.C197526129x;
import X.C19759412Cn;
import X.C2431009Xt;
import X.C2448209bp;
import X.C2510309lq;
import X.C2535309ps;
import X.C2537209qB;
import X.C787500Uo5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Deprecated;

/* loaded from: classes35.dex */
public interface LiveCloudGameApi {
    @FormUrlEncoded
    @Deprecated(message = "see https://bytedance.larkoffice.com/docx/TuLCdCYM8odJybxwUQhcsN8dnPg，保留在GP的云游容器中使用")
    @POST("/aweme/cloudgaming/boot_config/")
    Observable<C19759412Cn<BootConfigResponse>> bootConfigRequest(@Field("action_id") String str, @Field("applet_app_id") String str2, @Field("cloud_game_id") String str3, @Field(Scene.SCENE_SERVICE) int i, @Field("anchor_id") long j, @Field("room_id") long j2, @Field("video_id") long j3, @Field("biz_mode") int i2, @Field("is_other_channel") String str4, @Field("enter_from_merge") String str5, @Field("is_ads") String str6, @Field("start_type") String str7, @Field("req_id") String str8);

    @FormUrlEncoded
    @POST("/aweme/cloudgaming/get_enjoy_card_info/")
    Observable<C19759412Cn<C2537209qB>> getEnjoyCardInfo(@Field("order_id") String str);

    @FormUrlEncoded
    @POST("/aweme/cloudgaming/get_game_map_by_item_id")
    Observable<C19759412Cn<GetGameMapByItemIdsResponse>> getGameMapByItemIDs(@Field("item_id") Long l, @Field("unified_game_id") String str, @Field("map_id") String str2, @Field("cloud_game_id") String str3);

    @GET
    Observable<C197514129l> getGamePackageScript(@Url String str, @Query("game_id") String str2);

    @FormUrlEncoded
    @POST("/aweme/cloudgaming/get_loading_page")
    Observable<C19759412Cn<LoadingPageResponse>> getLoadingPageConfig(@Field("cloud_game_id") String str, @Field("play_type") int i, @Field("map_id") String str2, @Field("unified_game_id") String str3);

    @GET
    Observable<C197526129x> getPeakStatus(@Url String str, @Query("supplier_name") String str2, @Query(Constants.PACKAGE_NAME) String str3, @Query("sub_channel") String str4, @Query("device_id") String str5, @Query("code_rate_status") boolean z, @Query("prod_id") String str6, @Query("plan_name") String str7, @Query("vip_level") String str8, @Query("init_log_id") String str9);

    @GET
    Observable<Object> getRecentPlayGameList(@Url String str, @Query("offset") int i, @Query("limit") int i2);

    @GET("/webcast/gameplay/feed/get_subscription_modal_status")
    Observable<AbstractC19782212Lh<C2510309lq>> getSubscriptionModalStatus(@Query("scene_type") int i, @Query("unified_game_id") String str);

    @FormUrlEncoded
    @POST("/aweme/cloudgaming/get_unified_game_id")
    Observable<C19759412Cn<C2448209bp>> getUnifiedGameId(@Field("cloud_game_id") String str);

    @FormUrlEncoded
    @POST("/webcast/game/video_component/video_anchor_info")
    Observable<C19759412Cn<GetVideoAnchorInfoResponse>> getVideoAnchorInfo(@Field("game_id") String str, @Field("from_source") Integer num, @Field(MiPushMessage.KEY_EXTRA) String str2);

    @FormUrlEncoded
    @POST("/webcast/gameplay/chronos/task/modify_user_free_time")
    Observable<C19759412Cn<C2535309ps>> modifyUserFreeTime(@Field("task_type") int i, @Field("task_times") int i2, @Field("free_time") int i3, @Field("request_id") String str);

    @FormUrlEncoded
    @POST
    Observable<AbstractC19782212Lh<C2431009Xt>> orderPay(@Url String str, @Field("out_order_id") Long l, @Field("trace_id") String str2);

    @FormUrlEncoded
    @POST
    Observable<C787500Uo5> sidebarFilterReport(@Url String str, @Field("action_id") String str2, @Field("event") int i, @Field("interval") long j, @Field(Constants.PACKAGE_NAME) String str3, @Field("sub_channel") String str4, @Field("room_id") String str5);

    @FormUrlEncoded
    @POST("/webcast/gameplay/feed/subscription_report")
    Observable<AbstractC19782212Lh<Object>> subscriptionReport(@Field("operation") int i, @Field("unified_game_id") String str, @Field("scene_type") int i2, @Field("source") int i3);
}
