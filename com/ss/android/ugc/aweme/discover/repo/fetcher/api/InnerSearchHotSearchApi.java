package com.ss.android.ugc.aweme.discover.repo.fetcher.api;

import X.C1260120imt;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface InnerSearchHotSearchApi {
    public static final C1260120imt LIZ = C1260120imt.LIZ;

    @GET("/aweme/v1/hot/search/video/list/")
    Observable<HotSpotAwemes> getAwemesByHotWord(@Query("hotword") String str, @Query("offset") int i, @Query("count") int i2, @Query("source") String str2, @Query("is_ad") int i3, @Query("gid") String str3, @Query("item_id_list") String str4, @Query("is_trending") int i4, @Query("city_code") String str5);

    @GET("/aweme/v1/hot/search/list/")
    Observable<HotSearchListResponse> getHotSearchList(@Query("detail_list") Integer num, @Query("mac_address") String str, @Query("source") Integer num2, @Query("current_word") String str2, @Query("words_in_panel") String str3, @Query("trend_entry_word") String str4);
}
