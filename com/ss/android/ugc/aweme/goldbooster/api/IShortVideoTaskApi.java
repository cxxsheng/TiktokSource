package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1147000fqR;
import X.C1147230fqo;
import X.C1147290fqu;
import X.C1147300fqv;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.GET;
import com.google.gson.JsonObject;
import io.reactivex.Maybe;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface IShortVideoTaskApi {
    @POST("luckycat/aweme/v1/task/done/inspire_creation")
    Maybe<C1139710feg<C1147000fqR>> completeStartRecorderTask(@Body JsonObject jsonObject);

    @GET("/aweme/lite/v1/creation/get_red_pack_consume_info")
    Maybe<C1139710feg<C1147230fqo>> getRedPackConsumeInfo(@Query("item_id") Long l, @Query("is_lite_red_pack") Boolean bool);

    @GET("aweme/lite/v1/creation/pre_permission_change")
    Maybe<C1139710feg<C1147230fqo>> getRetentionDialogInfo(@com.bytedance.retrofit2.http.Query("item_id") String str, @com.bytedance.retrofit2.http.Query("task_key") String str2, @com.bytedance.retrofit2.http.Query("operation_type") int i);

    @FormUrlEncoded
    @POST("/luckycat/aweme/v1/creation/consume_redpack")
    Maybe<C1139710feg<C1147300fqv>> openRedPacket(@Field("publisher_uid") String str, @Field("item_id") String str2, @Field("stickers") String str3);

    @FormUrlEncoded
    @POST("luckycat/aweme/v1/creation/publish")
    Maybe<C1139710feg<C1147290fqu>> queryInspireAfterCreationPublish(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("luckycat/aweme/v1/creation/publish")
    Maybe<C1139710feg<C1147000fqR>> queryInspireAfterCreationPublishChallengeTask(@FieldMap Map<String, String> map);

    @GET("/luckycat/aweme/v1/creation/redpacket_status")
    Maybe<C1139710feg<C1147300fqv>> queryPublishRedPacketStatus(@com.bytedance.retrofit2.http.Query("publisher_uid") String str, @com.bytedance.retrofit2.http.Query("item_id") String str2, @com.bytedance.retrofit2.http.Query("stickers") String str3);
}
