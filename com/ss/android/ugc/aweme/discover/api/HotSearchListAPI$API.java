package com.ss.android.ugc.aweme.discover.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSearchMusicListResponse;
import com.ss.android.ugc.aweme.discover.model.HotVideoListResponse;
import com.ss.android.ugc.aweme.discover.model.RankingListCover;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface HotSearchListAPI$API {
    @GET("/aweme/v1/hot/search/list/")
    ListenableFuture<HotSearchListResponse> getHotSearchList(@Query("detail_list") int i);

    @GET("/aweme/v1/hot/search/list/")
    ListenableFuture<HotSearchListResponse> getHotSearchList(@Query("detail_list") int i, @Query("source") int i2);

    @GET("/aweme/v1/hotsearch/music/billboard/")
    ListenableFuture<HotSearchMusicListResponse> getHotSearchMusicList();

    @GET("/aweme/v1/hotsearch/aweme/billboard/")
    ListenableFuture<HotVideoListResponse> getHotSearchVideoList();

    @GET("aweme/v1/hotsearch/positive_energy/billboard/")
    ListenableFuture<HotVideoListResponse> getPositiveEnergyList();

    @GET("/aweme/v1/branch/billboard/entrance/")
    ListenableFuture<RankingListCover> getRankingListCover();
}
