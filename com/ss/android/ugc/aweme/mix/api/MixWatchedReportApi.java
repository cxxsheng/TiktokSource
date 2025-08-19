package com.ss.android.ugc.aweme.mix.api;

import X.C01OH;
import X.C1667820tOT;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface MixWatchedReportApi {
    public static final C1667820tOT LIZ = C1667820tOT.LIZ;

    @GET("/aweme/v1/mix/watch/record/")
    Observable<C01OH> report(@Query("mix_id") String str, @Query("item_id") String str2, @Query("episode") long j);
}
