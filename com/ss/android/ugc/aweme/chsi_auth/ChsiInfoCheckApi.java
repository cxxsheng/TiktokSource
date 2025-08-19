package com.ss.android.ugc.aweme.chsi_auth;

import X.C1007830cDy;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes17.dex */
public interface ChsiInfoCheckApi {
    public static final C1007830cDy LIZ = C1007830cDy.LIZ;

    @POST("/data/v1/life/trip/educational_background_check")
    Observable<InfoCheckResponse> fetchChsiInfoCheckResult(@Body RequestBody requestBody);
}
