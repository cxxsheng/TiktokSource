package com.ss.android.ugc.aweme.commerce.sdk.share.verifyschema;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import org.json.JSONObject;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes2.dex */
public interface VerifyShareSecretSchemaApi {
    @FormUrlEncoded
    @POST("/social/verifyShareSecretSchema")
    Observable<Object> verifyShareSecretSchema(@Field("request_page") int i, @Field("share_channel") int i2, @Field("ec_s") String str, @Field("safe_schema") JSONObject jSONObject, @Field("biz_params") JSONObject jSONObject2, @Field("launch_mode") String str2);
}
