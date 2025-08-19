package com.ss.android.ugc.aweme.challenge.api;

import X.C1332110kf0;
import com.ss.android.ugc.aweme.challenge.model.PoiChallengeRelatedListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface ChallengeRelatedPoiApi {
    public static final C1332110kf0 LIZ = C1332110kf0.LIZ;

    @GET("/aweme/v1/poi/challenge/related/list/")
    Observable<PoiChallengeRelatedListResponse> requestChallengeRelatedPoiList(@Query("challenge_id") String str);
}
