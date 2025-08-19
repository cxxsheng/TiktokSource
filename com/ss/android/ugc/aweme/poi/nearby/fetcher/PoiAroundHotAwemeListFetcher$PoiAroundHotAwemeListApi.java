package com.ss.android.ugc.aweme.poi.nearby.fetcher;

import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PoiAroundHotAwemeListFetcher$PoiAroundHotAwemeListApi {
    @GET("/aweme/v1/poi/around/hot_aweme/")
    Observable<PoiAroundHotAwemeResponse> getPoiAroundHotAwemeList(@Query("location_permission") int i, @Query("poi_id") String str, @Query("page") int i2, @Query("page_size") int i3, @Query("scene_type") int i4);
}
