package com.ss.android.ugc.aweme.discover.api;

import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotVideoListResponse;
import com.ss.android.ugc.aweme.discover.model.RankingListCover;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface HotSearchApi {
    @GET("/aweme/v1/hot/search/video/list/")
    Observable<HotSpotAwemes> getAwemesByHotWord(@Query("hotword") String str, @Query("offset") int i, @Query("count") int i2, @Query("source") String str2, @Query("is_ad") int i3, @Query("gid") String str3, @Query("item_id_list") String str4, @Query("is_trending") int i4, @Query("city_code") String str5);

    @GET("/aweme/v1/hot/local/list/")
    Observable<HotSearchListResponse> getHotNearbyList(@Query("detail_list") Integer num, @Query("mac_address") String str, @Query("source") Integer num2, @Query("current_word") String str2, @Query("words_in_panel") String str3, @Query("trend_entry_word") String str4, @Query("city_code") String str5);

    @GET("/aweme/v1/hot/search/list/")
    Observable<HotSearchListResponse> getHotSearchList(@Query("detail_list") Integer num, @Query("mac_address") String str, @Query("source") Integer num2, @Query("current_word") String str2, @Query("words_in_panel") String str3, @Query("trend_entry_word") String str4);

    @GET("/aweme/v1/hot/search/list/")
    Observable<HotSearchListResponse> getHotSearchList(@Query("detail_list") Integer num, @Query("mac_address") String str, @Query("source") Integer num2, @Query("current_word") String str2, @Query("words_in_panel") String str3, @Query("trend_entry_word") String str4, @Query("board_type") int i, @Query("board_sub_type") String str5, @Query("need_board_tab") boolean z, @Query("hotlist_param") String str6);

    @GET("/aweme/v1/hotsearch/aweme/billboard/")
    Observable<HotVideoListResponse> getHotVideoList();

    @GET("/aweme/v1/branch/billboard/entrance/")
    Observable<RankingListCover> getRankingListCover();
}
