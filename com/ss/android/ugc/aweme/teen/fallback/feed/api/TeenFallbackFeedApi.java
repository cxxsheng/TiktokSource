package com.ss.android.ugc.aweme.teen.fallback.feed.api;

import X.C782770UgS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactory;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenFallbackFeedApi {
    public static final FallbackRetrofitApi LIZ;

    public interface FallbackRetrofitApi {
        @GET("/aweme/v1/minor/feed/")
        @Priority(2)
        Observable<TeenFallbackFeedItemList> fetchRecommendFeed(@Query("type") int i, @Query("pull_type") int i2, @Query("gender") Integer num, @Query("birthday") String str, @Query("stick_item_ids") String str2);
    }

    static {
        TeenRetrofitFactory teenRetrofitFactory = TeenRetrofitFactory.INSTANCE;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        LIZ = (FallbackRetrofitApi) teenRetrofitFactory.create(API_URL_PREFIX).create(FallbackRetrofitApi.class);
    }
}
