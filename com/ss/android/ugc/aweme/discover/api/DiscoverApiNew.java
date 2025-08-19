package com.ss.android.ugc.aweme.discover.api;

import com.ss.android.ugc.aweme.discover.model.BannerList;
import com.ss.android.ugc.aweme.discover.model.CategoryList;
import com.ss.android.ugc.aweme.discover.model.RankingListCover;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface DiscoverApiNew {
    @GET("/aweme/v1/find/")
    Observable<BannerList> getBannerList(@Query("banner_tab_type") Integer num, @Query("ad_personality_mode") Integer num2, @Query("mac_address") String str, @Query("cmpl_enc") String str2);

    @GET("/aweme/v1/category/list/")
    Observable<CategoryList> getCategoryList(@Query("cursor") int i, @Query("count") int i2, @Query("ad_personality_mode") Integer num, @Query("cmpl_enc") String str);

    @GET("/aweme/v2/category/list/")
    Observable<CategoryList> getCategoryV2List(@Query("cursor") int i, @Query("count") int i2, @Query("is_complete") Integer num, @Query("ad_personality_mode") Integer num2, @Query("cmpl_enc") String str);

    @GET("/aweme/v1/category/fascinating/list/")
    Observable<CategoryList> getFindFascinatingList(@Query("cursor") int i, @Query("count") int i2, @Query("ad_personality_mode") Integer num, @Query("mac_address") String str, @Query("cmpl_enc") String str2);

    @GET("/aweme/v1/branch/billboard/entrance/")
    Observable<RankingListCover> getRankingListCover();
}
