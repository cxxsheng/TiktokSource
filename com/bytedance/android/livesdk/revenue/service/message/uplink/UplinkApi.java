package com.bytedance.android.livesdk.revenue.service.message.uplink;

import X.C1649740svJ;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModel;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes39.dex */
public interface UplinkApi {
    @UplinkService(10010)
    @FormUrlEncoded
    @POST("/webcast/gift/extra/")
    Observable<ExtraResponse<IGiftExtraListModel, Extra>> getGiftExtra(@QueryMap Map<String, String> map, @FieldMap(encode = false) Map<String, String> map2);

    @UplinkService(10004)
    @PbRequest("pk_or_multi")
    @GET("/webcast/linkmic/invite/")
    Observable<ExtraResponse<ILinkInviteResultBridge, Extra>> invite(@Query("to_room_id") long j, @Query("room_id") long j2, @Query("invite_type") int i, @Query("match_type") int i2, @Query("sec_to_user_id") String str, @Query(Scene.SCENE_SERVICE) int i3, @Query("theme") String str2, @Query("duration") int i4, @Query("activity_name") String str3, @Query("match_sub_type") long j3, @Query("invite_source") int i5, @Query("invitee_scene") int i6, @Query("invitee_followed_user_ids") String str4, @Query("multi_pk_mode") int i7, @Query("battle_config_setting") String str5, @Query("battle_attached_info") String str6, @Query("invite_status") int i8, @Query("client_attached_info") String str7);

    @UplinkService(10006)
    @PbRequest("pk_or_multi")
    @GET("/webcast/linkmic/join_channel/")
    Observable<ExtraResponse<IAnchorJoinChannelResultBridge, Extra>> joinChannelV3(@Query("channel_id") long j, @Query("is_from_audience") int i, @Query(Scene.SCENE_SERVICE) int i2, @Query("resource_id") long j2, @Query("match_type") int i3);

    @UplinkService(10005)
    @PbRequest("pk_or_multi")
    @GET("/webcast/linkmic/reply/")
    Observable<ExtraResponse<ILinkReplyResultBridge, Extra>> reply(@Query("channel_id") long j, @Query("room_id") long j2, @Query("reply_status") int i, @Query("invite_user_id") String str, @Query("sec_invite_user_id") String str2, @Query(Scene.SCENE_SERVICE) int i2, @Query("resource_id") long j3, @Query("multi_pk_mode") int i3, @Query("switch_play_mode") int i4, @Query("request_source") String str3, @Query("match_type") int i5, @Query("client_attached_info") String str4);

    @UplinkService(10011)
    @GET("/webcast/props/mine/")
    Observable<ExtraResponse<C1649740svJ, Extra>> syncPropList(@QueryMap Map<String, String> map);
}
