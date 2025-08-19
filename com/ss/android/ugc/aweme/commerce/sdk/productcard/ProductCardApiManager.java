package com.ss.android.ugc.aweme.commerce.sdk.productcard;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.commerce.service.productcard.StatusResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class ProductCardApiManager {
    public static ProductCardApi LIZ;

    public interface ProductCardApi {
        @GET("https://ecom.snssdk.com/aweme/v1/sub/config")
        ListenableFuture<StatusResponse> getSubscribeStatus(@Query("sec_author_id") String str);

        @FormUrlEncoded
        @POST("https://ecom.snssdk.com/aweme/v1/sub/config")
        ListenableFuture<StatusResponse> setSubscribeStatus(@Field("sec_author_id") String str, @Field("action") boolean z);
    }

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ProductCardApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ProductCardApi productCardApi = (ProductCardApi) objCreate;
        Intrinsics.checkNotNullParameter(productCardApi, "<set-?>");
        LIZ = productCardApi;
    }
}
