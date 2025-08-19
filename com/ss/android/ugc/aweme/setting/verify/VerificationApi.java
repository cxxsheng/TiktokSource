package com.ss.android.ugc.aweme.setting.verify;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes12.dex */
public interface VerificationApi {
    @GET("/aweme/v1/mtcert/status/")
    Observable<VerificationResponse> requestVerification(@Query("sec_uid") String str);
}
