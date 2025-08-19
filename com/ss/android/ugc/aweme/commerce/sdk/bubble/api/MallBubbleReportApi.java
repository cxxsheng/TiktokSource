package com.ss.android.ugc.aweme.commerce.sdk.bubble.api;

import X.C1F9Y;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;

/* loaded from: classes47.dex */
public interface MallBubbleReportApi {
    public static final C1F9Y LIZ = C1F9Y.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/commerce/bubble/report")
    Single<CommerceBaseResponse> triggerMallReport(@Field("msg_type") Long l, @Field("msg_sub_type") Long l2, @Field("text") String str, @Field("url") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("exposure_time") Long l3, @Header("x-tt-request-tag") String str4, @Header("Lane-C-Mall-Api-Fusion") Integer num);

    @FormUrlEncoded
    @POST("/api/v2/commerce/bubble/report")
    Single<CommerceBaseResponse> triggerMallReportDylite(@Field("msg_type") Long l, @Field("msg_sub_type") Long l2, @Field("text") String str, @Field("url") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("exposure_time") Long l3, @Header("x-tt-request-tag") String str4, @Header("Lane-C-Mall-Api-Fusion") Integer num);
}
