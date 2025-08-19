package com.ss.android.ugc.aweme.deeplink.ab.link_proxy;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface UGLinkProxyApi {
    @FormUrlEncoded
    @POST("/aweme/v2/undertaking/proxy")
    Observable<UGLinkProxyResponse> getRealUrl(@Field("scheme") String str);

    public static final class UGLinkProxyResponse extends BaseResponse {

        @SerializedName("data")
        public JsonObject a;

        public final JsonObject getData() {
            return this.a;
        }
    }
}
