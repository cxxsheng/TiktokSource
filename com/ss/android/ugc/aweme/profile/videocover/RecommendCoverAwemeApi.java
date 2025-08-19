package com.ss.android.ugc.aweme.profile.videocover;

import X.C10KM;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface RecommendCoverAwemeApi {
    public static final C10KM LIZ = C10KM.LIZ;

    @GET("/aweme/v1/aweme/recommend/cover/")
    Observable<RecommendItemList> getRecommendCoverAweme(@Query("sec_user_id") String str);
}
