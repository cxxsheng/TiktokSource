package com.ss.android.ugc.aweme.openplatform.network;

import X.C0LJ6;
import X.C0LJ9;
import X.C0LJH;
import X.C19925912r0;
import X.C19928612rR;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface AuthApi {
    public static final C0LJ9 LIZ = C0LJ9.LIZ;

    @FormUrlEncoded
    @POST("/open/ability/authorization/delete_identity/")
    Single<C0LJ6> delIdentity(@Field("identity_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/open/mlbb_sup/get_app_link_req/")
    Single<C19925912r0> getAppLink(@Field("client_key") String str, @Field(Constants.APP_ID) int i, @Field("client_source") int i2);

    @POST("/aweme/v1/open/auth/info/v4/")
    Single<AuthInfoV4Response> getAuthLevelInfoV4(@Body RequestBody requestBody);

    @GET("/open/ability/authorization/image_upload_token/")
    Single<C0LJH> getImageUploadToken();

    @GET("/open/ability/authorization/random_identity/")
    Single<C0LJ6> getRandomIdentity();

    @FormUrlEncoded
    @POST("/aweme/v1/open/random/identity/get/")
    Single<C19928612rR> getRandomIdentity(@Field("client_key") String str, @Field("has_user_info") boolean z);

    @FormUrlEncoded
    @POST("/open/ability/authorization/report_identity/")
    Single<C0LJ6> reportIdentity(@Field("client_key") String str, @Field("identity_id") String str2, @Field("is_own_state") int i);

    @FormUrlEncoded
    @POST("/open/ability/authorization/save_identity/")
    Single<C0LJ6> saveIdentity(@Field("avatar_uri") String str, @Field("nickname") String str2);
}
