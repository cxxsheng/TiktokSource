package com.ss.android.ugc.aweme.others;

import X.C0G08;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface LiveNotice {
    public static final C0G08 LIZ = C0G08.LIZ;

    @GET("/aweme/v1/live_preview_sticker/reservation/")
    Observable<LiveNoticeSubscribeResponse> subscribe(@Query("type") int i, @Query("live_start_time") long j, @Query("anchorID") long j2, @Query("click_type") int i2, @Query("itemID") long j3);
}
