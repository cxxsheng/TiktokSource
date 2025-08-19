package com.ss.android.ugc.gamora.editor.nle.http;

import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes40.dex */
public interface AuthenticationInfoApi {
    @GET("/aweme/v1/story/upload/config/")
    Observable<CloudCompilerAuthenticationResponse> queryAuthenticationInfo();
}
