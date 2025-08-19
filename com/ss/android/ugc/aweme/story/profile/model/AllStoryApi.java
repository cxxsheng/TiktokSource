package com.ss.android.ugc.aweme.story.profile.model;

import X.C1323640kRL;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface AllStoryApi {
    public static final C1323640kRL LIZ = C1323640kRL.LIZ;

    @GET("/aweme/v1/life/profile/")
    Observable<AllStoryResponse> getAllStory(@Query("max_cursor") long j, @Query("count") int i, @Query("zone") String str);
}
