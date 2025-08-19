package com.ss.android.ugc.aweme.poi.model;

import X.C16F5;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class PoiDetailModelForIM {

    public interface PoiDetailApi {
        public static final C16F5 LIZ = C16F5.LIZ;

        @GET("/aweme/v1/poi/detail/")
        Observable<PoiDetail> getPoiDetail(@Query("location_permission") int i, @Query("poi_id") String str, @Query("scene_type") int i2);
    }
}
