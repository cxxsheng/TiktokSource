package com.ss.android.ugc.aweme.anchor.api;

import X.C2510509ls;
import X.C2510609lt;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorDeleteHistoryResponse;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSearchResponse;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSelectionResponse;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes23.dex */
public final class AnchorApi {
    public static final IRetrofit LIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build();

    /* loaded from: classes33.dex */
    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/anchor/history/delete/")
        Task<AnchorDeleteHistoryResponse> getAnchorDeleteHistoryResponse(@Field("type") int i, @Field("ids") String str, @Field("clear_all") boolean z);

        @GET("/aweme/v1/anchor/search/")
        ListenableFuture<AnchorSearchResponse> getAnchorSearchResponse(@Query("type") int i, @Query("keyword") String str, @Query("page") int i2, @Query("page_size") int i3);

        @GET("/aweme/v1/anchor/selection/")
        ListenableFuture<AnchorSelectionResponse> getAnchorSelectionResponse(@Query("type") int i, @Query("tab_id") int i2, @Query("page") int i3, @Query("page_size") int i4, @Query("biz_data") String str, @Query("micro_app_extra_params") String str2);

        @Headers({"Content-Type: application/json"})
        @POST("https://webcast.amemv.com/webcast/microapp/pre_modify_check/")
        Task<PreModifyCheckResponse> getPreCheckResponse(@Body C2510509ls c2510509ls);

        public static final class PreModifyCheckResponse extends BaseResponse {

            @SerializedName("data")
            public C2510609lt a;

            public final C2510609lt LJJLIIIJLJLI() {
                return this.a;
            }
        }
    }
}
