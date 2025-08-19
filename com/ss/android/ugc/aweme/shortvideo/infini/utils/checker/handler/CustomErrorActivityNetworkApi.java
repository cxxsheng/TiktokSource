package com.ss.android.ugc.aweme.shortvideo.infini.utils.checker.handler;

import X.C410540FwX;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface CustomErrorActivityNetworkApi {
    @POST("/faas/services/tt41066dui1tz32x31/invoke/sendMessageToUser")
    Observable<Object> sendMessageToUser(@Body C410540FwX c410540FwX);
}
