package com.ss.android.ugc.aweme.following.repository;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface FollowWidgetJXUpdateApi {
    @GET("/yumme/v2/diversion/follow_widget/")
    Observable<Object> getFollowWidgetUpdate(@Query("count") int i);
}
