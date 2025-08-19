package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.AwemeStatisticsResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;

/* loaded from: classes2.dex */
public final class BackUpApi {
    public static final IBackUpApi LIZ = (IBackUpApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(IBackUpApi.class);

    public interface IBackUpApi {
        @GET("aweme/v1/aweme/statistics/")
        ListenableFuture<AwemeStatisticsResponse> queryAwemeStatistics(@Query("aweme_ids") String str, @Query("type") int i);
    }
}
