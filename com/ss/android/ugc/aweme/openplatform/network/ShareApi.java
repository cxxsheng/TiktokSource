package com.ss.android.ugc.aweme.openplatform.network;

import X.C0LG1;
import X.C0LIC;
import X.C543730LEa;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.openplatform.entity.PoiDetailResponse;
import com.ss.android.ugc.aweme.openplatform.entity.ShareDailyCheckResponse;
import com.ss.android.ugc.aweme.openplatform.entity.SignatureScopeResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface ShareApi {
    public static final C0LIC LIZ = C0LIC.LIZ;

    @POST("/aweme/v1/open/aweme_share/check/")
    Single<ShareDailyCheckResponse> awemeShareDailyCheck(@Body RequestBody requestBody, @Query(Scene.SCENE_SERVICE) String str, @Query("launch_from") String str2, @Query("location") String str3);

    @POST("/api/douyin/v1/share_sdk/check_permission/")
    Single<C543730LEa> checkPermission(@Body C0LG1 c0lg1);

    @FormUrlEncoded
    @POST("/aweme/v1/open/scope/signature/check")
    Single<SignatureScopeResponse> checkSignatureScope(@Field("client_key") String str, @Field("nonce_str") String str2, @Field("signature") String str3, @Field("timestamp") String str4, @Field("scope") List<String> list);

    @POST("/api/douyin/v1/share_sdk/check_permission/")
    Object requestCheckPermission(@Body C0LG1 c0lg1, Continuation<? super C543730LEa> continuation);

    @GET("/aweme/v1/poi/detail/")
    Single<PoiDetailResponse> searchPoiDetailByPoiId(@Query("poi_id") String str);
}
