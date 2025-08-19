package com.ss.android.ugc.aweme.following.repository;

import X.C412220FzF;
import com.ss.android.ugc.aweme.following.model.FollowingCleanResp;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FollowingCleanApi {
    public static final C412220FzF LIZ = C412220FzF.LIZ;

    @GET("/aweme/v1/user/clean/following/list/")
    Observable<FollowingCleanResp> fetchFollowingCleanList(@Query("index") int i, @Query("count") int i2, @Query("source") int i3, @Query("hotsoon_filtered_count") int i4, @Query("hotsoon_has_more") int i5);
}
