package com.bytedance.locallife.poi.newdetail.api;

import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes32.dex */
public interface PoiFeedApi {
    @GET("/aweme/v1/poi/detail/async_ui/")
    Single<PoiUgcBottomBarResponse> getPoiDetailBottom(@Query("lode") String str, @Query("lade") String str2, @Query("poi_id") String str3);
}
