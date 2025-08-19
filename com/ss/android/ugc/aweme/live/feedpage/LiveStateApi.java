package com.ss.android.ugc.aweme.live.feedpage;

import X.C288390BBy;
import X.C778200UXv;
import X.C786450UmO;
import X.C938650aQO;
import X.C938660aQP;
import X.C938690aQS;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes16.dex */
public interface LiveStateApi {
    @GET
    Observable<String> byteLiveStates(@Url String str);

    @UplinkService(20002)
    @FormUrlEncoded
    @POST("/webcast/distribution/check_user_live_status/")
    Observable<CheckUserLiveStatusResponse> checkUserLiveStatus(@Field("user_ids") String str, @Field("distribution_scenes") String str2, @Field("ad_type_flags") String str3, @Field("ad_white_flags") String str4, @Field("relative_logids") String str5, @Field("is_living") String str6, @Header("x-tt-request-tag") String str7, @Field("event_mark") String str8, @Field("item_ids") String str9);

    @FormUrlEncoded
    @POST("/webcast/distribution/check_user_live_status/push/")
    Observable<CheckUserLiveStatusResponse> checkUserLiveStatusPush(@Field("user_ids") String str, @Field("distribution_scenes") String str2, @Field("ad_type_flags") String str3, @Field("ad_white_flags") String str4, @Field("relative_logids") String str5, @Field("is_living") String str6, @Header("x-tt-request-tag") String str7, @Field("item_ids") String str8);

    @GET("/webcast/room/collect_unread/")
    Observable<Response<Object>> collectUnreadRequest(@Query("room_ids") String str, @Query("unread_extra") String str2, @Header("x-tt-request-tag") String str3);

    @FormUrlEncoded
    @POST("/webcast/show/episode/camera_infos/")
    Observable<GetCameraInfoResponse> getCameraInfo(@Field("episode_id") long j, @Field("camera_id") long j2);

    @GET("/webcast/room/mget_room_by_scene/")
    Observable<Response<C786450UmO>> getMultipleRoomByScene(@Query("room_ids") String str, @Query("pack_scene") String str2, @Query("live_statuses") String str3, @Query("room_ad_types") String str4, @Header("x-tt-request-tag") String str5);

    @FormUrlEncoded
    @Deprecated(message = "请使用新接口 /webcast/distribution/check_user_live_status/")
    @POST("/webcast/room/live_room_id/")
    Observable<LiveStateResponse> liveStates(@Field("user_id") String str);

    @FormUrlEncoded
    @Deprecated(message = "请使用新接口 /webcast/distribution/check_user_live_status/")
    @POST("/webcast/room/live_room_id/")
    Observable<LiveStateResponse> liveStatesWithScene(@Field(Scene.SCENE_SERVICE) String str, @Field("user_id") String str2);

    @POST("/webcast/experience/subscribe/")
    Observable<C778200UXv> reportMultiDeviceInfo(@Header("x-tt-request-tag") String str, @Body C938660aQP c938660aQP);

    @POST("/webcast/im/subscribe/")
    Observable<C938690aQS> reportSubscribeInfo(@Header("x-tt-request-tag") String str, @Body C938650aQO c938650aQO);

    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> xTabFeed(@Query("exempt_impression_gid_list") String str, @Query("max_time") long j, @Query("is_draw") int i, @Query("enter_source") String str2, @Query("need_map") int i2, @Query("source_key") String str3, @Query("action_type") String str4, @Query("show_type") int i3, @Query("is_landscape") boolean z, @Query("tab_id") int i4, @QueryMap Map<String, String> map, @Header("W-Ab-Cut-key") String str5);
}
