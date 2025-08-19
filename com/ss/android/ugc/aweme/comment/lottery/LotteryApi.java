package com.ss.android.ugc.aweme.comment.lottery;

import X.C1049670dJS;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public interface LotteryApi {
    public static final C1049670dJS LIZ = C1049670dJS.LIZ;

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v1/fans/lucky/draw/create/")
    Observable<LotteryStatusResponse> getLotteryStatus(@Body RequestBody requestBody);
}
