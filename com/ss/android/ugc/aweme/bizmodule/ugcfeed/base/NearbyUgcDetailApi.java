package com.ss.android.ugc.aweme.bizmodule.ugcfeed.base;

import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyPoiAwemeFeedResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class NearbyUgcDetailApi {
    public static final Lazy<RetrofitApi> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(69));

    public interface RetrofitApi {
        @GET("/aweme/v1/poi/feed/")
        Observable<NearbyPoiAwemeFeedResponse> getPoiAwemeFeed(@Query("scene_type") int i, @Query("cursor") long j, @Query("count") Integer num, @Query("extra_params") String str, @Query("hot_rank_version") String str2);
    }
}
