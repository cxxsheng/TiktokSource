package com.ss.android.ugc.aweme.following.repository;

import X.C01OV;
import X.C194752111f;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface SelfFollowerSkyLightApi {
    public static final C194752111f LIZ = C194752111f.LIZ;

    @GET("/aweme/v1/user/follower/list/banner/")
    Observable<SsResponse<C01OV>> getFollowerListBanner(@Query("user_id") String str);
}
