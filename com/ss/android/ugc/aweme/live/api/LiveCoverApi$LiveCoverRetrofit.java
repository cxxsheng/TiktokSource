package com.ss.android.ugc.aweme.live.api;

import bolts.Task;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.live.model.LiveCover;
import com.ss.android.ugc.aweme.live.model.LivePodcastConvention;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface LiveCoverApi$LiveCoverRetrofit {
    @GET("/aweme/v1/room/cover/create/")
    Task<BaseResponse> createLiveCover(@Query("cover_uri") String str);

    @GET("/aweme/v1/live/podcast/convention/")
    Task<LivePodcastConvention> fetchConvention();

    @GET("/aweme/v1/room/cover/")
    Task<LiveCover> fetchLiveCover();
}
