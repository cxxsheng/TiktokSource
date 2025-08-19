package com.ss.android.ugc.aweme.feed.recommenduser;

import X.C19387410mL;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface RecUserCardApi {
    public static final C19387410mL LIZ = C19387410mL.LIZ;

    @GET("/aweme/v1/user/recommend/follow/list/")
    Observable<RecUserCardResp> request(@Query("count") int i, @Query("already_showed_user") String str, @Query("recommend_scene") int i2, @Query("author_uid") String str2);
}
