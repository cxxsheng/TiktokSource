package com.ss.android.ugc.aweme.mix.api;

import X.C1489250okS;
import X.C439501gc;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public interface ProfileCompilationTabApi {
    public static final C1489250okS LIZ = C1489250okS.LIZ;

    @GET("/aweme/v1/mix/tab/")
    Observable<C439501gc> getProfileCompilations(@Query("user_id") String str, @Query("cursor") long j, @Query("mix_count") int i, @Query("aweme_count") int i2, @Query("cur_mix_id") String str2, @Query("start_episode") Long l);
}
