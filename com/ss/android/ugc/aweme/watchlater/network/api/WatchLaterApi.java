package com.ss.android.ugc.aweme.watchlater.network.api;

import X.C097W;
import X.C1292890jdk;
import X.C5620020x;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterCountResponse;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterRecommendResponse;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import retrofit2.http.Body;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes6.dex */
public interface WatchLaterApi {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/medium/channel/feed/")
    Object getMediumFeed(@QueryMap Map<String, String> map, @FieldMap Map<String, String> map2, Continuation<? super MLViewChannelResponse> continuation);

    @GET("/aweme/v1/watchlater/count/")
    Object getWatchLaterCount(@Query("filter_params") String str, Continuation<? super WatchLaterCountResponse> continuation);

    @GET("/aweme/v1/watchlater/list/")
    Object getWatchLaterData(@Query("offset") long j, @Query("list_type") int i, @Query("filter_params") String str, @Query("operate_type") int i2, Continuation<? super WatchLaterStruct> continuation);

    @GET("/aweme/v1/watchlater/recommend/")
    Object getWatchLaterRecommend(Continuation<? super WatchLaterRecommendResponse> continuation);

    @POST("/aweme/v1/watchlater/remove/")
    Object removeVideoInWatchLater(@Body C097W c097w, Continuation<? super WatchLaterStruct> continuation);

    @POST("/aweme/v1/watchlater/upsert/")
    Object upsertWatchLaterData(@Body C5620020x c5620020x, Continuation<? super WatchLaterStruct> continuation);

    @POST("/aweme/v1/watchlater/upsert/")
    Task<WatchLaterStruct> upsertWatchLaterDataTask(@Body C5620020x c5620020x);

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C1292890jdk> LIZIZ;
        public static final WatchLaterApi LIZJ;

        static {
            String str = Api.LIZIZ;
            Lazy<C1292890jdk> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(709));
            LIZIZ = lazy;
            IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str);
            iBuilderCreateBuilder.setCommonExtraInfo(lazy.getValue());
            LIZJ = (WatchLaterApi) iBuilderCreateBuilder.build().create(WatchLaterApi.class);
        }
    }
}
