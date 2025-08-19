package com.ss.android.ugc.aweme.search.components.media.longvideo.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.CompassInfo;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.LongAweme;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public final class LongVideoApi {
    public static final Api LIZ = (Api) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(com.ss.android.ugc.aweme.app.api.Api.LIZIZ).create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/v1/lvideo/create/order/")
        Observable<CreateOrderResponse> createOrder(@Field("product_id") Long l, @Field("album_id") Long l2, @Field("episode_id") Long l3);

        @GET("/aweme/v1/lvideo/token/")
        Observable<RefreshDRMTokenResponse> getDrmAuthToken(@Query("video_id") String str);

        @GET("/aweme/v1/lvideo/detail/")
        Observable<LongVideoDetailResponse> getLongVideoDetail(@Query("compass_id") String str, @Query("album_id") String str2, @Query("eid") String str3, @Query("seq") Integer num);

        @GET("/aweme/v1/lvideo/panel/")
        Observable<GetPanelResponse> getPanel(@Query("album_id") String str, @Query("cursor") Integer num, @Query("count") Integer num2);

        @GET("/aweme/v1/lvideo/get/order/status/")
        Observable<OrderStatus> orderStatus(@Query("order_id") Long l);

        @FormUrlEncoded
        @POST("/aweme/v1/lvideo/stats/")
        Observable<BaseResponse> stats(@Field("aid") String str, @Field("eid") String str2, @Field("play_delta") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/lvideo/submit/history/")
        Observable<BaseResponse> submitHistory(@Field("album_id") String str, @Field("episode_id") String str2, @Field("seq") int i, @Field("msec") int i2);
    }

    public static final class CreateOrderResponse extends BaseResponse {

        @SerializedName("order_id")
        public Long a = 0L;

        @SerializedName("cash_desk_params")
        public String b;

        @SerializedName("log_pb")
        public LogPbBean c;
    }

    public static final class GetPanelResponse extends BaseResponse {

        @SerializedName("has_more")
        public boolean a;

        @SerializedName("laweme_list")
        public List<LongAweme> b;

        @SerializedName("log_pb")
        public final LogPbBean c;
    }

    public static final class OrderStatus extends BaseResponse {

        @SerializedName("order_status")
        public Integer a = 0;

        @SerializedName("log_pb")
        public LogPbBean b;
    }

    public static final class RefreshDRMTokenResponse extends BaseResponse {

        @SerializedName("token_auth")
        public PlayTokenAuth a;
    }

    /* loaded from: classes15.dex */
    public static final class LongVideoDetailResponse extends BaseResponse {

        @SerializedName("compass")
        public CompassInfo a;

        @SerializedName("laweme")
        public LongAweme b;

        @SerializedName("log_pb")
        public final LogPbBean c;

        public final LongAweme LJJLIIIJLJLI() {
            return this.b;
        }
    }
}
