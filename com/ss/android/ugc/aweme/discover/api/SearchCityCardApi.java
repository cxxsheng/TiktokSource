package com.ss.android.ugc.aweme.discover.api;

import X.C0YRO;
import com.ss.android.ugc.aweme.discover.model.CityCardAwemeList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes15.dex */
public interface SearchCityCardApi {
    public static final C0YRO LIZ = C0YRO.LIZ;

    @GET("/aweme/v1/loadmore/pack/item/")
    Observable<CityCardAwemeList> getCityCardAwemeList(@Query("alasrc") String str, @Query("keyword") String str2, @Query("city_id") String str3, @Query("tab_id") String str4, @Query("collection_id") String str5, @Query("cursor") long j, @Query("device_id") String str6);
}
