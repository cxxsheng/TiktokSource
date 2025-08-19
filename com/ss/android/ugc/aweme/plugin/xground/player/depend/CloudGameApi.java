package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.model.BaseCloudGameResponse;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface CloudGameApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/open/action/get")
    Observable<BaseCloudGameResponse> getAction(@Query(Constants.APP_ID) String str, @Query("device_id") String str2, @Query(Constants.PACKAGE_NAME) String str3, @Query("sub_channel") String str4, @Query("actions") String str5, @Header("Use-Sandbox") String str6);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/open/user/real_name_authorize")
    Observable<BaseCloudGameResponse> postRealNameAuthCode(@Body JsonObject jsonObject, @Header("Use-Sandbox") String str);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/open/user/real_name_auth")
    Observable<BaseCloudGameResponse> postRealNameData(@Body JsonObject jsonObject, @Header("Use-Sandbox") String str);

    @GET("/game_query/cloud_game_info/query")
    Observable<BaseCloudGameResponse> queryCloudGameInfo(@Query("game_id") String str);

    @FormUrlEncoded
    @POST("/open/action/upload")
    Observable<BaseCloudGameResponse> uploadAction(@Field(Constants.APP_ID) String str, @Field("device_id") String str2, @Field(Constants.PACKAGE_NAME) String str3, @Field("sub_channel") String str4, @Field("action") int i, @Header("Use-Sandbox") String str5);

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static CloudGameApi LIZ() {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder("https://cgp.snssdk.com/").build().create(CloudGameApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (CloudGameApi) objCreate;
        }
    }
}
