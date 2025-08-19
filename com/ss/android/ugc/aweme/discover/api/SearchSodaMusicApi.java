package com.ss.android.ugc.aweme.discover.api;

import X.C2201821Azh;
import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.discover.model.SearchSodaMusicPlayListResponse;
import io.reactivex.Observable;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface SearchSodaMusicApi {
    public static final C2201821Azh LIZ = C2201821Azh.LIZ;

    @GET("/aweme/v1/loadmore/soda/songlist/")
    Observable<SearchSodaMusicPlayListResponse> searchMusicAladdinLoadMorePlayList(@Query("soda_song_cursor") int i, @Query("soda_song_count") int i2, @Query("playlist_id") String str);
}
