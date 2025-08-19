package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import X.C01GF;
import X.C382120Ern;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface DoubleCheckApi {
    public static final C382120Ern LIZ = C382120Ern.LIZ;

    @POST("/aweme/v2/user/center/check/")
    Observable<UCDoubleCheckResponse> triggerDoubleCheck(@Body C01GF c01gf);
}
