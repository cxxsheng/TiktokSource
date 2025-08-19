package com.ss.android.ugc.aweme.livetab.api;

import X.C2252851Czo;
import X.C2252961Czz;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes44.dex */
public interface LiveTabApi {
    public static final C2252961Czz LIZ = C2252961Czz.LIZ;

    @GET("/webcast/room/live_tab/")
    Observable<C2252851Czo> getLiveTab(@Query("anchor_id") String str, @Query("offset") int i, @Query("count") int i2);
}
