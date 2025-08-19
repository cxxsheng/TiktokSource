package com.ss.android.ugc.aweme.video.feedback;

import X.C407510Fre;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RecentlyHistoryApi {
    @GET("/aweme/v1/view/history/list/")
    Observable<C407510Fre> getPadHistories(@Query("count") int i, @Query("min_cursor") long j, @Query("max_cursor") long j2);
}
