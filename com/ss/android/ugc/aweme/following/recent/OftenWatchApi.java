package com.ss.android.ugc.aweme.following.recent;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface OftenWatchApi {
    @GET("/aweme/v1/often_watch/list/")
    Observable<Object> fetch(@Query("source_type") int i);
}
