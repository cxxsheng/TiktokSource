package com.ss.android.ugc.aweme.lvideo.theater.newui.common;

import X.C1700960uFv;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface EntCommonFeedApi {
    public static final C1700960uFv LIZ = C1700960uFv.LIZ;

    @GET("/aweme/v1/series/aweme/feed_new/")
    Observable<EntCommonFeedResponse> requestCommonFeedData(@Query("aweme_ids") String str, @Query("offset") int i, @Query("count") int i2, @Query("enter_source") int i3);
}
