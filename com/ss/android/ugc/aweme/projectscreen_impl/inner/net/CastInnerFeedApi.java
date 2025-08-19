package com.ss.android.ugc.aweme.projectscreen_impl.inner.net;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedResponse;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.mix.model.MixList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CastInnerFeedApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(451));

    public interface Api {
        @GET("/aweme/v1/mix/aweme/")
        Object getCompilationPlayCastAwemes(@Query("pull_type") int i, @QueryMap Map<String, String> map, Continuation<? super MixList> continuation);

        @GET("/aweme/v1/filter/post/")
        Object getHomePagePostCastAwemes(@Query("pull_type") int i, @QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);

        @GET("/aweme/v1/horizontal/feed/")
        Object getLandscapeCastInnerAwemes(@Query("pull_type") int i, @Query("is_casting_inner") boolean z, Continuation<? super LandscapeFeedResponse> continuation);

        @GET("/aweme/v1/long/video/aweme/list")
        Call<AwemeListResp> getLongVideoCastAwemes(@Query("album_id") String str, @Query("series_id") String str2, @Query("cursor") int i, @Query("count") int i2);

        @POST("/aweme/v2/screen/casting/feed/")
        Object getRecommendCastInnerAwemes(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("pull_type") int i2, Continuation<? super FeedItemList> continuation);
    }

    public static Api LIZ() {
        Api api = (Api) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-feedApi>(...)");
        return api;
    }
}
