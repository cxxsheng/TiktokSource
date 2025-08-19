package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api;

import X.C20660015m7;
import X.C20665915n4;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import org.json.JSONObject;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes18.dex */
public interface PromitionShareApi {
    @FormUrlEncoded
    @POST("/aweme/v1/fancy/qrcode/info/")
    Observable<QRCodeInfo> fetchQrInfo(@Field("schema_type") int i, @Field("object_id") String str, @Field("meta_params") String str2, @Field("qrcode_type") int i2, @Field("activity_info") String str3, @Field("share_scene") String str4);

    @FormUrlEncoded
    @POST("/social/before_return")
    Observable<C20665915n4> fetchShareBackFlowInfo(@Field("request_page") int i, @Field("item_type") int i2, @Field("item_id") String str, @Field("marketing_channel") String str2, @Field("origin_user_id") String str3, @Field("schema") String str4, @Field(MiPushMessage.KEY_EXTRA) JSONObject jSONObject, @Field("bcm_info") String str5);

    @FormUrlEncoded
    @POST("/social/before_share")
    Observable<C20660015m7> fetchShareInfo(@Field("request_page") int i, @Field("item_type") int i2, @Field("item_id") String str, @Field("marketing_channel") String str2, @Field("schema") String str3, @Field("product_channel_id") String str4, @Field("product_channel_type") String str5, @Field(MiPushMessage.KEY_EXTRA) JSONObject jSONObject, @Field("detail_url") String str6, @Field("bcm_chain") String str7);
}
