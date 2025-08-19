package com.ss.android.ugc.aweme.bullet.bridge.commerce;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class UserAuthStatusApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://clue.oceanengine.com").build().create(RealApi.class);

    public interface RealApi {
        @Headers({"Content-Type: application/json; charset=utf-8"})
        @POST("/public/third-page/authorization/query")
        ListenableFuture<AuthResponse> userAuthStatus(@Body JsonObject jsonObject);
    }

    public static final class AuthResponse implements Serializable {

        @SerializedName("is_authorized")
        public final int isAuthorized;

        @SerializedName("message")
        public final String message;

        @SerializedName("status")
        public final int status;

        public final String getMessage() {
            return this.message;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int isAuthorized() {
            return this.isAuthorized;
        }
    }
}
