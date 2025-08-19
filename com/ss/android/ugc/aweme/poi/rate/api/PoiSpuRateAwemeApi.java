package com.ss.android.ugc.aweme.poi.rate.api;

import X.C410920Fx9;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PoiSpuRateAwemeApi {
    public static final C410920Fx9 LIZ = C410920Fx9.LIZ;

    @GET("/aweme/v1/poi/rate/aweme/")
    Observable<PoiRateAwemeResponse> requestPoiSpuRateAweme(@Query("spu_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("poi_id") String str2, @Query("item_has_more") int i2, @Query("rate_aweme_type") int i3);
}
