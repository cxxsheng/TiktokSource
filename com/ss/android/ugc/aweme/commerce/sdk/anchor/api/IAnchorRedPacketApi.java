package com.ss.android.ugc.aweme.commerce.sdk.anchor.api;

import X.C1027310cjO;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface IAnchorRedPacketApi {
    public static final C1027310cjO LIZ = C1027310cjO.LIZ;

    @FormUrlEncoded
    @POST("/ecom/video/anchor/benefit/")
    Observable<AnchorBenefitResponse> getVideoAnchorBenefit(@Field("item_id") String str, @Field("product_id") String str2, @Field("author_id") String str3, @Field("enter_from") String str4, @Field("benefit_param") String str5);

    @FormUrlEncoded
    @POST("/ecom/video/anchor/redpacket/")
    Observable<ApplyAnchorRedPacketResponse> getVideoAnchorRedPacket(@Field("item_id") String str, @Field("product_id") String str2, @Field("author_id") String str3, @Field("enter_from") String str4, @Field("action_type") String str5, @Field("tag_text") String str6);
}
