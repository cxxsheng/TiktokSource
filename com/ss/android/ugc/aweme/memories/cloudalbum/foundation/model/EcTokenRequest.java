package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model;

import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes5.dex */
public interface EcTokenRequest {
    @GET("/aweme/v1/everphoto/token/")
    Observable<EcTokenBean> getToken();
}
