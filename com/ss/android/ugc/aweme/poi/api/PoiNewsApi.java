package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.model.poi.PoiNewsFeedResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class PoiNewsApi {
    public static final PoiNewsRetrofitApi LIZ = (PoiNewsRetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiNewsRetrofitApi.class);

    public interface PoiNewsRetrofitApi {
        @GET("/aweme/v1/converging/feed/")
        Task<PoiNewsFeedResponse> getPoiNewsList(@Query("location_permission") int i, @Query("city") String str, @Query("cursor") int i2, @Query("count") int i3);
    }
}
