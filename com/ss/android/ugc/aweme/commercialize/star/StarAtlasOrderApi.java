package com.ss.android.ugc.aweme.commercialize.star;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public final class StarAtlasOrderApi {
    public static volatile IStarAtlasOrderApi LIZ;

    /* loaded from: classes38.dex */
    public interface IStarAtlasOrderApi {
        @GET("/aweme/v1/commerce/star/atlas/orders/")
        ListenableFuture<StarAtlasOrderResponse> checkStarAtlasOrder(@Query("page") int i, @Query("limit") int i2);

        @GET("/aweme/v1/commerce/star/atlas/orders/")
        ListenableFuture<StarAtlasOrderResponse> checkStarAtlasOrderWithMarketingTool(@Query("page") int i, @Query("limit") int i2, @Query("no_marketing_tool") boolean z);
    }

    public static IStarAtlasOrderApi LIZ() {
        if (LIZ == null) {
            synchronized (StarAtlasOrderApi.class) {
                if (LIZ == null) {
                    LIZ = (IStarAtlasOrderApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(IStarAtlasOrderApi.class);
                }
            }
        }
        return LIZ;
    }
}
