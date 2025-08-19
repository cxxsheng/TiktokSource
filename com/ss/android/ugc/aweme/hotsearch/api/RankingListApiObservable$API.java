package com.ss.android.ugc.aweme.hotsearch.api;

import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSearchMusicListResponse;
import com.ss.android.ugc.aweme.discover.model.HotVideoListResponse;
import com.ss.android.ugc.aweme.hotsearch.model.RankingListStarResponse;
import com.ss.android.ugc.aweme.hotsearch.model.WeeklyListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface RankingListApiObservable$API {
    @GET("/aweme/v1/hot/search/list/")
    Observable<HotSearchListResponse> getHotSearchList(@Query("detail_list") int i, @Query("mac_address") String str);

    @GET("/aweme/v1/hotsearch/music/billboard/")
    Observable<HotSearchMusicListResponse> getHotSearchMusicList(@Query("type") Integer num, @Query("edition_uid") String str);

    @GET("/aweme/v1/hotsearch/star/billboard/")
    Observable<RankingListStarResponse> getHotSearchStarList(@Query("type") Integer num, @Query("edition_uid") String str);

    @GET("/aweme/v1/hotsearch/aweme/billboard/")
    Observable<HotVideoListResponse> getHotSearchVideoList();

    @GET("/aweme/v1/hotsearch/positive_energy/billboard/")
    Observable<HotVideoListResponse> getPositiveEnergyList();

    @GET("/aweme/v1/hotsearch/branch_billboard/weekly/list/")
    Observable<WeeklyListResponse> getWeeklyList(@Query("bill_type") int i);
}
