package com.ss.android.ugc.aweme.poi.ugc.api;

import com.ss.android.ugc.aweme.poi.ugc.response.UgcBrandListResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface UgcBrandListApi {
    @GET("/aweme/v1/data/life/trade/commonTicket/brandList")
    Observable<UgcBrandListResponse> requestAvailableBrands(@Query("product_id") String str, @Query("cursor") int i, @Query("limit") int i2, @QueryMap Map<String, Object> map);
}
