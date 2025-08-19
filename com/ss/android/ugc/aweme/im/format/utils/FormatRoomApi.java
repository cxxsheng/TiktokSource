package com.ss.android.ugc.aweme.im.format.utils;

import X.C0LC8;
import X.C1291330jbE;
import X.C12MO;
import X.C12MR;
import X.C1344020kyD;
import X.C1704940uML;
import X.C1707810uQy;
import X.C1707850uR2;
import X.C1707920uR9;
import X.C1707930uRA;
import X.C1708150uRW;
import X.C2031507qo;
import X.C2371809Az;
import X.C3286019d;
import X.C355401Jl;
import X.C411700FyP;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Streaming;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.response.Format;
import com.ss.android.ugc.aweme.im.sdk.ai.GetFormatProfileDataResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;

/* loaded from: classes29.dex */
public interface FormatRoomApi {
    @FormUrlEncoded
    @POST("/webcast/format/chat/clear_history")
    Observable<C12MO<Object>> clearHistory(@Field("avatar_uid") long j, @Field("avatar_cid") long j2, @Field("im_conv_id") String str, @Field("im_bot_id") long j3);

    @GET("/webcast/format/close_page/")
    Observable<C12MO<Object>> closePage(@Query("format_id") long j);

    @FormUrlEncoded
    @POST("/webcast/format/chat/delete_history")
    Observable<C12MO<Object>> deleteHistory(@Field("avatar_uid") long j, @Field("avatar_cid") long j2, @Field("req_id") String str, @Field("role") String str2);

    @POST("/webcast/format/enter")
    Observable<C12MO<FormatRoom>> enterFormat(@Body C411700FyP c411700FyP);

    @POST("/api/avatar/web_core/get_state/")
    Observable<C12MO<C3286019d>> getAvatarState(@Body C1344020kyD c1344020kyD);

    @GET("/webcast/format/config/")
    Observable<C12MO<Object>> getFormatCommandConfig(@Query("format_id") long j);

    @FormUrlEncoded
    @POST("/webcast/format/get_format_id_by_im_bot_id")
    Observable<C12MO<C1708150uRW>> getFormatIdFromBotId(@Field("im_bot_id") long j);

    @FormUrlEncoded
    @POST("/webcast/format/profile")
    Observable<C12MO<GetFormatProfileDataResponse>> getProfileData(@Field("avatar_uid") long j, @Field("avatar_cid") long j2);

    @POST("/api/avatar/web_core/format/publish_video")
    Object getPublishVideoInfo(@Body C2371809Az c2371809Az, Continuation<? super C12MO<C2031507qo>> continuation);

    @GET("/api/avatar/web_core/format/get_publish_video_progress")
    Object getPublishVideoProgress(@Query("publish_id") long j, Continuation<? super C12MO<C0LC8>> continuation);

    @FormUrlEncoded
    @POST("/webcast/format/get_room_state")
    Observable<C12MO<C1707920uR9>> getRoomState(@Field("format_id") long j, @Field("biz_room_id") long j2);

    @FormUrlEncoded
    @Headers({"X-nx-chunk:1.0"})
    @POST("/webcast/format/api/v1/stream_audio/")
    @Streaming
    Observable<C1291330jbE<Format.StreamAudioV1PartResponse>> getTTSByChunk(@Field("biz_room_id") long j, @Field("req_id") String str, @Field("text") String str2);

    @POST("/webcast/format/get_topic_card")
    Observable<C12MO<C1704940uML>> getTopicCard(@Body C1707850uR2 c1707850uR2);

    @FormUrlEncoded
    @POST("/webcast/format/api/v1/interrupt_stream_audio/")
    Observable<C12MO<Object>> interruptTTS(@Field("biz_room_id") long j, @Field("stream_id") String str);

    @FormUrlEncoded
    @POST("/webcast/format/leave/")
    Observable<C12MR> leaveFormat(@Field("format_id") long j, @Field("rtc_room_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/format/ping/")
    Observable<C12MO<C1707930uRA>> pingFormat(@Field("format_id") long j, @Field("rtc_room_id") long j2, @Field("avatar_interactive_mode") int i, @Field("user_interactive_mode") int i2, @Field("enter_from") String str);

    @FormUrlEncoded
    @POST("/webcast/format/stream_opening_chat_for_im")
    Observable<C12MO<C1707810uQy>> streamOpenChat(@Field("format_id") long j, @Field("query") String str, @Field("answer") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("biz_room_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/format/interactive/switch")
    Observable<C12MR> switchInteractiveMode(@Field("format_id") long j, @Field("rtc_room_id") long j2, @Field("interactive_mode") int i, @Field("role") int i2);

    @POST("/api/avatar/web_core/update_state/")
    Observable<C12MO<Object>> updateAvatarState(@Body C355401Jl c355401Jl);
}
