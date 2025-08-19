package com.ss.android.ugc.aweme.favorites.api;

import X.C2361041HNr;
import com.ss.android.ugc.aweme.favorites.bean.MixListCollectionResponse;
import com.ss.android.ugc.aweme.favorites.bean.PlayletCollectionResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes48.dex */
public interface MixCollectionApi {
    public static final C2361041HNr LIZ = C2361041HNr.LIZ;

    @GET("/aweme/v1/mix/listcollection/")
    Observable<MixListCollectionResponse> getMixCollection(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("mix_ids") String str3, @Query("enter_from") String str4);

    @GET("/aweme/v1/mix/list/")
    Observable<MixListCollectionResponse> getProfileVideoMixList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("cur_mix_id") String str3, @Query("show_live_replay_strategy") int i2);

    @GET("/aweme/v1/series/list/")
    Observable<PlayletCollectionResponse> getProfileVideoNewMixList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("show_live_replay_strategy") int i2, @Query("has_series_tab") boolean z, @Query("read_new_mix") boolean z2);

    @GET("/aweme/v1/mix/multi/details/")
    Observable<MixListCollectionResponse> getSearchMixCollection(@Query("mix_ids") String str);
}
