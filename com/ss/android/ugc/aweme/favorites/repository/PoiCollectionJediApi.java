package com.ss.android.ugc.aweme.favorites.repository;

import X.C20532015Fr;
import com.ss.android.ugc.aweme.favorites.bean.PoiCollectionList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface PoiCollectionJediApi {
    public static final C20532015Fr LIZ = C20532015Fr.LIZ;

    @GET("/aweme/v1/poi/listcollection/")
    Observable<PoiCollectionList> getPoiCollection(@Query("cursor") int i, @Query("count") int i2, @Query("location_permission") int i3);
}
