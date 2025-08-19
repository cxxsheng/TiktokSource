package com.bytedance.locallife.aweme.groupon.bizmodule.feed.api;

import X.C976600bPb;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.GrouponFeedNetRetryInterceptor;
import com.bytedance.retrofit2.http.HeaderMap;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes17.dex */
public final class NearbyGrouponFeedApi {
    public static GrouponFeedNetRetryInterceptor LIZ;
    public static final Lazy<RetrofitApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(56));

    public interface RetrofitApi {
        @GET("/aweme/v1/life/mall/groupon/feed/")
        Observable<C976600bPb> fetchFeed(@QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST("/aweme/v1/life/mall/groupon/feed/")
        Observable<C976600bPb> fetchFeedByPost(@QueryMap Map<String, Object> map, @Field("realtime_user_actions") String str, @HeaderMap Map<String, String> map2);
    }
}
