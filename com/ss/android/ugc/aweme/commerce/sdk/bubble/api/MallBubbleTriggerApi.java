package com.ss.android.ugc.aweme.commerce.sdk.bubble.api;

import X.C1F9X;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes47.dex */
public interface MallBubbleTriggerApi {
    public static final C1F9X LIZ = C1F9X.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/commerce/bubble/trigger")
    Single<MallBubbleTriggerResponse> triggerMallBubble(@Field("trigger_source") String str, @Field("last_trigger_req_time") Long l, @Field("last_bubble_msg_type") Integer num, @Field("last_bubble_msg_sub_type") Integer num2, @Field("last_bubble_msg_time") Long l2, @Field("msg_showed_times") String str2, @Field("bound_biz_info") String str3, @Field("calculate_directly") Boolean bool, @Header("x-tt-request-tag") String str4, @Header("Lane-C-Mall-Api-Fusion") Integer num3);

    @FormUrlEncoded
    @POST("/api/v2/commerce/bubble/trigger")
    Single<MallBubbleTriggerResponse> triggerMallBubbleDylite(@Field("trigger_source") String str, @Field("last_trigger_req_time") Long l, @Field("last_bubble_msg_type") Integer num, @Field("last_bubble_msg_sub_type") Integer num2, @Field("last_bubble_msg_time") Long l2, @Field("msg_showed_times") String str2, @Field("bound_biz_info") String str3, @Field("calculate_directly") Boolean bool, @Header("x-tt-request-tag") String str4, @Header("Lane-C-Mall-Api-Fusion") Integer num3);
}
