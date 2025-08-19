package com.ss.android.ugc.aweme.following.repository;

import X.C111O;
import X.C194771111y;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface FollowingCategoryApi {
    public static final C194771111y LIZ = C194771111y.LIZ;

    @GET("/aweme/v1/user/following/category/count/")
    Observable<C111O> fetchCategoryInfo(@Query("user_id") String str, @Query("need_total") int i);
}
